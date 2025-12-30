import { createRouter, createWebHistory } from 'vue-router';

const routes = [
  {
    path: '/',
    component: () => import('@/views/layout/index.vue'),
    redirect: '/medicine',
    children: [
      {
        path: 'medicine',
        name: 'Medicine',
        component: () => import('@/views/medicine/index.vue'),
        meta: { title: '药品管理', icon: 'Medicine' }
      },
      {
        path: 'medicine/add',
        name: 'MedicineAdd',
        component: () => import('@/views/medicine/form.vue'),
        meta: { title: '新增药品', activeMenu: '/medicine' },
        hidden: true
      },
      {
        path: 'medicine/edit/:id',
        name: 'MedicineEdit',
        component: () => import('@/views/medicine/form.vue'),
        meta: { title: '编辑药品', activeMenu: '/medicine' },
        hidden: true
      },
      {
        path: 'medicine/detail/:id',
        name: 'MedicineDetail',
        component: () => import('@/views/medicine/detail.vue'),
        meta: { title: '药品详情', activeMenu: '/medicine' },
        hidden: true
      },
      {
        path: 'expiring',
        name: 'Expiring',
        component: () => import('@/views/expiring/index.vue'),
        meta: { title: '过期预警', icon: 'Warning' }
      }
    ]
  },
  {
    path: '/404',
    component: () => import('@/views/error/404.vue'),
    hidden: true
  },
  {
    path: '/:pathMatch(.*)*',
    redirect: '/404',
    hidden: true
  }
];

const router = createRouter({
  history: createWebHistory(),
  routes
});

export default router; 