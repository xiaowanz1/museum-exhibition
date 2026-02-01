<template>
	<div class="menu_wrapper">
		<el-menu :default-openeds="[]" :unique-opened="true" :default-active="menuIndex" class="menu_view" mode="horizontal"
		 :ellipsis="false">
			<el-menu-item class="first-item" index="/" @click="menuHandler('')">
				<i class="iconfont icon-zhuye2"></i>
				<span>首页</span>
			</el-menu-item>
			<template v-for=" (item,index) in menuList.backMenu" :key="item.menu">
				<el-sub-menu class="first-item" :index="item.menu" popper-class="menu_popper">
					<template #title>
						<i class="iconfont" :class="item.fontClass"></i>
						<span>{{ item.menu }}</span>
					</template>
					<el-menu-item class="second-item" v-for=" (child,sort) in item.child" :key="sort"
						:index="getPath(child.classname||child.tableName,child.menuJump)"
						@click="menuHandler(child.classname||child.tableName,child.menuJump)">{{ child.menu }}
					</el-menu-item>
				</el-sub-menu>
			</template>
		</el-menu>
	</div>
</template>

<script setup>
	import menu from '@/utils/menu'
	import {
		ref,
		toRefs,
		getCurrentInstance,
		nextTick,
        watch
	} from 'vue';
	import { useStore } from 'vuex'
	const store = useStore()
	const context = getCurrentInstance()?.appContext.config.globalProperties;
	//props
	const props = defineProps({
		collapse: Boolean
	})
	const {
		collapse
	} = toRefs(props)
	//data
	const menuList = ref([])
	const role = ref('')
	//权限验证
	const btnAuth = (e,a)=>{
		return context?.$toolUtil.isAuth(e,a)
	}
	const init = () => {
		const menus = menu.list()
		if (menus) {
			menuList.value = menus
		}
		role.value = context?.$toolUtil.storageGet('role')

		for (let i = 0; i < menuList.value.length; i++) {
			if (menuList.value[i].roleName == role.value) {
				menuList.value = menuList.value[i];
				break;
			}
		}
	}
    // 默认菜单index
    const menuIndex = ref('')
    watch(() => context.$router.currentRoute.value,(value, oldValue) => {
        menuIndex.value = decodeURIComponent(value.fullPath)
    },{
        immediate:true
    })
	const getPath = (name,menuJump) => {
        if(name == 'center'){
            return `/${role.value}Center`
        }else if(name == 'storeup'){
            return `/storeup?type=${menuJump}`
        }else if(name == 'exampaper' && menuJump == '12'){
            return '/exampaperlist'
        }else if(name == 'examrecord' && menuJump == '22'){
            return '/examfailrecord'
        }else{
            return `/${name}${menuJump?'?menuJump='+menuJump:''}`
        }
	}
    const menuHandler = (name,menuJump) => {
        let url = getPath(name,menuJump)
        context.$router.push(url)
    }
	init()
</script>

<style lang="scss" scoped>
	.el-sub-menu__hide-arrow{
		display: block !important;
	}
	// 总盒子
	.menu_view {
		:deep(.first-item.el-sub-menu) {
		}
		// 一级菜单
		:deep(.first-item) {
			&.el-sub-menu{
			}
			&.el-menu-item,>.el-sub-menu__title{
			}
			// 悬浮
			&.el-menu-item:hover,>.el-sub-menu__title:hover{
			}
			// 图标
			.iconfont {
			}
		
			// 标题
			span {
			}
		
			//箭头
			.el-sub-menu__icon-arrow {
			}
		}
		// 选中
		:deep(.is-active){
			&.el-menu-item{
			}
			&.el-sub-menu>.el-sub-menu__title{
			}
		}
	}
</style>
<style lang="scss">
	// 二级
	.menu_popper {
		border:none !important;
		background: none !important;

		// 二级总盒子
		.el-menu--popup {
		}

		// 二级菜单
		.second-item {
		}
		
		// 选中
		.is-active {
		}
		
		// 悬浮
		.second-item:hover {
		}
	}
</style>
<style>
.menu_wrapper {
    background-image: url(http://clfile.zggen.cn/20241013/99a70efca19540e9994565436f3a4a34.webp);
    display: flex;
    justify-content: center;
    margin: 0 50px;
    position: absolute;
    top: 50px;
    left: 0;
    width: calc(100% - 100px);
    background-size: 100% 100%;
    padding: 19px 0;
}

.menu_wrapper .first-item.is-active {
    border: none!important;
    color: var(--theme)!important;
}

.menu_wrapper .first-item:hover {
    color: var(--theme)!important;
}

.menu_wrapper .menu_view {
    border-bottom: none!important;
}

.menu_wrapper .first-item.is-active .el-sub-menu__title {
    color: var(--theme)!important;
    border: none!important;
}

.menu_wrapper .first-item {
    padding: 0 10px;
    color: #000!important;
}

.menu_wrapper .first-item .el-sub-menu__title {
    color: #000!important;
}
.menu_wrapper .menu_view {
    width: 80%;
    overflow: auto;
}

.menu_wrapper .menu_view::-webkit-scrollbar { background: none;height: 9px;}

.menu_wrapper .menu_view::-webkit-scrollbar-thumb {
    background: #ccc;
    border-radius: 4px;
}
</style>