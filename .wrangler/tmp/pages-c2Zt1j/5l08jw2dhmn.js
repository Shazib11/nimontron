// <define:__ROUTES__>
var define_ROUTES_default = { version: 1, include: ["/*"], exclude: ["/fonts/*", "/img/*", "/engine.js", "/draw.js", "/studio.js", "/home.js", "/land.js", "/page.js", "/day.js", "/lux.js", "/tr.js", "/config.js", "/admin.js", "/mp4-muxer.min.js", "/style.css", "/fonts.css", "/logo.png", "/icon.png", "/og.jpg"] };

// ../work/node_modules/wrangler/templates/pages-dev-pipeline.ts
import worker from "/home/claude/nimontron/.wrangler/tmp/pages-c2Zt1j/functionsWorker-0.61615914315273.mjs";
import { isRoutingRuleMatch } from "/home/claude/work/node_modules/wrangler/templates/pages-dev-util.ts";
export * from "/home/claude/nimontron/.wrangler/tmp/pages-c2Zt1j/functionsWorker-0.61615914315273.mjs";
var routes = define_ROUTES_default;
var pages_dev_pipeline_default = {
  fetch(request, env, context) {
    const { pathname } = new URL(request.url);
    for (const exclude of routes.exclude) {
      if (isRoutingRuleMatch(pathname, exclude)) {
        return env.ASSETS.fetch(request);
      }
    }
    for (const include of routes.include) {
      if (isRoutingRuleMatch(pathname, include)) {
        const workerAsHandler = worker;
        if (workerAsHandler.fetch === void 0) {
          throw new TypeError("Entry point missing `fetch` handler");
        }
        return workerAsHandler.fetch(request, env, context);
      }
    }
    return env.ASSETS.fetch(request);
  }
};
export {
  pages_dev_pipeline_default as default
};
//# sourceMappingURL=5l08jw2dhmn.js.map
