import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'

// Web đọc trực tiếp file .java trong ../02-java-basic nên cho phép Vite truy cập thư mục cha.
export default defineConfig({
  plugins: [vue()],
  base: './',
  server: { port: 5173, strictPort: true, fs: { allow: ['..'] } },
  build: { chunkSizeWarningLimit: 1500 },
})
