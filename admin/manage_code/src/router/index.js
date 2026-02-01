	import {
		createRouter,
		createWebHashHistory
	} from 'vue-router'
	import news from '@/views/news/list'
	import youlanluxian from '@/views/youlanluxian/list'
	import yudingxinxi from '@/views/yudingxinxi/list'
    import menu_manage from '@/views/menu_manage/list'
	import storeup from '@/views/storeup/list'
	import users from '@/views/users/list'
	import canguantixing from '@/views/canguantixing/list'
	import zhanpinleixing from '@/views/zhanpinleixing/list'
	import forum from '@/views/forum/list'
	import shejiaofenxiang from '@/views/shejiaofenxiang/list'
	import zhanpinxinxi from '@/views/zhanpinxinxi/list'
	import yonghu from '@/views/yonghu/list'
	import chat from '@/views/chat/list'
	import messages from '@/views/messages/list'
	import menpiaoxinxi from '@/views/menpiaoxinxi/list'
	import config from '@/views/config/list'
	import usersCenter from '@/views/users/center'

export const routes = [{
		path: '/login',
		name: 'login',
		component: () => import('../views/login.vue')
	},{
		path: '/',
		name: '首页',
		component: () => import('../views/index'),
		children: [{
			path: '/',
			name: '首页',
			component: () => import('../views/HomeView.vue'),
			meta: {
				affix: true
			}
		}, {
			path: '/updatepassword',
			name: '修改密码',
			component: () => import('../views/updatepassword.vue')
		}
		
		,{
			path: '/usersCenter',
			name: '管理员个人中心',
			component: usersCenter
		}
		,{
			path: '/news',
			name: '新闻资讯',
			component: news
		}
		,{
			path: '/youlanluxian',
			name: '游览路线',
			component: youlanluxian
		}
		,{
			path: '/yudingxinxi',
			name: '预定信息',
			component: yudingxinxi
		}
        ,{
            path: '/menu',
            name: '菜单权限管理',
            component: menu_manage
        }
		,{
			path: '/storeup',
			name: '我的收藏',
			component: storeup
		}
		,{
			path: '/users',
			name: '管理员',
			component: users
		}
		,{
			path: '/canguantixing',
			name: '参观提醒',
			component: canguantixing
		}
		,{
			path: '/zhanpinleixing',
			name: '展品类型',
			component: zhanpinleixing
		}
		,{
			path: '/forum',
			name: '我的发布',
			component: forum
		}
		,{
			path: '/shejiaofenxiang',
			name: '社交分享',
			component: shejiaofenxiang
		}
		,{
			path: '/zhanpinxinxi',
			name: '展品信息',
			component: zhanpinxinxi
		}
		,{
			path: '/yonghu',
			name: '用户',
			component: yonghu
		}
		,{
			path: '/chat',
			name: '在线咨询',
			component: chat
		}
		,{
			path: '/messages',
			name: '留言板',
			component: messages
		}
		,{
			path: '/menpiaoxinxi',
			name: '门票信息',
			component: menpiaoxinxi
		}
		,{
			path: '/config',
			name: '轮播图',
			component: config
		}
		]
	},
]

const router = createRouter({
	history: createWebHashHistory(process.env.BASE_URL),
	routes
})

export default router
