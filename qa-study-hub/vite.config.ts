import { catalog } from './catalog.ts'
import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'
import { fileURLToPath, URL } from 'node:url'

// Web đọc trực tiếp file .java trong ../02-java-basic nên cho phép Vite truy cập thư mục cha.
export default defineConfig({
  plugins: [vue(), catalog()],
  base: './',
  resolve: { alias: { '@': fileURLToPath(new URL('./src', import.meta.url)) } },
  server: { port: 5173, strictPort: true, fs: { allow: ['..'] } },
  build: { chunkSizeWarningLimit: 1500, target: 'es2022' },
})
