import fs from 'fs';
import path from 'path';
import { fileURLToPath } from 'url';

const __filename = fileURLToPath(import.meta.url);
const __dirname = path.dirname(__filename);

const GITHUB_TOKEN = process.env.GITHUB_TOKEN;
const GITHUB_ORG = process.env.GITHUB_ORG || 'moderneinc';

// Read the repository list from the data file (single source of truth)
function getRecipeRepos() {
  const repoListPath = path.join(__dirname, '../data/proprietary-repos.txt');
  const content = fs.readFileSync(repoListPath, 'utf8');
  return content.split('\n').map(r => r.trim()).filter(Boolean);
}

const RECIPE_REPOS = getRecipeRepos();

async function listReleases(repo) {
  const response = await fetch(`https://api.github.com/repos/${GITHUB_ORG}/${repo}/releases?per_page=100`, {
    headers: {
      Accept: 'application/vnd.github+json',
      Authorization: `Bearer ${GITHUB_TOKEN}`,
      'X-GitHub-Api-Version': '2022-11-28',
    },
  });
  if (!response.ok) {
    throw new Error(`${response.status} ${response.statusText}`);
  }
  return response.json();
}

async function fetchReleases(repo) {
  try {
    const releases = await listReleases(repo);

    return {
      repo,
      releases: releases.map(release => ({
        name: release.name || release.tag_name,
        tag: release.tag_name,
        published_at: release.published_at,
        body: release.body || '',
        html_url: release.html_url,
      })),
      mostRecentDate: releases.length > 0 ? new Date(releases[0].published_at) : new Date(0),
    };
  } catch (error) {
    console.error(`Error fetching releases for ${repo}:`, error.message);
    return {
      repo,
      releases: [],
      mostRecentDate: new Date(0),
      inaccessible: true,
    };
  }
}

function reportInaccessibleRepos(repos) {
  if (repos.length === 0) {
    return;
  }

  for (const repo of repos) {
    console.log(`::warning::Could not read releases from ${GITHUB_ORG}/${repo}; the release notes GitHub App likely needs to be installed on that repository`);
  }

  if (process.env.GITHUB_OUTPUT) {
    fs.appendFileSync(process.env.GITHUB_OUTPUT, `inaccessible-repos=${repos.join(', ')}\n`);
  }
}


async function generateChangelog() {
  console.log('Fetching releases from proprietary recipe repositories...');

  // Fetch all releases concurrently
  const allReleasesPromises = RECIPE_REPOS.map(repo => fetchReleases(repo));
  const repoReleases = await Promise.all(allReleasesPromises);

  const totalReleases = repoReleases.reduce((sum, r) => sum + r.releases.length, 0);
  console.log(`Found ${totalReleases} total releases across ${RECIPE_REPOS.length} repositories`);

  // Flatten all releases and add repo name to each
  // Filter to only include releases from the last year
  const oneYearAgo = new Date();
  oneYearAgo.setFullYear(oneYearAgo.getFullYear() - 1);

  const allReleases = [];
  for (const { repo, releases } of repoReleases) {
    for (const release of releases) {
      const releaseDate = new Date(release.published_at);
      if (releaseDate >= oneYearAgo) {
        allReleases.push({
          ...release,
          repo: repo
        });
      }
    }
  }

  console.log(`Filtered to ${allReleases.length} releases from the last year`);

  // Group releases by date (using UTC to avoid timezone issues)
  const releasesByDate = new Map();
  for (const release of allReleases) {
    const date = new Date(release.published_at);
    const dateKey = date.toLocaleDateString('en-US', {
      year: 'numeric',
      month: 'long',
      day: 'numeric',
      timeZone: 'UTC'
    });
    if (!releasesByDate.has(dateKey)) {
      releasesByDate.set(dateKey, []);
    }
    releasesByDate.get(dateKey).push(release);
  }

  // Sort dates (newest first) and sort releases within each date by repo name
  const sortedDates = Array.from(releasesByDate.keys()).sort((a, b) => {
    return new Date(b) - new Date(a);
  });

  // Generate markdown
  let markdown = `---
description: Changelog for Moderne proprietary OpenRewrite recipes.
---

# Proprietary recipe changelog

This page contains release notes for [Moderne proprietary OpenRewrite recipes](https://codegenomeproject.org/recipes?license=proprietary).

:::info
This changelog is automatically generated from GitHub releases and only contains information from the past year.
:::

`;

  // Output releases grouped by date
  for (const date of sortedDates) {
    const releases = releasesByDate.get(date);

    // Sort releases within this date by repo name
    releases.sort((a, b) => a.repo.localeCompare(b.repo));

    // Collect releases with content for this date
    let dateContent = '';
    for (const release of releases) {
      if (!release.body) {
        // Skip releases with no body at all
        continue;
      }

      // Escape HTML-like tags that might be in code examples
      let escapedBody = release.body.trim()
        .replace(/</g, '&lt;')
        .replace(/>/g, '&gt;');

      // Remove "New Contributors" section and everything after it
      const newContributorsIndex = escapedBody.indexOf('## New Contributors');
      if (newContributorsIndex !== -1) {
        escapedBody = escapedBody.substring(0, newContributorsIndex).trim();
      }

      // Convert ## and ### headers to bold text (to avoid competing with repo H2)
      escapedBody = escapedBody.replace(/^###? (.+)$/gm, '**$1**');

      // Remove references to private GitHub content:
      // 1. Remove "by @username" mentions, including the [bot] suffix on app accounts
      escapedBody = escapedBody.replace(/\s+by @[\w-]+(?:\[bot\])?/g, '');

      // 2. Remove "in https://github.com/.../pull/..." references
      escapedBody = escapedBody.replace(/\s+in https:\/\/github\.com\/[^\s]+/g, '');

      // 3. Remove commit hashes (standalone, after "in", at end of lines, or in parentheses)
      escapedBody = escapedBody.replace(/\s+in [a-f0-9]{40}/g, '');
      escapedBody = escapedBody.replace(/\s+[a-f0-9]{40}\s*$/gm, '');
      escapedBody = escapedBody.replace(/\s*\([a-f0-9]{40}\)/g, '');

      // 4. Remove standalone links to github.com (like Full Changelog links)
      escapedBody = escapedBody.replace(/\*\*Full Changelog\*\*:\s*https:\/\/github\.com\/[^\s]+/g, '');

      // 5. Remove markdown links that point to github.com
      escapedBody = escapedBody.replace(/\[([^\]]+)\]\(https:\/\/github\.com\/[^)]+\)/g, '$1');

      // 6. Remove any remaining standalone github.com URLs
      escapedBody = escapedBody.replace(/https:\/\/github\.com\/[^\s)]+/g, '');

      // 7. Clean up OpenRewrite version update lines to be more descriptive
      escapedBody = escapedBody.replace(/^\*?\s*OpenRewrite\s+(v[\d.]+):\s*$/gm, '* Updated repository to use OpenRewrite version $1');

      // 8. Remove **What's Changed** headers entirely (it's redundant)
      escapedBody = escapedBody.replace(/\*\*What's Changed\*\*\s*/gm, '');

      // 9. Trim trailing whitespace
      escapedBody = escapedBody.trim();

      // Check if the body has meaningful content after cleanup
      const hasContent = escapedBody.length > 0;

      if (!hasContent) {
        // Skip this release entirely - no meaningful content
        continue;
      }

      // Include repo name with the version (H4 so it doesn't appear in sidebar)
      dateContent += `#### ${release.repo} - ${release.name}\n\n${escapedBody}\n\n`;
    }

    // Only add the date header if there's content for this date
    if (dateContent.length > 0) {
      markdown += `## ${date}\n\n${dateContent}`;
    }
  }

  // Write to file
  const outputPath = path.join(__dirname, '../../docs/releases/proprietary-recipe-changelog.md');
  const outputDir = path.dirname(outputPath);

  // Ensure directory exists
  if (!fs.existsSync(outputDir)) {
    fs.mkdirSync(outputDir, { recursive: true });
  }

  // Check if the file exists and compare content
  let existingContent = '';
  if (fs.existsSync(outputPath)) {
    existingContent = fs.readFileSync(outputPath, 'utf8');
  }

  // Only write if content has changed
  if (existingContent !== markdown) {
    fs.writeFileSync(outputPath, markdown);
    console.log(`Changelog updated at ${outputPath}`);
    console.log(`Content changed: ${existingContent.length} bytes -> ${markdown.length} bytes`);
  } else {
    console.log(`No changes detected, skipping write to ${outputPath}`);
  }

  reportInaccessibleRepos(repoReleases.filter(r => r.inaccessible).map(r => r.repo));
}

generateChangelog().catch(error => {
  console.error('Error generating changelog:', error);
  process.exit(1);
});