import { createRouter, createWebHashHistory } from 'vue-router'

const router=createRouter({
  history: createWebHashHistory(),
  routes: [
    { path: '/', name: 'home', component: () => import('./views/HomeView.vue') },
    { path: '/roadmap/:tab?', name: 'roadmap', component: () => import('./views/RoadmapView.vue') },
    { path: '/phong-van/life-cycle', name: 'life-cycle', component: () => import('./views/LifeCycleView.vue') },
    { path: '/phong-van/:topic?/:question?', name: 'interview', component: () => import('./views/InterviewView.vue') },
    { path: '/on-nhanh', name: 'review', component: () => import('./views/ReviewView.vue') },
    { path: '/tai-lieu/jsts', redirect: '/chuong/ch01' },
    { path: '/chuong/:id', name: 'chapter', component: () => import('./views/ChapterView.vue'), props: true },
    { path: '/tai-lieu/:id', name: 'page', component: () => import('./views/PageView.vue'), props: true },
    { path: '/danh-dau', name: 'bookmarks', component: () => import('./views/BookmarksView.vue') },
    { path: '/cheatsheet', name: 'cheatsheet', component: () => import('./views/CheatsheetView.vue') },
  ],
  scrollBehavior(to, _from, saved) {
    if (to.hash && (to.name==='chapter'||to.name==='page'))return false
    if (to.hash) return { el: to.hash, top:80, behavior: 'smooth' }
    return saved || { top: 0 }
  },
})

router.beforeResolve(async to=>{
 if(to.name==='chapter'||to.name==='page') await (await import('./content/reader')).prepare(String(to.params.id))
 else if(['roadmap','cheatsheet','review'].includes(String(to.name)))await (await import('./lib/markdown')).initHighlighter()
})
export default router
