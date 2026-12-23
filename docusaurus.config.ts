import type * as Preset from '@docusaurus/preset-classic';
import type { Config } from '@docusaurus/types';
import { themes as prismThemes } from 'prism-react-renderer';
import latestVersions from "./src/plugins/latest-versions";
import remarkTokenReplacer from "./src/plugins/replace-tokens";
import redirects from "./redirects";

const config: Config = {
  title: 'Moderne Docs',
  tagline: 'Large-scale automated source code refactoring',

  url: 'https://docs.moderne.io',
  baseUrl: '/',

  organizationName: 'moderneinc',
  projectName: 'moderne-docs',

  onBrokenLinks: process.env.CI_STRICT_LINKS ? 'throw' : 'warn',

  i18n: {
    defaultLocale: 'en',
    locales: ['en'],
  },

  scripts: [
    {
      src: 'reo.js',
    }
  ],

  clientModules: [
    require.resolve('./src/client/gtagGuard.js'),
    require.resolve('./src/client/algoliaInsights.js'),
    require.resolve('./src/client/detectOs.js'),
  ],

  headTags: [
    // <link rel="preconnect" href="https://fonts.googleapis.com">
    {
      tagName: 'link',
      attributes: {
        rel: 'preconnect',
        href: 'https://fonts.googleapis.com',
      },
    },
    // <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    {
      tagName: 'link',
      attributes: {
        rel: 'preconnect',
        href: 'https://fonts.gstatic.com',
        crossorigin: 'anonymous',
      },
    },
    {
      tagName: 'link',
      attributes: {
        rel: 'stylesheet',
        href: 'https://fonts.googleapis.com/css2?family=Geist:ital,wght@0,300..700;1,300..700&family=Geist+Mono:ital,wght@0,400;0,500;1,400&display=swap',
      },
    },
    {
      tagName: 'link',
      attributes: {
        rel: 'icon',
        href: '/img/favicon.ico',
        type: 'image/x-icon',
        sizes: '32x32',
        media: '(prefers-color-scheme: light)',
      },
    },
    {
      tagName: 'link',
      attributes: {
        rel: 'icon',
        href: '/img/favicon_dark.ico',
        type: 'image/x-icon',
        sizes: '32x32',
        media: '(prefers-color-scheme: dark)',
      },
    },
  ],

  presets: [
    [
      'classic',
      {
        docs: {
          routeBasePath: "/",
          sidebarCollapsible: true,
          sidebarPath: './sidebars.ts',
          editUrl:
            'https://github.com/moderneinc/moderne-docs/edit/main',
          // Disabled on Vercel to allow manual preview deployments via `npx vercel`
          // (CLI deployments don't include .git directory, breaking git-based timestamps)
          showLastUpdateTime: !process.env.VERCEL,
          // showLastUpdateAuthor: true,
          exclude: [
            'superpowers/**',
            'plans/**',
            '**/*.stories.tsx',
            '**/*.stories.ts',
            '**/*.stories.jsx',
            '**/*.stories.js',
          ],
          remarkPlugins: [
            [
              remarkTokenReplacer,
              {
                replacements: latestVersions,
              },
            ],
          ],
          admonitions: {
            keywords: ['summary'],
            extendDefaults: true,
          },
        },
        gtag: {
          trackingID: "G-Q1CMC219Y5",
        },
        theme: {
          customCss: [
            require.resolve('@moderneinc/design-system-tokens/moderne.css'),
            './src/css/tokens-supplement.css',
            './src/css/custom.css',
          ],
        },
      } satisfies Preset.Options,
    ],
  ],

  markdown: {
    mermaid: true,
    // The CLI reference is generated in moderne-cli and already opens with its own table of contents.
    // Its ~2,000-entry right-hand TOC added thousands of DOM nodes and slowed hydration.
    parseFrontMatter: async (params) => {
      const result = await params.defaultParseFrontMatter(params);
      if (params.filePath.endsWith('docs/user-documentation/moderne-cli/cli-reference.md')) {
        result.frontMatter.hide_table_of_contents = true;
      }
      return result;
    },
    hooks: {
      onBrokenMarkdownLinks: process.env.CI_STRICT_LINKS ? 'throw' : 'warn',
      onBrokenMarkdownImages: process.env.CI_STRICT_LINKS ? 'throw' : 'warn',
    }
  },

  themes: [
    '@docusaurus/theme-mermaid',
  ],

  plugins: [
    // TRIAL (throwaway): site-wide copy/view-as-markdown button for LLMs.
    [
      'docusaurus-plugin-copy-page-button',
      {
        // We render the button ourselves (src/components/CopyPageAction via the DocBreadcrumbs /
        // DocItem-Layout swizzles) rather than the plugin's auto-injection, which is unreliable on
        // pages with hydration mismatches. Actions + markdownUrl are configured on the component.
        // No generateMarkdownRoutes: non-catalog pages reuse docusaurus-plugin-llms' /path.md, and
        // recipe pages point at their GitHub raw source.
        injectButton: false,
      },
    ],
    [
      'docusaurus-plugin-llms',
      {
        generateLLMsTxt: true,
        generateLLMsFullTxt: false,
        generateMarkdownFiles: true,
        docsDir: 'docs',
        title: 'Moderne Documentation',
        description: 'Large-scale automated source code refactoring',
        excludeImports: true,
        removeDuplicateHeadings: true,
        customLLMFiles: [
          {
            filename: 'llms-platform.txt',
            includePatterns: ['**/moderne-platform/**/*'],
            fullContent: false,
            title: 'Moderne Platform Documentation',
            description: 'Enterprise SaaS solution for automated code remediation',
          },
          {
            filename: 'llms-cli.txt',
            includePatterns: ['**/moderne-cli/**/*'],
            fullContent: false,
            title: 'Moderne CLI Documentation',
            description: 'Command-line interface for running recipes locally',
          },
          {
            filename: 'llms-dx.txt',
            includePatterns: [
              '**/*-dx.md',
              '**/moderne-dx-overview.md',
              '**/moderne-yml-reference.md',
              '**/how-to-guides/mass-ingest.md',
              '**/repository-access-control.md',
            ],
            fullContent: false,
            title: 'Moderne DX Documentation',
            description: 'On-premise deployment solution',
          },
        ],
      },
    ],
    // Client-side redirects for docs that have moved. The list lives in
    // ./redirects.ts — add an entry there when you move or rename a doc.
    [
      '@docusaurus/plugin-client-redirects',
      { redirects },
    ],
  ],

  future: {
    faster: {
      // SSG worker threads parallelise per-page rendering; each worker
      // holds a React render tree and a copy of the server bundle,
      // multiplying sustained memory across pages in flight. Locally we
      // keep parallel SSG for speed; on CI we serialise to keep sustained
      // memory bounded. This dates from the ~7,500-route recipe catalog,
      // which has since moved to the Code Genome Project; the site is now
      // small enough that parallel SSG would save little on CI anyway.
      // Rspack/SWC keep their own internal parallelism for the
      // bundling/minimising work either way.
      ssgWorkerThreads: !process.env.CI,
      swcJsLoader: true,
      swcJsMinimizer: true,
      swcHtmlMinimizer: true,
      lightningCssMinimizer: true,
      rspackBundler: true,
      rspackPersistentCache: true,
      mdxCrossCompilerCache: true,
    },
    v4: true,
  },

  themeConfig: {
    algolia: {
      appId: "MEFFK0HGO6",
      apiKey: "15eb9c9f6f3147b1cf82b1b7f93cace8",
      indexName: "moderne",
      insights: true,
      searchParameters: {
        clickAnalytics: true,
      },
    },
    announcementBar: {
      id: "ai_software_factory_27",
      content: '<strong>AI Software Factory Summit</strong> - Feb. 22-24 in Miami. Moderne customers get a free pass (ask your account team). Everyone else: <strong>MODDOCS50</strong> for half off - <a href="https://dashboard.eventcombo.com/e/ai-software-factory-summit-2027-79906?discount=MODDOCS50" target="_blank" rel="noopener noreferrer">Register Now</a>.',
      isCloseable: true,
    },
    colorMode: {
      respectPrefersColorScheme: true,
    },
    image: 'img/moderne-docs-og.png',
    navbar: {
      logo: {
        alt: 'Moderne Logo Logo',
        src: 'img/logo.svg',
        srcDark: 'img/darkLogo.svg',
      },
      // Navigation handled by MegaMenu in swizzled Navbar/Layout component
    },
    footer: {
      copyright: `© Moderne, ${new Date().getFullYear()}`,
    },
    prism: {
      theme: prismThemes.vsDark,
      darkTheme: prismThemes.vsDark,
      additionalLanguages: [
        "bash",
        "docker",
        "groovy",
        "java",
        "kotlin",
        "yaml",
        "powershell",
        "csv",
      ],
    },
    sidebar: {
      hideable: true,
    }
  } satisfies Preset.ThemeConfig,
};

export default config;
