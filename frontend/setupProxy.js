{
  "proxy": "http://localhost:8080",
  "proxies": {
    "/api": {
      "target": "http://localhost:8080",
      "pathRewrite": {
        "^/api": "/api"
      },
      "changeOrigin": true
    }
  }
}
