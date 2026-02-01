import { createRouter, createWebHashHistory } from 'vue-router'
import index from '../views'
import home from '../views/pages/home.vue'
import login from '../views/pages/login.vue'
import newsList from '@/views/pages/news/list'
import forumList from '@/views/pages/forum/list'
import yonghuList from '@/views/pages/yonghu/list'
import yonghuDetail from '@/views/pages/yonghu/formModel'
import yonghuAdd from '@/views/pages/yonghu/formAdd'
import yonghuRegister from '@/views/pages/yonghu/register'
import yonghuCenter from '@/views/pages/yonghu/center'
import zhanpinleixingList from '@/views/pages/zhanpinleixing/list'
import zhanpinleixingDetail from '@/views/pages/zhanpinleixing/formModel'
import zhanpinleixingAdd from '@/views/pages/zhanpinleixing/formAdd'
import zhanpinxinxiList from '@/views/pages/zhanpinxinxi/list'
import zhanpinxinxiDetail from '@/views/pages/zhanpinxinxi/formModel'
import zhanpinxinxiAdd from '@/views/pages/zhanpinxinxi/formAdd'
import youlanluxianList from '@/views/pages/youlanluxian/list'
import youlanluxianDetail from '@/views/pages/youlanluxian/formModel'
import youlanluxianAdd from '@/views/pages/youlanluxian/formAdd'
import storeupList from '@/views/pages/storeup/list'
import menpiaoxinxiList from '@/views/pages/menpiaoxinxi/list'
import menpiaoxinxiDetail from '@/views/pages/menpiaoxinxi/formModel'
import menpiaoxinxiAdd from '@/views/pages/menpiaoxinxi/formAdd'
import yudingxinxiList from '@/views/pages/yudingxinxi/list'
import yudingxinxiDetail from '@/views/pages/yudingxinxi/formModel'
import yudingxinxiAdd from '@/views/pages/yudingxinxi/formAdd'
import messagesList from '@/views/pages/messages/list'
import canguantixingList from '@/views/pages/canguantixing/list'
import canguantixingDetail from '@/views/pages/canguantixing/formModel'
import canguantixingAdd from '@/views/pages/canguantixing/formAdd'
import shejiaofenxiangList from '@/views/pages/shejiaofenxiang/list'
import shejiaofenxiangDetail from '@/views/pages/shejiaofenxiang/formModel'
import shejiaofenxiangAdd from '@/views/pages/shejiaofenxiang/formAdd'

const routes = [{
		path: '/',
		redirect: '/index/home'
	},
	{
		path: '/index',
		component: index,
		children: [{
			path: 'home',
			component: home
		}
		, {
			path: 'newsList',
			component: newsList
		}
		, {
			path: 'forumList',
			component: forumList
		}
		, {
			path: 'yonghuList',
			component: yonghuList
		}, {
			path: 'yonghuDetail',
			component: yonghuDetail
		}, {
			path: 'yonghuAdd',
			component: yonghuAdd
		}
		, {
			path: 'yonghuCenter',
			component: yonghuCenter
		}
		, {
			path: 'zhanpinleixingList',
			component: zhanpinleixingList
		}, {
			path: 'zhanpinleixingDetail',
			component: zhanpinleixingDetail
		}, {
			path: 'zhanpinleixingAdd',
			component: zhanpinleixingAdd
		}
		, {
			path: 'zhanpinxinxiList',
			component: zhanpinxinxiList
		}, {
			path: 'zhanpinxinxiDetail',
			component: zhanpinxinxiDetail
		}, {
			path: 'zhanpinxinxiAdd',
			component: zhanpinxinxiAdd
		}
		, {
			path: 'youlanluxianList',
			component: youlanluxianList
		}, {
			path: 'youlanluxianDetail',
			component: youlanluxianDetail
		}, {
			path: 'youlanluxianAdd',
			component: youlanluxianAdd
		}
        , {
            path: 'storeupList',
            component: storeupList
        }
		, {
			path: 'menpiaoxinxiList',
			component: menpiaoxinxiList
		}, {
			path: 'menpiaoxinxiDetail',
			component: menpiaoxinxiDetail
		}, {
			path: 'menpiaoxinxiAdd',
			component: menpiaoxinxiAdd
		}
		, {
			path: 'yudingxinxiList',
			component: yudingxinxiList
		}, {
			path: 'yudingxinxiDetail',
			component: yudingxinxiDetail
		}, {
			path: 'yudingxinxiAdd',
			component: yudingxinxiAdd
		}
		, {
			path: 'messagesList',
			component: messagesList
		}
		, {
			path: 'canguantixingList',
			component: canguantixingList
		}, {
			path: 'canguantixingDetail',
			component: canguantixingDetail
		}, {
			path: 'canguantixingAdd',
			component: canguantixingAdd
		}
		, {
			path: 'shejiaofenxiangList',
			component: shejiaofenxiangList
		}, {
			path: 'shejiaofenxiangDetail',
			component: shejiaofenxiangDetail
		}, {
			path: 'shejiaofenxiangAdd',
			component: shejiaofenxiangAdd
		}
		]
	},
	{
		path: '/login',
		component: login
	}
	,{
		path: '/yonghuRegister',
		component: yonghuRegister
	}
]

const router = createRouter({
  history: createWebHashHistory(process.env.BASE_URL),
  routes
})

export default router
