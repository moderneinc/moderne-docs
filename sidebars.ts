import type { SidebarsConfig } from '@docusaurus/plugin-content-docs';

// Helper function for section dividers
const sectionDivider = (label: string) => ({
  type: 'html' as const,
  value: `<br/><strong>${label}</strong>`,
  defaultStyle: true,
});

// Product-specific sections
const platform = {
  practitioner: {
    type: 'category' as const,
    label: 'Platform',
    customProps: {
      gemIcon: 'clear-block',
      megaMenu: true,
      homepageHref: '/user-documentation/moderne-platform/getting-started/running-your-first-recipe',
    },
    link: {
      type: 'generated-index' as const,
      title: 'Moderne Platform',
      description: 'A secure platform and toolchain for fast, enterprise-wide code modernization.',
      slug: '/user-documentation/moderne-platform',
      keywords: ['guides'],
    },
    items: [
      {
        type: 'category' as const,
        label: 'Getting started',
        link: {
          type: 'generated-index' as const,
          title: 'Getting started',
          description: 'Learn how to get started with the Moderne Platform.',
          slug: '/user-documentation/moderne-platform/getting-started',
          keywords: ['guides'],
        },
        items: [
          'user-documentation/moderne-platform/getting-started/running-your-first-recipe',
          'user-documentation/moderne-platform/getting-started/agent-chat',
          'user-documentation/moderne-platform/getting-started/proof-of-value-prerequisites',
          'user-documentation/moderne-platform/getting-started/proof-of-value',
          'user-documentation/moderne-platform/getting-started/proof-of-value-csharp',
          'user-documentation/moderne-platform/getting-started/code-quality',
          'user-documentation/moderne-platform/getting-started/data-tables',
          'user-documentation/moderne-platform/getting-started/visualizations',
          'user-documentation/moderne-platform/getting-started/dev-center',
          'user-documentation/moderne-platform/getting-started/changelog',
          'user-documentation/moderne-platform/getting-started/prethink',
          'user-documentation/moderne-platform/getting-started/activity-view',
          'user-documentation/moderne-platform/getting-started/code-search',
          'user-documentation/moderne-platform/getting-started/code-navigation',
        ],
      },
      {
        type: 'category' as const,
        label: 'How to guides',
        link: {
          type: 'generated-index' as const,
          title: 'How to guides',
          description: 'Learn how to work with the Moderne Platform.',
          slug: '/user-documentation/moderne-platform/how-to-guides',
          keywords: ['guides'],
        },
        items: [
          'user-documentation/moderne-platform/how-to-guides/vulnerability-remediation-playbook',
          'user-documentation/moderne-platform/how-to-guides/find-pii',
          'user-documentation/moderne-platform/how-to-guides/vulnerable-dependencies',
          'user-documentation/moderne-platform/how-to-guides/addressing-cves',
          'user-documentation/moderne-platform/how-to-guides/new-recipe-builder',
          'user-documentation/moderne-platform/how-to-guides/moderne-platform-search',
          'user-documentation/moderne-platform/how-to-guides/accessing-the-moderne-api',
          'user-documentation/moderne-platform/how-to-guides/recipe-execution-and-commits-with-graphql',
          'user-documentation/moderne-platform/how-to-guides/managing-user-configured-organizations',
          'user-documentation/moderne-platform/how-to-guides/create-api-access-tokens',
          'user-documentation/moderne-platform/how-to-guides/preconditions',
          'user-documentation/moderne-platform/how-to-guides/track-migrations',
          'user-documentation/moderne-platform/how-to-guides/track-commits',
          'user-documentation/moderne-platform/how-to-guides/transitive-dependencies',
          'user-documentation/moderne-platform/how-to-guides/writing-and-installing-recipes',
        ],
      },
      {
        type: 'category' as const,
        label: 'References',
        link: {
          type: 'generated-index' as const,
          title: 'References',
          description: 'Moderne Platform reference documentation.',
          slug: '/user-documentation/moderne-platform/references',
          keywords: ['references'],
        },
        items: [
          'user-documentation/moderne-platform/references/changesets',
          'user-documentation/moderne-platform/references/moderne-tokens',
          'user-documentation/moderne-platform/references/create-scm-access-tokens',
          'user-documentation/moderne-platform/references/graphql-api-reference',
        ],
      },
    ],
  },

  admin: {
    type: 'category' as const,
    label: 'Platform',
    customProps: {},
    link: {
      type: 'generated-index' as const,
      title: 'Moderne Platform',
      description: 'Moderne Platform administrator documentation. Includes information on configuring and setting up the Moderne Connector among other things.',
      slug: '/administrator-documentation/moderne-platform',
      keywords: ['guides'],
    },
    items: [
      {
        type: 'category' as const,
        label: 'Getting started',
        link: {
          type: 'generated-index' as const,
          title: 'Getting started',
          description: 'Learn how to get started with the Moderne Platform as an administrator.',
          slug: '/administrator-documentation/moderne-platform/getting-started',
          keywords: ['guides'],
        },
        items: [
          'administrator-documentation/moderne-platform/getting-started/admin-pages',
        ],
      },
      {
        type: 'category' as const,
        label: 'How to guides',
        link: {
          type: 'generated-index' as const,
          title: 'How to guides',
          description: 'Administrator setup and configuration documentation.',
          slug: '/administrator-documentation/moderne-platform/how-to-guides',
          keywords: ['guides'],
        },
        items: [
          'administrator-documentation/moderne-platform/how-to-guides/mass-ingest',
          {
            type: 'category' as const,
            label: 'Configuring telemetry exports',
            link: {
              type: 'generated-index' as const,
              title: 'Configuring telemetry exports',
              description: 'Receive Moderne CLI and SaaS telemetry into your own cloud account and build BI reports on top of it.',
              slug: '/administrator-documentation/moderne-platform/configuring-telemetry-exports',
              keywords: ['guides'],
            },
            items: [
              'administrator-documentation/moderne-platform/how-to-guides/configuring-telemetry-exports/overview',
              'administrator-documentation/moderne-platform/how-to-guides/configuring-telemetry-exports/aws-replication',
              'administrator-documentation/moderne-platform/how-to-guides/configuring-telemetry-exports/azure-replication',
              'administrator-documentation/moderne-platform/how-to-guides/configuring-telemetry-exports/querying-and-bi',
            ],
          },
          {
            type: 'category' as const,
            label: 'Moderne Connector',
            link: {
              type: 'generated-index' as const,
              title: 'Moderne Connector',
              description: 'Moderne Connector configuration documentation.',
              slug: '/administrator-documentation/moderne-platform/connector-configuration',
              keywords: ['guides'],
            },
            items: [
              'administrator-documentation/moderne-platform/how-to-guides/connector-configuration/connector-config',
              'administrator-documentation/moderne-platform/how-to-guides/connector-configuration/connector-property-naming',
              'administrator-documentation/moderne-platform/how-to-guides/connector-configuration/configure-a-connector-with-azure-devops-services',
              'administrator-documentation/moderne-platform/how-to-guides/connector-configuration/configure-bitbucket-to-connector',
              'administrator-documentation/moderne-platform/how-to-guides/connector-configuration/configure-bitbucket-cloud-to-connector',
              'administrator-documentation/moderne-platform/how-to-guides/connector-configuration/configure-a-connector-with-github',
              'administrator-documentation/moderne-platform/how-to-guides/connector-configuration/configure-a-connector-with-gitlab',
              'administrator-documentation/moderne-platform/how-to-guides/connector-configuration/configure-a-connector-with-maven-repository-access',
              'administrator-documentation/moderne-platform/how-to-guides/connector-configuration/configure-a-connector-with-artifactory-access',
              'administrator-documentation/moderne-platform/how-to-guides/connector-configuration/configure-recipe-marketplace-repositories',
              'administrator-documentation/moderne-platform/how-to-guides/connector-configuration/configure-a-connector-with-s3-access',
              'administrator-documentation/moderne-platform/how-to-guides/connector-configuration/configure-a-connector-with-gcs-access',
              'administrator-documentation/moderne-platform/how-to-guides/connector-configuration/configure-a-connector-with-azure-blob-access',
              'administrator-documentation/moderne-platform/how-to-guides/connector-configuration/configure-a-connector-with-pypi-access-visualizations',
              'administrator-documentation/moderne-platform/how-to-guides/connector-configuration/configure-a-connector-with-llm-for-moddy',
              'administrator-documentation/moderne-platform/how-to-guides/connector-configuration/configure-organizations-hierarchy',
              'administrator-documentation/moderne-platform/how-to-guides/connector-configuration/configure-lst-encryption',
              'administrator-documentation/moderne-platform/how-to-guides/connector-configuration/configure-a-connector-with-generic-http-tools-for-use-in-recipes',
              'administrator-documentation/moderne-platform/how-to-guides/connector-configuration/configure-the-pom-cache',
              'administrator-documentation/moderne-platform/how-to-guides/connector-configuration/configure-a-connector-with-client-ssl-certificates',
              'administrator-documentation/moderne-platform/how-to-guides/connector-configuration/configure-a-connector-with-a-moderne-tenant-ssl-certificate',
              'administrator-documentation/moderne-platform/how-to-guides/connector-configuration/configure-a-connector-to-connect-to-moderne-via-an-http-proxy',
              'administrator-documentation/moderne-platform/how-to-guides/connector-configuration/configure-a-connector-with-cli-download-instructions-override',
              'administrator-documentation/moderne-platform/how-to-guides/connector-configuration/configure-a-connector-with-cli-distribution-repositories',
              'administrator-documentation/moderne-platform/how-to-guides/connector-configuration/configure-a-connector-with-ui-customizations',
              'administrator-documentation/moderne-platform/how-to-guides/connector-configuration/connector-variables',
            ],
          },
          'administrator-documentation/moderne-platform/how-to-guides/moderne-apps',
          'administrator-documentation/moderne-platform/how-to-guides/restricting-network-access',
          'administrator-documentation/moderne-platform/how-to-guides/creating-a-devcenter-recipe',
          'administrator-documentation/moderne-platform/how-to-guides/recipe-based-devcenter',
          'administrator-documentation/moderne-platform/how-to-guides/org-service',
          'administrator-documentation/moderne-platform/how-to-guides/create-visualization',
          'administrator-documentation/moderne-platform/how-to-guides/importing-external-recipes',
          'administrator-documentation/moderne-platform/how-to-guides/categorize-recipes',
          'administrator-documentation/moderne-platform/how-to-guides/lst-cleanup',
          'administrator-documentation/moderne-platform/how-to-guides/troubleshooting-lst-issues',
          'administrator-documentation/moderne-platform/how-to-guides/analyzing-build-failures',
        ],
      },
      {
        type: 'category' as const,
        label: 'References',
        link: {
          type: 'generated-index' as const,
          title: 'References',
          description: 'Administrator reference documentation for the Moderne Platform.',
          slug: '/administrator-documentation/moderne-platform/references',
          keywords: ['reference'],
        },
        items: [
          'administrator-documentation/moderne-platform/references/authentication',
          'administrator-documentation/moderne-platform/references/audit-logging',
          'administrator-documentation/moderne-platform/references/architecture',
          'administrator-documentation/moderne-platform/references/ai-architecture',
          'administrator-documentation/moderne-platform/references/flow',
          'administrator-documentation/moderne-platform/references/user-roles',
          'administrator-documentation/moderne-platform/references/github-permissions',
          'administrator-documentation/moderne-platform/references/how-moderne-applies-changes',
          'administrator-documentation/moderne-platform/references/routing-requests-to-agents',
          'administrator-documentation/moderne-platform/references/how-lst-artifacts-are-produced',
          'administrator-documentation/moderne-platform/references/code-genome-project-recipe-source',
          'administrator-documentation/moderne-platform/references/mass-ingest-vs-ci',
          'administrator-documentation/moderne-platform/references/supported-scms',
          'administrator-documentation/moderne-platform/references/standard-vs-enterprise-edition',
          {
            type: 'link' as const,
            label: 'GraphQL API reference',
            description: 'A link to the Moderne GraphQL API reference docs.',
            href: 'https://studio.apollographql.com/public/Moderne-SaaS-API/variant/current',
          },
        ],
      },
      'administrator-documentation/moderne-platform/faq',
    ],
  },
};

const dx = {
  type: 'category' as const,
  label: 'DX',
  customProps: {
    gemIcon: 'red-triangle',
    megaMenu: true,
    homepageHref: '/administrator-documentation/moderne-dx/getting-started/overview',
  },
  link: {
    type: 'generated-index' as const,
    title: 'Moderne DX',
    description: 'The recipe marketplace, code search, and changesets on a machine you control, for the Moderne CLI.',
    slug: '/administrator-documentation/moderne-DX',
    keywords: ['guides'],
  },
  items: [
    {
      type: 'category' as const,
      label: 'Getting started',
      link: {
        type: 'generated-index' as const,
        title: 'Getting started',
        description: 'Learn how to get started with Moderne DX as an administrator.',
        slug: '/administrator-documentation/moderne-dx/getting-started',
        keywords: ['guides'],
      },
      items: [
        'administrator-documentation/moderne-dx/getting-started/overview',
        'administrator-documentation/moderne-dx/getting-started/installing-moderne-dx',
        'administrator-documentation/moderne-dx/getting-started/proof-of-value-prerequisites',
      ],
    },
    {
      type: 'category' as const,
      label: 'How to guides',
      link: {
        type: 'generated-index' as const,
        title: 'How to guides',
        description: 'How to configure and use Moderne DX.',
        slug: '/administrator-documentation/moderne-dx/how-to-guides',
        keywords: ['guides'],
      },
      items: [
        'administrator-documentation/moderne-dx/how-to-guides/running-moderne-dx',
        'administrator-documentation/moderne-dx/how-to-guides/configuring-dns-for-dx',
        'administrator-documentation/moderne-dx/how-to-guides/repository-access-control',
        'administrator-documentation/moderne-dx/how-to-guides/mass-ingest-dx',
        'administrator-documentation/moderne-dx/how-to-guides/self-hosted-workers-dx',
        'administrator-documentation/moderne-dx/how-to-guides/configure-telemetry-dx',
      ],
    },
    {
      type: 'category' as const,
      label: 'References',
      link: {
        type: 'generated-index' as const,
        title: 'References',
        description: 'Moderne DX reference docs.',
        slug: '/administrator-documentation/moderne-dx/references',
        keywords: ['reference'],
      },
      items: [
        'administrator-documentation/moderne-dx/references/moderne-yml-reference',
      ],
    },
  ],
};

const cli = {
  type: 'category' as const,
  label: 'CLI',
  customProps: {
    gemIcon: 'blue-block',
    megaMenu: true,
    homepageHref: '/user-documentation/moderne-cli/getting-started/cli-getting-started',
  },
  link: {
    type: 'generated-index' as const,
    title: 'Moderne CLI',
    description: 'A local, Git-like CLI for multi-repo code analysis and automated refactoring at scale.',
    slug: '/user-documentation/moderne-cli',
    keywords: ['guides'],
  },
  items: [
    {
      type: 'category' as const,
      label: 'Getting started',
      link: {
        type: 'generated-index' as const,
        title: 'Getting started',
        description: 'Learn how to get started with the Moderne CLI.',
        slug: '/user-documentation/moderne-cli/getting-started',
        keywords: ['guides'],
      },
      items: [
        'user-documentation/moderne-cli/getting-started/cli-getting-started',
        'user-documentation/moderne-cli/getting-started/cli-intro',
        {
          type: 'link' as const,
          label: 'Proof of value process',
          href: '/user-documentation/moderne-platform/getting-started/proof-of-value',
        },
        'user-documentation/moderne-cli/getting-started/moderne-cli-workshop',
        'user-documentation/moderne-cli/getting-started/moderne-cli-license',
        'user-documentation/moderne-cli/getting-started/cli-internal-mirror',
        'user-documentation/moderne-cli/getting-started/cli-internal-tools',
      ],
    },
    {
      type: 'category' as const,
      label: 'How to guides',
      link: {
        type: 'generated-index' as const,
        title: 'How to guides',
        description: 'Learn how to use the Moderne CLI.',
        slug: '/user-documentation/moderne-cli/how-to-guides',
        keywords: ['guides'],
      },
      items: [
        'user-documentation/moderne-cli/how-to-guides/cli-wrapper',
        'user-documentation/moderne-cli/how-to-guides/cli-dev-center',
        'user-documentation/moderne-cli/how-to-guides/cli-prethink',
        'user-documentation/moderne-cli/how-to-guides/curate-recipe-marketplace',
        {
          type: 'category' as const,
          label: 'Language support',
          items: [
            'user-documentation/moderne-cli/how-to-guides/csharp',
            'user-documentation/moderne-cli/how-to-guides/go',
            'user-documentation/moderne-cli/how-to-guides/java',
            'user-documentation/moderne-cli/how-to-guides/javascript',
            'user-documentation/moderne-cli/how-to-guides/python',
          ],
        },
        'user-documentation/moderne-cli/how-to-guides/parallelism',
        'user-documentation/moderne-cli/how-to-guides/ssh-key',
        'user-documentation/moderne-cli/how-to-guides/layer-config-cli',
        'user-documentation/moderne-cli/how-to-guides/cli-secrets',
        'user-documentation/moderne-cli/how-to-guides/cli-profiles',
        'user-documentation/moderne-cli/how-to-guides/code-style-config',
        'user-documentation/moderne-cli/how-to-guides/execute-user-supplied-commands',
        'user-documentation/moderne-cli/how-to-guides/on-prem-scm-config',
        'user-documentation/moderne-cli/how-to-guides/build-steps',
        'user-documentation/moderne-cli/how-to-guides/custom-build-tool-prebuild',
        'user-documentation/moderne-cli/how-to-guides/custom-parser-mappings',
        'user-documentation/moderne-cli/how-to-guides/build-partitions',
        'user-documentation/moderne-cli/how-to-guides/managing-gradle-lock-files',
        'user-documentation/moderne-cli/how-to-guides/repos-lock-csv',
        'user-documentation/moderne-cli/how-to-guides/cli-telemetry',
        'user-documentation/moderne-cli/how-to-guides/cli-telemetry-s3-export'
      ],
    },
    'user-documentation/moderne-cli/cli-reference',
    {
      type: 'category' as const,
      label: 'References',
      link: {
        type: 'generated-index' as const,
        title: 'References',
        description: 'Reference documentation for the Moderne CLI.',
        slug: '/user-documentation/moderne-cli/references',
        keywords: ['references'],
      },
      items: [
        'user-documentation/moderne-cli/references/repos-csv',
        'user-documentation/moderne-cli/references/recipes-csv',
        'user-documentation/moderne-cli/references/trace-csv',
        'user-documentation/moderne-cli/references/cli-4-0-0-changes',
        'user-documentation/moderne-cli/references/faq',
        'user-documentation/moderne-cli/references/cli-3-45-0-changes',
        'user-documentation/moderne-cli/references/cli-3-44-0-changes',
      ],
    },
    {
      type: 'link' as const,
      label: 'CLI releases',
      href: '/releases/cli-releases',
    },
  ],
};

const agentTools = {
  type: 'category' as const,
  label: 'Agent tools',
  customProps: {
    gemIcon: 'purple',
    megaMenu: true,
    homepageHref: '/user-documentation/agent-tools/prethink',
  },
  link: {
    type: 'generated-index' as const,
    title: 'Agent tools',
    description: 'Tools and context that make AI coding agents faster, more accurate, and more effective across enterprise codebases.',
    slug: '/user-documentation/agent-tools',
    keywords: ['agent', 'tools', 'ai', 'prethink', 'trigrep', 'skills', 'mcp'],
  },
  items: [
    'user-documentation/agent-tools/prethink',
    {
      type: 'category' as const,
      label: 'Recipes',
      link: {
        type: 'generated-index' as const,
        title: 'Recipes',
        description: 'Structured, automatable code transformations that agents can run, combine, and write to change many repositories accurately.',
        slug: '/user-documentation/recipes',
        keywords: ['recipes'],
      },
      items: [
        'user-documentation/recipes/accessing-the-code-genome-project',
        {
          type: 'category' as const,
          label: 'Writing recipes with an agent',
          description: 'How agents write recipes, with language guides to give them.',
          link: {
            type: 'doc' as const,
            id: 'user-documentation/recipes/authoring-recipes',
          },
          items: [
            'user-documentation/recipes/authoring-recipes/writing-recipes/writing-a-csharp-refactoring-recipe',
            'user-documentation/recipes/authoring-recipes/writing-recipes/writing-python-recipes',
            'user-documentation/recipes/authoring-recipes/set-up/recipe-module-versions',
            'user-documentation/recipes/authoring-recipes/testing-and-best-practices/validating-recipes-at-scale',
          ],
        },
        {
          type: 'link' as const,
          label: 'Catalog',
          description: 'Browse all available OpenRewrite and Moderne recipes in the Code Genome Project.',
          href: 'https://codegenomeproject.org/recipes',
        },
      ],
    },
    'user-documentation/agent-tools/code-search',
    'user-documentation/agent-tools/code-navigation',
    'user-documentation/agent-tools/skills',
    {
      type: 'category' as const,
      label: 'MCP servers',
      link: {
        type: 'generated-index' as const,
        title: 'MCP servers',
        description: 'Give AI coding agents Moderne\'s tools through the Model Context Protocol. The remote server, hosted on the Moderne Platform, runs recipes and searches code across an entire organization. The Code Genome Project server searches the source of open source packages. An experimental local server runs through the CLI on repositories you have checked out.',
        slug: '/user-documentation/agent-tools/mcp',
        keywords: ['mcp', 'model context protocol', 'security', 'architecture', 'remote', 'local'],
      },
      items: [
        'user-documentation/agent-tools/mcp/remote-server',
        'user-documentation/agent-tools/mcp/code-genome-server',
        {
          type: 'category' as const,
          label: 'Local server (CLI) [Experimental]',
          link: {
            type: 'doc' as const,
            id: 'user-documentation/agent-tools/mcp/overview',
          },
          items: [
            'user-documentation/agent-tools/mcp/getting-started',
            'user-documentation/agent-tools/mcp/tool-routing-skills',
            'user-documentation/agent-tools/mcp/security',
          ],
        },
      ],
    },
  ],
};

// Topic-based sections
const releases = {
  type: 'category' as const,
  label: 'Releases',
  customProps: {
    gemIcon: 'gray',
  },
  link: {
    type: 'generated-index' as const,
    title: 'Releases',
    description: 'Release notes and changelogs for Moderne products including the Agent, CLI, DX, and recipes.',
    slug: '/releases',
    keywords: ['releases', 'changelog'],
  },
  items: [
    'whats-new',
    'releases/connector-releases',
    'releases/agent-releases',
    'releases/cli-releases',
    'releases/changelog',
    'releases/proprietary-recipe-changelog',
    'releases/latest-versions-of-every-openrewrite-module',
    'releases/saas-v2-changes',
    'releases/saas-v2-migration',
    'releases/saas-v2-property-mapping',
  ],
};

const licensing = {
  type: 'category' as const,
  label: 'Licensing',
  customProps: {
    gemIcon: 'orange',
  },
  link: {
    type: 'generated-index' as const,
    title: 'Licensing',
    description: 'Licensing information for Moderne products and the Moderne Source Available License.',
    slug: '/licensing',
    keywords: ['licensing', 'license'],
  },
  items: [
    'licensing/overview',
    'licensing/moderne-source-available-license',
  ],
};

// Category index pages show each subcategory's generated-index description next
// to a preview of its pages, and category cards use it in place of the item
// count. Docusaurus only exposes a category's own `description` to the client,
// so copy the generated-index description onto the category where one is not
// already set.
type CategoryLike = {
  type?: string;
  description?: string;
  link?: { type?: string; description?: string };
  items?: unknown[];
};

const withCategoryDescriptions = <T,>(items: T[]): T[] =>
  items.map((item) => {
    const category = item as CategoryLike;
    if (category.type !== 'category' || !Array.isArray(category.items)) {
      return item;
    }
    const description =
      category.description ??
      (category.link?.type === 'generated-index' ? category.link.description : undefined);
    return {
      ...category,
      ...(description !== undefined && { description }),
      items: withCategoryDescriptions(category.items),
    } as T;
  });

// Final sidebar composition
const sidebars: SidebarsConfig = {
  docs: withCategoryDescriptions([
    platform.practitioner,
    cli,
    agentTools,
    platform.admin,
    dx,
    releases,
    licensing,
  ]),
};

export default sidebars;
