import VueRouter from 'vue-router'
//引入组件
import Index from '../pages'
import Home from '../pages/home/home'
import Login from '../pages/login/login'
import Register from '../pages/register/register'
import Center from '../pages/center/center'
import Storeup from '../pages/storeup/list'
import payList from '../pages/pay'

import yonghuList from '../pages/yonghu/list'
import yonghuDetail from '../pages/yonghu/detail'
import yonghuAdd from '../pages/yonghu/add'
import shipinleixingList from '../pages/shipinleixing/list'
import shipinleixingDetail from '../pages/shipinleixing/detail'
import shipinleixingAdd from '../pages/shipinleixing/add'
import yundongshipinList from '../pages/yundongshipin/list'
import yundongshipinDetail from '../pages/yundongshipin/detail'
import yundongshipinAdd from '../pages/yundongshipin/add'
import yinshifenleiList from '../pages/yinshifenlei/list'
import yinshifenleiDetail from '../pages/yinshifenlei/detail'
import yinshifenleiAdd from '../pages/yinshifenlei/add'
import jiankangyinshiList from '../pages/jiankangyinshi/list'
import jiankangyinshiDetail from '../pages/jiankangyinshi/detail'
import jiankangyinshiAdd from '../pages/jiankangyinshi/add'
import tiezifenleiList from '../pages/tiezifenlei/list'
import tiezifenleiDetail from '../pages/tiezifenlei/detail'
import tiezifenleiAdd from '../pages/tiezifenlei/add'
import tiezixinxiList from '../pages/tiezixinxi/list'
import tiezixinxiDetail from '../pages/tiezixinxi/detail'
import tiezixinxiAdd from '../pages/tiezixinxi/add'
import jiankangshujuList from '../pages/jiankangshuju/list'
import jiankangshujuDetail from '../pages/jiankangshuju/detail'
import jiankangshujuAdd from '../pages/jiankangshuju/add'
import News from '../pages/news/news-list'
import NewsDetail from '../pages/news/news-detail'
import newstypeList from '../pages/newstype/list'
import newstypeDetail from '../pages/newstype/detail'
import newstypeAdd from '../pages/newstype/add'
import emailregistercodeList from '../pages/emailregistercode/list'
import emailregistercodeDetail from '../pages/emailregistercode/detail'
import emailregistercodeAdd from '../pages/emailregistercode/add'
import sensitivewordsList from '../pages/sensitivewords/list'
import sensitivewordsDetail from '../pages/sensitivewords/detail'
import sensitivewordsAdd from '../pages/sensitivewords/add'
import discusstiezixinxiList from '../pages/discusstiezixinxi/list'
import discusstiezixinxiDetail from '../pages/discusstiezixinxi/detail'
import discusstiezixinxiAdd from '../pages/discusstiezixinxi/add'

const originalPush = VueRouter.prototype.push
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}

//配置路由
export default new VueRouter({
	routes:[
		{
      path: '/',
      redirect: '/index/home'
    },
		{
			path: '/index',
			component: Index,
			children:[
				{
					path: 'home',
					component: Home
				},
				{
					path: 'center',
					component: Center,
				},
				{
					path: 'pay',
					component: payList,
				},
				{
					path: 'storeup',
					component: Storeup
				},
				{
					path: 'yonghu',
					component: yonghuList
				},
				{
					path: 'yonghuDetail',
					component: yonghuDetail
				},
				{
					path: 'yonghuAdd',
					component: yonghuAdd
				},
				{
					path: 'shipinleixing',
					component: shipinleixingList
				},
				{
					path: 'shipinleixingDetail',
					component: shipinleixingDetail
				},
				{
					path: 'shipinleixingAdd',
					component: shipinleixingAdd
				},
				{
					path: 'yundongshipin',
					component: yundongshipinList
				},
				{
					path: 'yundongshipinDetail',
					component: yundongshipinDetail
				},
				{
					path: 'yundongshipinAdd',
					component: yundongshipinAdd
				},
				{
					path: 'yinshifenlei',
					component: yinshifenleiList
				},
				{
					path: 'yinshifenleiDetail',
					component: yinshifenleiDetail
				},
				{
					path: 'yinshifenleiAdd',
					component: yinshifenleiAdd
				},
				{
					path: 'jiankangyinshi',
					component: jiankangyinshiList
				},
				{
					path: 'jiankangyinshiDetail',
					component: jiankangyinshiDetail
				},
				{
					path: 'jiankangyinshiAdd',
					component: jiankangyinshiAdd
				},
				{
					path: 'tiezifenlei',
					component: tiezifenleiList
				},
				{
					path: 'tiezifenleiDetail',
					component: tiezifenleiDetail
				},
				{
					path: 'tiezifenleiAdd',
					component: tiezifenleiAdd
				},
				{
					path: 'tiezixinxi',
					component: tiezixinxiList
				},
				{
					path: 'tiezixinxiDetail',
					component: tiezixinxiDetail
				},
				{
					path: 'tiezixinxiAdd',
					component: tiezixinxiAdd
				},
				{
					path: 'jiankangshuju',
					component: jiankangshujuList
				},
				{
					path: 'jiankangshujuDetail',
					component: jiankangshujuDetail
				},
				{
					path: 'jiankangshujuAdd',
					component: jiankangshujuAdd
				},
				{
					path: 'news',
					component: News
				},
				{
					path: 'newsDetail',
					component: NewsDetail
				},
				{
					path: 'newstype',
					component: newstypeList
				},
				{
					path: 'newstypeDetail',
					component: newstypeDetail
				},
				{
					path: 'newstypeAdd',
					component: newstypeAdd
				},
				{
					path: 'emailregistercode',
					component: emailregistercodeList
				},
				{
					path: 'emailregistercodeDetail',
					component: emailregistercodeDetail
				},
				{
					path: 'emailregistercodeAdd',
					component: emailregistercodeAdd
				},
				{
					path: 'sensitivewords',
					component: sensitivewordsList
				},
				{
					path: 'sensitivewordsDetail',
					component: sensitivewordsDetail
				},
				{
					path: 'sensitivewordsAdd',
					component: sensitivewordsAdd
				},
				{
					path: 'discusstiezixinxi',
					component: discusstiezixinxiList
				},
				{
					path: 'discusstiezixinxiDetail',
					component: discusstiezixinxiDetail
				},
				{
					path: 'discusstiezixinxiAdd',
					component: discusstiezixinxiAdd
				},
			]
		},
		{
			path: '/login',
			component: Login
		},
		{
			path: '/register',
			component: Register
		},
	]
})
