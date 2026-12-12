import react from '@vitejs/plugin-react'
import { defineConfig } from 'vite'

// https://vite.dev/config/
export default defineConfig({
  plugins: [react()],
  server: {
    // Em desenvolvimento, /api vai para o Spring Boot, como o Caddy faz no servidor
    proxy: {
      '/api': 'http://localhost:8080',
    },
  },
})
