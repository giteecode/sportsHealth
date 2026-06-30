import Vue from 'vue';
//配置路由
import VueRouter from 'vue-router'
Vue.use(VueRouter);
//1.创建组件
import Index from '@/views/index'
import Home from '@/views/home'
import Login from '@/views/login'
import NotFound from '@/views/404'
import UpdatePassword from '@/views/update-password'
import pay from '@/views/pay'
import register from '@/views/register'
import center from '@/views/center'
	import yonghu from '@/views/modules/yonghu/list'
	import shipinleixing from '@/views/modules/shipinleixing/list'
	import yundongshipin from '@/views/modules/yundongshipin/list'
	import yinshifenlei from '@/views/modules/yinshifenlei/list'
	import jiankangyinshi from '@/views/modules/jiankangyinshi/list'
	import tiezifenlei from '@/views/modules/tiezifenlei/list'
	import tiezixinxi from '@/views/modules/tiezixinxi/list'
	import syslog from '@/views/modules/syslog/list'
	import jiankangshuju from '@/views/modules/jiankangshuju/list'
	import news from '@/views/modules/news/list'
	import newstype from '@/views/modules/newstype/list'
	import chat from '@/views/modules/chat/list'
	import emailregistercode from '@/views/modules/emailregistercode/list'
	import sensitivewords from '@/views/modules/sensitivewords/list'
	import users from '@/views/modules/users/list'
	import discusstiezixinxi from '@/views/modules/discusstiezixinxi/list'
import config from '@/views/modules/config/list'

//2.配置路由   注意：名字
export const routes = [{
	path: '/',
	name: '系统首页',
	component: Index,
	children: [{
		// 这里不设置值，是把main作为默认页面
		path: '/',
		name: '系统首页',
		component: Home,
		meta: {icon:'', title:'center', affix: true}
	}, {
		path: '/updatePassword',
		name: '修改密码',
		component: UpdatePassword,
		meta: {icon:'', title:'updatePassword'}
	}, {
		path: '/pay',
		name: '支付',
		component: pay,
		meta: {icon:'', title:'pay'}
	}, {
		path: '/center',
		name: '个人信息',
		component: center,
		meta: {icon:'', title:'center'}
	}
	,{
		path: '/yonghu',
		name: '用户',
		component: yonghu
	}
	,{
		path: '/shipinleixing',
		name: '视频类型',
		component: shipinleixing
	}
	,{
		path: '/yundongshipin',
		name: '运动视频',
		component: yundongshipin
	}
	,{
		path: '/yinshifenlei',
		name: '饮食分类',
		component: yinshifenlei
	}
	,{
		path: '/jiankangyinshi',
		name: '健康饮食',
		component: jiankangyinshi
	}
	,{
		path: '/tiezifenlei',
		name: '帖子分类',
		component: tiezifenlei
	}
	,{
		path: '/tiezixinxi',
		name: '帖子信息',
		component: tiezixinxi
	}
	,{
		path: '/syslog',
		name: '系统日志',
		component: syslog
	}
	,{
		path: '/jiankangshuju',
		name: '健康数据',
		component: jiankangshuju
	}
	,{
		path: '/news',
		name: '公告资讯',
		component: news
	}
	,{
		path: '/newstype',
		name: '资讯分类',
		component: newstype
	}
	,{
		path: '/chat',
		name: '智能AI',
		component: chat
	}
	,{
		path: '/emailregistercode',
		name: '邮箱验证码',
		component: emailregistercode
	}
	,{
		path: '/sensitivewords',
		name: '敏感词',
		component: sensitivewords
	}
	,{
		path: '/users',
		name: '管理员',
		component: users
	}
	,{
		path: '/discusstiezixinxi',
		name: '帖子信息评论',
		component: discusstiezixinxi
	}
	,{
		path: '/config/:type',
		name: '配置管理',
		component: config
	}
	]
	},
	{
		path: '/login',
		name: 'login',
		component: Login,
		meta: {icon:'', title:'login'}
	},
	{
		path: '/register',
		name: 'register',
		component: register,
		meta: {icon:'', title:'register'}
	},
	{
		path: '*',
		component: NotFound
	}
]
//3.实例化VueRouter  注意：名字
const router = new VueRouter({
	mode: 'hash',
	/*hash模式改为history*/
	routes // （缩写）相当于 routes: routes
})
const originalPush = VueRouter.prototype.push
//修改原型对象中的push方法
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}
export default router;
