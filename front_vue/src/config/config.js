export default {
  baseUrl: 'http://localhost:8080/sportsHealth/',
  name: '/sportsHealth',
  indexNav: [
    // yundongshipin
    {
      name: '运动视频',
      url: '/index/yundongshipin',
    },
    // jiankangyinshi
    {
      name: '健康饮食',
      url: '/index/jiankangyinshi',
    },
    // tiezixinxi
    {
      name: '帖子信息',
      url: '/index/tiezixinxi',
    },
    // news
    {
      name: '公告资讯',
      url: '/index/news',
    },
    // {
    // 	name: '公告资讯',
    // 	url: '/index/news'
    // },
  ],
  cateList: [
    {
      name: '运动视频',
      refTable: 'shipinleixing',
      refColumn: 'shipinleixing',
    },
    {
      name: '健康饮食',
      refTable: 'yinshifenlei',
      refColumn: 'yinshifenlei',
    },
    {
      name: '帖子信息',
      refTable: 'tiezifenlei',
      refColumn: 'tiezifenlei',
    },
    {
      name: '公告资讯',
      refTable: 'newstype',
      refColumn: 'typename',
    },
  ],
  payList: [],
}
