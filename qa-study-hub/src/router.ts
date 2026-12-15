import { createRouter, createWebHashHistory } from 'vue-router'

export default createRouter({
  history: createWebHashHistory(),
  routes: [
    { path: '/', name: 'home', component: () => import('./views/HomeView.vue') },
    { path: '/chuong/:id', name: 'chapter', component: () => import('./views/ChapterView.vue'), props: true },
    { path: '/tai-lieu/:id', name: 'page', component: () => import('./views/PageView.vue'), props: true },
    { path: '/danh-dau', name: 'bookmarks', component: () => import('./views/BookmarksView.vue') },
    { path: '/cheatsheet', name: 'cheatsheet', component: () => import('./views/CheatsheetView.vue') },
  ],
  scrollBehavior(to, _from, saved) {
    if (to.hash) return { el: to.hash, top: 80, behavior: 'smooth' }
    return saved || { top: 0 }
  },
})
