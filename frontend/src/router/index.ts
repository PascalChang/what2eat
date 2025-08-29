import { createRouter, createWebHistory } from 'vue-router'
import Home from '@/views/Home.vue'
import RestaurantList from '@/views/RestaurantList.vue'
import RestaurantDetail from '@/views/RestaurantDetail.vue'

const router = createRouter({
  history: createWebHistory(),
  routes: [
    {
      path: '/',
      name: 'home',
      component: Home,
      meta: {
        title: '你要吃什麼'
      }
    },
    {
      path: '/restaurants',
      name: 'restaurant-list',
      component: RestaurantList,
      meta: {
        title: '餐廳列表'
      }
    },
    {
      path: '/restaurant/:id',
      name: 'restaurant-detail',
      component: RestaurantDetail,
      props: true,
      meta: {
        title: '餐廳詳情'
      }
    }
  ]
})

router.beforeEach((to) => {
  document.title = `${to.meta.title} - What2Eat`
})

export default router