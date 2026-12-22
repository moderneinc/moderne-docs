#!/usr/bin/env bash
set -euo pipefail
export LC_ALL=C

ORG="${GITHUB_ORG:-moderneinc}"
BOM_REPO="moderne-recipe-bom"

modules=$(gh api "repos/${ORG}/${BOM_REPO}/contents/build.gradle.kts" -H "Accept: application/vnd.github.raw" \
  | sed -nE 's#^[[:space:]]*api\("[^":]+:((rewrite|recipes)-[^":]+):.*#\1#p' \
  | sort -u)

if [ -z "$modules" ]; then
  echo "::error::Found no recipe modules in ${BOM_REPO}; its build.gradle.kts format may have changed"
  exit 1
fi

accessible=$(gh repo list "$ORG" --limit 1000 --json name --jq '.[].name' | sort)
inaccessible=$(comm -23 <(echo "$modules") <(echo "$accessible"))

if [ -n "$inaccessible" ]; then
  echo "::error::The release notes GitHub App cannot access these ${BOM_REPO} modules: ${inaccessible//$'\n'/, }. Add them at https://github.com/organizations/moderneinc/settings/installations/88151565"
  exit 1
fi

echo "All $(echo "$modules" | grep -c '') ${BOM_REPO} modules are accessible."
