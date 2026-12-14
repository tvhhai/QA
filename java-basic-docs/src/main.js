import { createApp } from 'vue'
import { createPinia } from 'pinia'
import PrimeVue from 'primevue/config'
import ToastService from 'primevue/toastservice'
import Tooltip from 'primevue/tooltip'
import 'primeicons/primeicons.css'
import App from './App.vue'
import router from './router'
import { JavaPreset } from './theme'
import { initHighlighter } from './lib/markdown'
import './assets/main.css'

await initHighlighter()

createApp(App)
  .use(createPinia())
  .use(router)
  .use(PrimeVue, {
    theme: {
      preset: JavaPreset,
      options: { darkModeSelector: '.app-dark', cssLayer: false },
    },
  })
  .use(ToastService)
  .directive('tooltip', Tooltip)
  .mount('#app')
