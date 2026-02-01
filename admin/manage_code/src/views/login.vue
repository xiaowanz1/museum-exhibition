<template>
	<div>
		<div class="login_view">
			<el-form :model="loginForm" class="login_form">
				<div class="title_view">
                    “华章”博物馆游览系统登录
                </div>
				<div class="tabView" v-if="userList.length>1">
					<div class="tab" :style="{'width':`calc(100% / ${userList.length})`}"
						:class="loginForm.role==item.roleName?'tabActive':''" v-for="(item,index) in userList"
						:key="index" @click="tabClick(item.roleName)">{{item.roleName}}</div>
				</div>
				<div class="list_item" v-if="loginType==1">
					<div class="list_label">
						账号：
					</div>
					<input class="list_inp" v-model="loginForm.username" placeholder="请输入账号" name="username" />
				</div>
				<div class="list_item" v-if="loginType==1">
					<div class="list_label">
						密码：
					</div>
					<input class="list_inp" v-model="loginForm.password" type="password" placeholder="请输入密码" @keydown.enter.native="handleLogin"  />
				</div>
				<div class="btn_view">
					<el-button class="login" v-if="loginType==1" type="success" @click="handleLogin">登录</el-button>
				</div>
			</el-form>
		</div>
	</div>
</template>
<script setup>
	import {
		ref,
		getCurrentInstance,
		nextTick,
		onMounted,
	} from "vue";
	import { useStore } from 'vuex'
	const store = useStore()
	const userList = ref([])
	const menus = ref([])
	const loginForm = ref({
		role: '',
		username: '',
		password: ''
	})
	const tableName = ref('')
	const loginType = ref(1)
	const context = getCurrentInstance()?.appContext.config.globalProperties;
	//登录用户tab切换
	const tabClick = (role) => {
		loginForm.value.role = role
		
	}
	const handleLogin = () => {
		if (!loginForm.value.username) {
			context?.$toolUtil.message('请输入用户名', 'error')
			
			return;
		}
		if (!loginForm.value.password) {
			context?.$toolUtil.message('请输入密码', 'error')
			return;
		}
		if (userList.value.length > 1) {
			if (!loginForm.value.role) {
				context?.$toolUtil.message('请选择角色', 'error')
				verifySlider.value.reset()
				return;
			}
			for (let i = 0; i < menus.value.length; i++) {
				if (menus.value[i].roleName == loginForm.value.role) {
					tableName.value = menus.value[i].pathName||menus.value[i].tableName;
				}
			}
		} else {
			tableName.value = userList.value[0].pathName||userList.value[0].tableName;
			loginForm.value.role = userList.value[0].roleName;
		}
		login()
	}
	const login = () => {
		context?.$http({
			url: `${tableName.value}/login?username=${loginForm.value.username}&password=${loginForm.value.password}`,
			method: 'post'
		}).then(res => {
			context?.$toolUtil.storageSet("Token", res.data.token);
			context?.$toolUtil.storageSet("role", loginForm.value.role);
			context?.$toolUtil.storageSet("sessionTable", tableName.value);
			context?.$toolUtil.storageSet("adminName", loginForm.value.username);
			store.dispatch('user/getSession')	//vuex中获取用户信息并保存
			context?.$router.push('/')
		}, err => {
		})
	}
	//获取菜单
	const getMenu=()=> {
      let params = {
        page: 1,
        limit: 1,
        sort: 'id',
      }

      context?.$http({
        url: "menu/list",
        method: "get",
        params: params
      }).then(res => {
          menus.value = JSON.parse(res.data.data.list[0].menujson)
          for (let i = 0; i < menus.value.length; i++) {
            if (menus.value[i].hasBackLogin=='是') {
              userList.value.push(menus.value[i])
            }
          }
			loginForm.value.role = userList.value[0].roleName
          context?.$toolUtil.storageSet("menus", JSON.stringify(menus.value));
      })
    }
	//初始化
	const init = () => {
		getMenu();
	}
	onMounted(()=>{
		init()
		

	})
</script>

<style lang="scss" scoped>
	.login_view {
        background-image: url("http://clfile.zggen.cn/20241010/d968a01077e341098969d5724ec48fca.webp")!important;
		// 表单盒子
		.login_form {
		}
		.title_view {
		}
		// item盒子
		.list_item {
			// label
			.list_label {
			}
			// 输入框
			.list_inp {
			}
		}
		// 用户类型样式
		.tabView{
			// 默认样式
			.tab{
			}
			// 选中样式
			.tabActive{
			}
		}
		// 按钮盒子
		.btn_view {
			// 登录
			.login {
			}
		}
	}

</style>
<style>
.login_view {
    min-height: 100vh;
    position: relative;
    display: flex;
    flex-direction: column;
    align-items: center;
    padding-top: 21vh;
    padding-bottom: 10vh;
    background-position: center center;
    background-size: 100% 100% !important;
    background-repeat: no-repeat;
    background-attachment: fixed;
    background-origin: initial;
    background-clip: initial;
    background-color: initial;
}
.login_view form.el-form.login_form {
    position: relative;
    width: 700px;
    background: rgba(255,255,255,0.5);
    border-radius: 0px 0px 0px 0px;
    border: 2px solid #FFFFFF;
    padding: 110px 50px 40px;
    z-index: 1;
}
.login_view .list_item:nth-child(2) {
    margin-top: 60px;
}

.login_view .list_item {
    background: none;
    border-radius: 5px 5px 5px 5px;
    border: none;
    margin: 0 40px 30px;
    display: flex;
}

.login_view .title_view {
    font-weight: 600;
    font-size: 26px;
    color: #000;
    line-height: 1.5;
    position: absolute;
    top: 25px;
    width: 100%;
    text-align: center;
    left: 0;
}


.login_view .tabView {
    display: flex;
    line-height: 50px;
    text-align: center;
    margin-bottom: 50px;
    background: #F5F6F6;
    box-shadow: inset 0px -2px 6px 0px rgba(10,37,64,0.35), 0px 30px 60px -30px rgba(0,0,0,0.3), 0px 50px 100px -20px rgba(50,50,93,0.25);
    border-radius: 5px 5px 5px 5px;
    padding: 0 10px;
}

.login_view .tab {
    position: relative;
    cursor: pointer;
    color: #000;
}

.login_view .tab:first-child::before {
    display: none;
}

.login_view .tab.tabActive {
    color: #fff;
    background: linear-gradient( 180deg, #F5BC3E 0%, #FDE464 100%);
    box-shadow: inset 0px -2px 6px 0px rgba(10,37,64,0.35), 0px 30px 60px -30px rgba(0,0,0,0.3), 0px 50px 100px -20px rgba(50,50,93,0.25);
}

.login_view .list_label {
    background: none;
    color: #808080;
    text-align: right;
    line-height: 40px;
    width: 120px;
    font-size: 16px;
    border-radius: 5px 5px 5px 5px;
}

.login_view input.list_inp {
    background: #fff;
    width: 300px;
    border: 1px solid #808080;
    padding: 0 10px;
    flex: 1;
}

.login_view .btn_view {
    display: flex;
    flex-wrap: wrap;
    margin: 70px 40px 0;
    row-gap: 20px;
    font-size: 18px;
    justify-content: center;
}

.login_view .el-button.login {
    width: 100%;
    background: var(--theme);
    box-shadow: none;
    border: none;
    height: 50px;
    line-height: 50px;
    padding: 0;
}

.login_view .el-button.forget {width: 100%;color: #9E9E9E;border: none;}

.login_view .el-button {
    font-size: 18px;
}

.login_view .el-button.register {
    color: #969696;
    background: none;
    border: none;
}

.login_view .face {
    line-height: 40px;
    font-size: 16px;
    position: relative;
    cursor: pointer;
    text-align: center;
    width: 100%;
}



.login_view .listCode_view {
    display: flex;
    margin: 0 40px;
    align-items: center;
}

.login_view .listCode_label {
    width: 120px;
    color: #808080;
    text-align: right;
}

.login_view input.listCode_inp {
    flex: 1;
    padding: 0 10px;
    height: 40px;
}

.login_view .listCode_btn {
    width: 120px;
    height: 40px;
    background: linear-gradient( 180deg, #F5BC3E 0%, #FDE464 100%);
    display: flex;
    align-items: center;
    justify-content: center;
    font-size: 30px;
    margin-left: 10px;
}

.login_view form.el-form.login_form:before {
    content: '';
    background: #fff;
    width: calc(100% - 100px);
    height: calc(100% - 150px);
    position: absolute;
    top: 110px;
    left: 50px;
    z-index: -1;
}
</style>