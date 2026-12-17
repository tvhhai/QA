import { gitProgress } from './git-progress.ts'
import { catalog } from './catalog.ts'
import { defineConfig, loadEnv } from 'vite'
import vue from '@vitejs/plugin-vue'
import { fileURLToPath, URL } from 'node:url'

// Web đọc trực tiếp file .java trong ../02-java-basic nên cho phép Vite truy cập thư mục cha.
export default defineConfig(({ mode, command, isPreview }) => {
  const enabled =
    mode === 'development' &&
    command === 'serve' &&
    !isPreview &&
    loadEnv(mode, process.cwd(), 'QA_').QA_GIT_SYNC === '1'
  return {
    define: { __QA_GIT_SYNC__: JSON.stringify(enabled) },
    plugins: [vue(), catalog(), gitProgress(enabled)],
    base: './',
    resolve: { alias: { '@': fileURLToPath(new URL('./src', import.meta.url)) } },
    server: { port: 5173, strictPort: true, fs: { allow: ['..'] } },
    build: { chunkSizeWarningLimit: 1500, target: 'es2022' },
  }
})
