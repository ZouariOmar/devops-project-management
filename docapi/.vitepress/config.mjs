import { defineConfig } from "vitepress";
import { withMermaid } from "vitepress-plugin-mermaid";

const repo = "https://github.com/ZouariOmar/devops-project-management";
const pages = {
  "INSTALL.md": "/install",
  "USAGE.md": "/usage",
  "ARCHITECTURE.md": "/architecture",
  "SUPPORT.md": "/support",
};

// Pages under res/doc link to each other and to repository files: rewrite both
function repoLinks(md) {
  md.core.ruler.push("repo-links", (state) => {
    for (const block of state.tokens) {
      for (const token of block.children ?? []) {
        if (token.type !== "link_open") continue;
        const href = token.attrGet("href");
        const [file, hash] = href.split("#");
        if (pages[file]) {
          token.attrSet("href", pages[file] + (hash ? `#${hash}` : ""));
        } else if (href.startsWith("../../")) {
          token.attrSet("href", `${repo}/blob/main/${href.slice(6)}`);
        }
      }
    }
  });
}

export default withMermaid(
  defineConfig({
    title: "DevOps Project Management",
    description: "Documentation of the application and its CI/CD chain",
    outDir: "dist",
    cleanUrls: true,
    ignoreDeadLinks: "localhostLinks",
    srcExclude: ["README.md"],
    head: [["link", { rel: "icon", href: "/logo.jpg" }]],
    markdown: { config: repoLinks },
    vite: { build: { chunkSizeWarningLimit: 2000 } },
    themeConfig: {
      logo: "/logo.jpg",
      nav: [
        { text: "Guide", link: "/install" },
        { text: "API", link: "/api" },
      ],
      sidebar: [
        {
          text: "Getting Started",
          items: [
            { text: "Installation", link: "/install" },
            { text: "Usage", link: "/usage" },
            { text: "Tutorial", link: "/tutorial" },
          ],
        },
        {
          text: "Reference",
          items: [
            { text: "REST API", link: "/api" },
            { text: "Architecture", link: "/architecture" },
          ],
        },
        {
          text: "Operations",
          items: [
            { text: "Development", link: "/development" },
            { text: "Deployment", link: "/deployment" },
            { text: "Support", link: "/support" },
          ],
        },
      ],
      search: { provider: "local" },
      outline: { level: [2, 3] },
      socialLinks: [{ icon: "github", link: repo }],
      footer: {
        message: "Released under the GPL-3.0 License.",
        copyright: "© Zouari Omar",
      },
    },
  }),
);
