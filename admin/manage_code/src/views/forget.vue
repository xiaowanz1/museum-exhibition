<template>
	<div>
		<div class="forget_view">
			<el-form :model="forgetForm" class="forget_box">
				<div class="forget_title">“华章”博物馆游览系统{{pageType==1?'输入账号':pageType==2?'输入密保':'重置密码'}}</div>
				<div class="tab_view">
					<div class="header_number" :class="pageType>1?'header_number2':pageType==1?'header_number1':''"><div class="number" v-if="pageType<2">1</div><div class="number" v-else><el-icon><Check /></el-icon></div></div>
					<div class="header_number" :class="pageType>2?'header_number2':pageType==2?'header_number1':''"><div class="number" v-if="pageType<3">2</div><div class="number" v-else><el-icon><Check /></el-icon></div></div>
					<div class="header_number" :class="pageType==3?'header_number1':''"><div class="number">3</div></div>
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
	} from 'vue';
    import { useRoute } from 'vue-router'
    const route = useRoute()
	const context = getCurrentInstance()?.appContext.config.globalProperties;
    onMounted(()=>{
    })
	const pageType = ref(1)
	const forgetForm = ref({})
	const userForm = ref({})
	//返回登录
	const close = () => {
		context?.$router.push({
			path: "/login"
		});
	}
</script>

<style lang="scss" scoped>
	.forget_view {
        background-image: url("http://clfile.zggen.cn/20241010/d968a01077e341098969d5724ec48fca.webp")!important;
		// 表单盒子
		.forget_box {
			// 标题
			.forget_title {
			}
			// tab
			// 盒子
			.tab_view {
				padding: 0 0 50px;
				display: flex;
				width: 100%;
				align-items: center;
				// 默认样式
				.header_number{
					display: flex;
					width: 100%;
					font-size: 24px;
					justify-content: center;
					align-items: center;
					.number{
						border: 4px solid #ddd;
						border-radius: 50%;
						color: #aaa;
						display: flex;
						width: 40px;
						justify-content: center;
						align-items: center;
						height: 40px;
					}
				}
				// 当前样式
				.header_number1{
					.number{
						margin: 0 30px;
						color: var(--theme);
						background: #efefef;
						width: 50px;
						font-size: 30px;
						border-color: var(--theme);
						height: 50px;
					}
				}
				// 完成样式
				.header_number2{
					.number{
						color: var(--theme);
						border-color: var(--theme);
					}
				}
			}
			// item
			.list_item {
				// label
				.item_label {
				}
				// 输入框
				:deep(.list_inp) {
				}
				//下拉框样式
				:deep(.list_sel) {
					//去掉默认样式
					.select-trigger{
						height: 100%;
						.el-input{
							height: 100%;
						}
					}
				}
			}
			// 按钮盒子
			.list_btn {
				// 获取密保
				:deep(.el-button--success) {
				}
				// 获取密保悬浮
				:deep(.el-button--success:hover) {
				}
				// 确认密保
				:deep(.el-button--primary) {
				}
				// 确认密保悬浮
				:deep(.el-button--primary:hover) {
				}
				// 重置密码
				:deep(.el-button--warning) {
				}
				// 重置密码悬浮
				:deep(.el-button--warning:hover) {
				}
				.r-login {
				}
			}
		}
	}

	
</style>
<style>
.forget_view {
    min-height: 100vh;
    position: relative;
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    background-image: url(http://clfile.zggen.cn/20240724/b0645dd6c97b41a799e314b57fba5f08.png);
    background-position: center center;
    background-size: 100% 100% !important;
    background-repeat: no-repeat;
    background-attachment: initial;
    background-origin: initial;
    background-clip: initial;
    background-color: initial;
}


.forget_box{
   width: 500px;
   margin:0 auto;
   padding: 30px 50px 40px 50px;
   background: #fff;
   border-radius: 10px;
   transform: scale(1);
   -webkit-transform: scale(1);
   -ms-transform: scale(1);
   z-index: 5;
}
.forget_box:before {
   content: "";
   width: 100%;
   height: 30px;
   border-radius: 10px;
   position: absolute;
   top: -10px;
   background: rgba(255, 255, 255, .6);
   left: 0;
   transform: scale(.95);
   -webkit-transform: scale(.95);
   -ms-transform: scale(.95);
   z-index: -1;
}


.forget_title{
   width: 100%;
   float: left;
   line-height: 46px;
   font-size:24px;
   font-weight: 600;
   letter-spacing: 2px;
   color: #000;
   position: relative;
   margin-bottom:20px;
   text-align: center;
}


.list_item{  display: flex; align-items: center;  width: 100%; justify-content: flex-start; margin: 10px 0px;  }
.list_item .item_label {margin-right:10px;white-space: nowrap;font-size: 16px;color: #808080;}
.list_item .item_label i {  font-size:24px; color:#999;  }
.list_item .list_inp{width:100%;border: 1px solid #808080;height:40px;line-height:40px;font-size: 16px;padding: 0 10px;}
.list_item .el-select{width:100%;border: 1px solid #808080;padding: 0 10px;height:40px;line-height:40px;font-size: 16px;color:#999;}
.list_item .el-select .el-input__inner{ font-size: 16px;  color:#999;  }

.list_type{ margin-bottom:20px;  }


.list_btn{  text-align:center;  }

.list_btn .el-button{width: 100%;height: 50px;line-height: 46px;border: none;font-weight: 600;font-size: 20px;color: #fff;margin-bottom:20px;padding:0;margin-top:20px;background: linear-gradient( 180deg, #F5BC3E 0%, #FDE464 100%);border-radius: 0;} 
.list_btn .r-login{  font-size: 16px; color: #999;  } 
.list_btn .r-login:hover{cursor:pointer;color: var(--theme);}

</style>