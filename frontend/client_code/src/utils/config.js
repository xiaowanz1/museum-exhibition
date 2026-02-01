const config = {
    get() {
        return {
            url : process.env.VUE_APP_BASE_API_URL + process.env.VUE_APP_BASE_API + '/',
            name: process.env.VUE_APP_BASE_API,
			menuList:[
				{
					name: '展品信息管理',
					icon: '',
					child:[

						{
							name:'展品信息',
                            url:'/index/zhanpinxinxiList'

						},
					]
				},
				{
					name: '新闻资讯管理',
					icon: '',
					child:[

						{
							name:'新闻资讯',
                            url:'/index/newsList'

						},
					]
				},
				{
					name: '留言板管理',
					icon: '',
					child:[

						{
							name:'留言板',
                            url:'/index/messagesList'

						},
					]
				},
				{
					name: '游览路线管理',
					icon: '',
					child:[

						{
							name:'游览路线',
                            url:'/index/youlanluxianList'

						},
					]
				},
				{
					name: '论坛交流',
					icon: '',
					child:[

						{
							name:'论坛交流',
                            url:'/index/forumList'

						},
					]
				},
				{
					name: '门票信息管理',
					icon: '',
					child:[

						{
							name:'门票信息',
                            url:'/index/menpiaoxinxiList'

						},
					]
				},
			]
        }
    },
    getProjectName(){
        return {
            projectName: `“华章”博物馆游览系统`
        } 
    }
}
export default config
