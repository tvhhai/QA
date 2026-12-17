import '@fontsource/be-vietnam-pro/400.css'
import '@fontsource/be-vietnam-pro/600.css'
import '@fontsource/be-vietnam-pro/700.css'
import '@fontsource/jetbrains-mono/latin-400.css'
import { createApp } from 'vue'
import { createPinia } from 'pinia'
import PrimeVue from 'primevue/config'
import ToastService from 'primevue/toastservice'
import Tooltip from 'primevue/tooltip'
import 'primeicons/primeicons.css'
import App from './App.vue'
import router from './router'
import { theme } from './theme'

import './assets/main.css'



createApp(App)
  .use(createPinia())
  .use(router)
  .use(PrimeVue, { theme })
  .use(ToastService)
  .directive('tooltip', Tooltip)
  .mount('#app')
