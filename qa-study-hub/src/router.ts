import { createRouter, createWebHashHistory } from 'vue-router'

export default createRouter({
  history: createWebHashHistory(),
  routes: [
    { path: '/', name: 'home', component: () => import('./views/HomeView.vue') },
    { path: '/roadmap/:tab?', name: 'roadmap', component: () => import('./views/RoadmapView.vue') },
    { path: '/phong-van/:topic?/:question?', name: 'interview', component: () => import('./views/InterviewView.vue') },
    { path: '/on-nhanh', name: 'review', component: () => import('./views/ReviewView.vue') },
    { path: '/tai-lieu/jsts', redirect: '/chuong/ch01' },
    { path: '/chuong/:id', name: 'chapter', component: () => import('./views/ChapterView.vue'), props: true },
    { path: '/tai-lieu/:id', name: 'page', component: () => import('./views/PageView.vue'), props: true },
    { path: '/danh-dau', name: 'bookmarks', component: () => import('./views/BookmarksView.vue') },
    { path: '/cheatsheet', name: 'cheatsheet', component: () => import('./views/CheatsheetView.vue') },
  ],
  scrollBehavior(to, _from, saved) {
    if (to.hash) return { el: to.hash, top: to.name === 'chapter' || to.name === 'page' ? 140 : 80, behavior: 'smooth' }
    return saved || { top: 0 }
  },
})
