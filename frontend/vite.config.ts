import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react'

// El proxy manda todo lo que empiece por /api a Spring Boot (puerto 8080).
// Así el navegador cree que front y back están en el mismo sitio y no hay errores de CORS.
export default defineConfig({
  plugins: [react()],
  server: {
    proxy: {
      '/api': 'http://localhost:8080',
    },
  },
})