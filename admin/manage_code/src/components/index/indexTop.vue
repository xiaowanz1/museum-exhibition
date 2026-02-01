<template>
	<div class="top_view">
		<div class="top_left_view">
			<div v-if="date&&weather" class="weather_time_view">
			</div>
		</div>

		<div class="projectTitle">“华章”博物馆游览系统</div>
		<div class="top_right_view">
			<el-dropdown class="avatar-container" trigger="hover">
				<div class="avatar-wrapper">
					<div class="nickname">欢迎 {{$toolUtil.storageGet('adminName')}}</div>
					<img class="user-avatar" :src="store.getters['user/avatar']">
					<el-icon class="el-icon-arrow-down">
						<arrow-down />
					</el-icon>
				</div>
				<template #dropdown>
					<el-dropdown-menu class="user-dropDown" slot="dropdown">
						<el-dropdown-item class="center" @click="centerClick" >
							个人中心
						</el-dropdown-item>
						<el-dropdown-item class="password" @click="updatepasswordClick">
							修改密码
						</el-dropdown-item>
						<el-dropdown-item class="front">
							<span style="display:block;" @click="frontClick">系统前台</span>
						</el-dropdown-item>
						<el-dropdown-item class="loginOut">
							<span style="display:block;" @click="onLogout">退出登录</span>
						</el-dropdown-item>
					</el-dropdown-menu>
				</template>
			</el-dropdown>
		</div>
		<div class="breadcrumb-view">
			<el-breadcrumb separator="—">
				<el-breadcrumb-item v-for="(item,index) in breadcrumbList" :key="item.path">
					<i class="iconfont icon-zhuye2" v-if="!index"></i>
					<span @click="router.push(item.path)">{{item.name}}</span>
				</el-breadcrumb-item>
			</el-breadcrumb>
		</div>
	</div>
</template>

<script setup>
	import axios from 'axios'
    import moment from "moment"
	import {
		ElMessageBox
	} from 'element-plus'
	import {
		toRefs,
		defineEmits,
		getCurrentInstance,
		ref,
		onBeforeUnmount,
		computed,
	} from 'vue';

	import {
		useRouter,
		useRoute
	} from 'vue-router';
	const router = useRouter()
	const context = getCurrentInstance()?.appContext.config.globalProperties;
	const emit = defineEmits(['collapseChange'])
	const role = context?.$toolUtil.storageGet('sessionTable')
	const roleName = context?.$toolUtil.storageGet('role')
	const route = useRoute()
	let breadcrumbList = computed(()=>{
		let arr = route.matched.map(item=>({
			name:item.name,
			path:item.path
		}))
		return arr[arr.length-1].path=='/'?[arr[0]]:arr
	})

	const props = defineProps({
		collapse: Boolean
	})
	const {collapse} = toRefs(props)

	//获取用户信息
	import { useStore } from 'vuex'
	const store = useStore()
	const user = computed(()=>store.getters['user/session'])
	const avatar = ref(store.state.user.avatar)
	if(!store.state.user.session.id){
		store.dispatch('user/getSession').then(()=>{
            avatar.value = store.state.user.avatar
        })
	}
	const date = ref('')
	const timer = ref('')
	const interval = ref(null)
	onBeforeUnmount(()=>{
		clearInterval(interval.value)
	})
    interval.value = setInterval(() => {
        date.value = context?.$toolUtil.getCurDate()
        timer.value = context?.$toolUtil.getCurDateTime().split(' ')[1]
    }, 1000)
	const toggleClick = () => {
		emit('collapseChange')
	}
	// 退出登录
	const onLogout = () => {
		let toolUtil = context?.$toolUtil
		store.dispatch('delAllCachedViews')
		store.dispatch('delAllVisitedViews')
        store.dispatch('user/loginOut')
		toolUtil.storageClear()
		router.replace({
			name: "login"
		});
	}
	// 跳转前台
	const frontClick = () => {
        window.open(`${context.$config.url}client/index.html#/index/home`,'_blank')
	}
	// 个人中心
	const centerClick = () => {
		router.push(`/${role}Center`)
	}
	// 修改密码
	const updatepasswordClick = () => {
		router.push(`/updatepassword`)
	}
</script>

<style lang="scss" scoped>
	// 总盒子
	.top_view {
		// 左边盒子
		.top_left_view {
			.weather_time_view {
				display: flex;
				.weather {
					border: 1px solid #fff;
					padding: 0 20px;
					flex-direction: column;
					display: flex;
					font-size: 14px;
					border-width: 0 1px 0 0;
					line-height: 1;
					justify-content: center;
					align-items: center;
					.city {
						padding: 0 0 6px;
					}
					.wea {
					}
				}
				.time {
					padding: 0 20px;
					flex-direction: column;
					display: flex;
					font-size: 14px;
					line-height: 1;
					justify-content: center;
					align-items: center;
					.date {
						padding: 0 0 6px;
					}
					.timer {
					}
				}
			}
		}
		// 标题
		.projectTitle{
		}
		// 右部盒子
		.top_right_view{
			// 头像盒子
			.avatar-container {
				.avatar-wrapper {
					// 昵称
					.nickname {
					}
					// 头像
					.user-avatar {
					}
					// 图标
					.el-icon-arrow-down {
					}
				}
			}
		}
	}
	// 下拉盒子
	.el-dropdown-menu{
		background: #fff;
		// 下拉盒子itme
		:deep(.el-dropdown-menu__item){
			color: #fff;
			background: #123;
		}
		// item悬浮
		:deep(.el-dropdown-menu__item:hover){
			color: #333;
			background: #ff0;
		}
	}
</style>
<style>
.top_view img.user-avatar {
    width: 30px;
    height: 30px;
    border-radius: 50%;
    margin-right: 10px;
}

.top_view {
    display: flex;
    align-items: center;
    background: #fff;
    padding: 0;
    width: 100%;
    flex-wrap: wrap;
    background-size: 100% 100%;
    color: #000;
}

.top_view .top_left_view {
    display: none;
}

.top_view .projectTitle {
    font-size: 28px;
    order: 1;
    margin-right: auto;
    padding-left: 20px;
    line-height: 60px;
}

.top_view .actionBar {
    display: flex;
}

.top_view .notice-btn {
    order: 2;
    border: none;
    background: none;
}

.top_view .top_right_view {
    order: 3;
    margin-left: 30px;
    padding-right: 20px;
}

.top_view .avatar-wrapper {
    display: flex;
    align-items: center;
}

.top_view .avatar-wrapper .nickname {
    order: 2;
}

.top_view .avatar-wrapper i {
    order: 3;
}
.top_view .el-dropdown-menu__item:focus,.top_view  .el-dropdown-menu__item:not(.is-disabled):hover {
    color: var(--theme);
}

.top_view .breadcrumb-view {
    width: 100%;
    order: 9;
    height: 50px;
    background: var(--theme);
    position: relative;
    padding: 12px 10%;
    border-bottom: 1px solid;
    color: #fff;
    margin-top: 64px;
}

.top_view .el-breadcrumb__item {
    line-height: 30px;
    font-size: 14px;
}

.top_view .el-breadcrumb__separator {
    line-height: 30px;
    color: #000;
}

.top_view .weather {
    order: 1;
    display: flex;
    line-height: 30px;
    column-gap: 4px;
}

.top_view .nowDate {
    order: 1;
    margin-left: 20px;
}

.top_view .el-breadcrumb__inner {
    color: #fff!important;
}

.top_view .el-breadcrumb__separator {
    color: #fff!important;
}
</style>