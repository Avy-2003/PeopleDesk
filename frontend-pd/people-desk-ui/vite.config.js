import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react'
import tailwindcss from '@tailwindcss/vite'

export default defineConfig({
  plugins: [react(), tailwindcss()],
  server: {
    port: 5173,
    // Dev proxy so the browser doesn't hit CORS errors.
    // We'll replace this with the API Gateway (port 8080) later.
    proxy: {
      '/identity':     { target: 'http://localhost:8081', changeOrigin: true, rewrite: p => p.replace(/^\/identity/, '') },
      '/employee':     { target: 'http://localhost:8082', changeOrigin: true, rewrite: p => p.replace(/^\/employee/, '') },
      '/organization': { target: 'http://localhost:8083', changeOrigin: true, rewrite: p => p.replace(/^\/organization/, '') },
      '/attendance':   { target: 'http://localhost:8084', changeOrigin: true, rewrite: p => p.replace(/^\/attendance/, '') },
    },
  },
})