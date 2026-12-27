import { onRequest as __api_admin___path___js_onRequest } from "/home/claude/nimontron/functions/api/admin/[[path]].js"
import { onRequestPost as __api_code_js_onRequestPost } from "/home/claude/nimontron/functions/api/code.js"
import { onRequestPost as __api_order_js_onRequestPost } from "/home/claude/nimontron/functions/api/order.js"
import { onRequestGet as __api_site_js_onRequestGet } from "/home/claude/nimontron/functions/api/site.js"
import { onRequestGet as __sitemap_xml_js_onRequestGet } from "/home/claude/nimontron/functions/sitemap.xml.js"
import { onRequest as ___middleware_js_onRequest } from "/home/claude/nimontron/functions/_middleware.js"

export const routes = [
    {
      routePath: "/api/admin/:path*",
      mountPath: "/api/admin",
      method: "",
      middlewares: [],
      modules: [__api_admin___path___js_onRequest],
    },
  {
      routePath: "/api/code",
      mountPath: "/api",
      method: "POST",
      middlewares: [],
      modules: [__api_code_js_onRequestPost],
    },
  {
      routePath: "/api/order",
      mountPath: "/api",
      method: "POST",
      middlewares: [],
      modules: [__api_order_js_onRequestPost],
    },
  {
      routePath: "/api/site",
      mountPath: "/api",
      method: "GET",
      middlewares: [],
      modules: [__api_site_js_onRequestGet],
    },
  {
      routePath: "/sitemap.xml",
      mountPath: "/",
      method: "GET",
      middlewares: [],
      modules: [__sitemap_xml_js_onRequestGet],
    },
  {
      routePath: "/",
      mountPath: "/",
      method: "",
      middlewares: [___middleware_js_onRequest],
      modules: [],
    },
  ]