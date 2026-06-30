<template>
  <div>
    <div class="breadcrumb-preview">
      <el-breadcrumb :separator="'>>'">
        <el-breadcrumb-item class="item1" to="/"
          ><a>首页</a></el-breadcrumb-item
        >
        <el-breadcrumb-item
          class="item2"
          v-for="(item, index) in breadcrumbItem"
          :key="index"
          ><a>{{ item.name }}</a></el-breadcrumb-item
        >
      </el-breadcrumb>
    </div>
    <div v-if="centerType" class="back_box">
      <el-button class="backBtn" size="mini" @click="backClick">
        <span class="icon iconfont icon-fanhui14"></span>
        <span class="text">返回</span>
      </el-button>
    </div>
    <div class="list-preview">
      <div class="category-1">
        <div
          class="item"
          :class="swiperIndex == '-1' ? 'active' : ''"
          @click="getList(1, '全部')"
          :plain="isPlain"
        >
          全部
        </div>
        <div
          class="item"
          :class="swiperIndex == index ? 'active' : ''"
          v-for="(item, index) in fenlei"
          :key="index"
          @click="getList(1, item, 'btn' + index)"
          :ref="'btn' + index"
          plain
        >
          {{ item }}
        </div>
      </div>
      <el-form :inline="true" :model="formSearch" class="list-form-pv">
        <el-form-item class="list-item">
          <div class="lable">帖子名称：</div>
          <el-input
            v-model="formSearch.tiezimingcheng"
            placeholder="帖子名称"
            @keydown.enter.native="getList(1, curFenlei)"
            clearable
          ></el-input>
        </el-form-item>
        <div class="list-btn-box">
          <el-button
            class="list-search-btn"
            v-if="true"
            type="primary"
            @click="getList(1, curFenlei)"
          >
            <span class="icon iconfont icon-fangdajing07"></span>
            搜索
          </el-button>
          <el-button
            class="list-add-btn"
            v-if="btnAuth('tiezixinxi', '新增')"
            type="primary"
            @click="add('/index/tiezixinxiAdd')"
          >
            <span class="icon iconfont icon-tianjia7"></span>
            新增
          </el-button>
        </div>
      </el-form>
      <div class="sort_view">
        <el-button class="collect-sort-btn" @click="sortClick('storeupnum')">
          <span
            class="icon iconfont icon-shoucang10"
            v-if="sortType != 'storeupnum'"
          ></span>
          <span
            class="icon iconfont icon-jiantou35"
            v-else-if="sortType == 'storeupnum' && sortOrder == 'desc'"
          ></span>
          <span
            class="icon iconfont icon-jiantou36"
            v-else-if="sortType == 'storeupnum' && sortOrder == 'asc'"
          ></span>
          <span class="text">收藏数</span>
        </el-button>
        <el-button class="like-sort-btn" @click="sortClick('thumbsupnum')">
          <span
            class="icon iconfont icon-zan10"
            v-if="sortType != 'thumbsupnum'"
          ></span>
          <span
            class="icon iconfont icon-jiantou35"
            v-else-if="sortType == 'thumbsupnum' && sortOrder == 'desc'"
          ></span>
          <span
            class="icon iconfont icon-jiantou36"
            v-else-if="sortType == 'thumbsupnum' && sortOrder == 'asc'"
          ></span>
          <span class="text">点赞数</span>
        </el-button>
      </div>
      <div class="list">
        <!-- 样式三 -->
        <div class="list3 index-pv1">
          <div
            v-for="(item, index) in dataList"
            :key="index"
            @click.stop="toDetail(item)"
            class="list-item animation-box"
          >
            <div class="img">
              <img
                @click.stop="imgPreView(item.tupian)"
                v-if="
                  item.tupian &&
                  item.tupian.substr(0, 4) == 'http' &&
                  item.tupian.split(',w').length > 1
                "
                :src="item.tupian"
                class="image"
              />
              <img
                @click.stop="imgPreView(item.tupian.split(',')[0])"
                v-else-if="item.tupian && item.tupian.substr(0, 4) == 'http'"
                :src="item.tupian.split(',')[0]"
                class="image"
              />
              <img
                @click.stop="
                  imgPreView(
                    baseUrl + (item.tupian ? item.tupian.split(',')[0] : ''),
                  )
                "
                v-else
                :src="baseUrl + (item.tupian ? item.tupian.split(',')[0] : '')"
                class="image"
              />
            </div>
            <div class="item-info">
              <div>
                <div class="name">{{ item.tiezimingcheng }}</div>
                <div class="name">{{ item.tiezifenlei }}</div>
                <div class="time_item">
                  <span class="icon iconfont icon-shijian21"></span>
                  <span class="label">发布时间：</span>
                  <span class="text">{{ item.addtime.split(' ')[0] }}</span>
                </div>
                <div class="publisher_item">
                  <span class="icon iconfont icon-geren16"></span>
                  <span class="label">发布人：</span>
                  <span class="text">{{ item.zhanghao }}</span>
                </div>
                <div class="like_item">
                  <span class="icon iconfont icon-zan10"></span>
                  <span class="label">点赞数：</span>
                  <span class="text">{{ item.thumbsupnum }}</span>
                </div>
                <div class="collect_item">
                  <span class="icon iconfont icon-shoucang10"></span>
                  <span class="label">收藏量：</span>
                  <span class="text">{{ item.storeupnum }}</span>
                </div>
              </div>
              <div
                class="desc ql-snow ql-editor"
                v-html="item.tiezixiangqing"
              ></div>
            </div>
          </div>
        </div>
      </div>

      <el-pagination
        background
        id="pagination"
        class="pagination"
        :pager-count="7"
        :page-size="pageSize"
        prev-text="<"
        next-text=">"
        :hide-on-single-page="true"
        :layout="['total', 'prev', 'pager', 'next', 'sizes', 'jumper'].join()"
        :total="total"
        :page-sizes="pageSizes"
        @current-change="curChange"
        @size-change="sizeChange"
        @prev-click="prevClick"
        @next-click="nextClick"
      ></el-pagination>
    </div>
    <el-dialog title="预览图" :visible.sync="previewVisible" width="50%">
      <img :src="previewImg" alt="" style="width: 100%" />
    </el-dialog>
  </div>
</template>
<script>
import axios from 'axios'
export default {
  //数据集合
  data() {
    return {
      layouts: '',
      swiperIndex: -1,
      baseUrl: '',
      breadcrumbItem: [
        {
          name: '帖子信息',
        },
      ],
      formSearch: {
        tiezimingcheng: '',
      },
      fenlei: [],
      dataList: [],
      total: 1,
      pageSize: 12,
      pageSizes: [],
      totalPage: 1,
      curFenlei: '全部',
      isPlain: false,
      indexQueryCondition: '',
      timeRange: [],
      centerType: false,
      previewImg: '',
      previewVisible: false,
      sortType: 'id',
      sortOrder: 'desc',
    }
  },
  async created() {
    if (this.$route.query.centerType && this.$route.query.centerType != 0) {
      this.centerType = true
    }
    this.baseUrl = this.$config.baseUrl
    if (this.centerType) {
    }
    await this.getFenlei()
    let fenlei = '全部'
    if (this.$route.query.homeFenlei) {
      fenlei = this.$route.query.homeFenlei
    }
    this.getList(1, fenlei)
  },
  watch: {
    $route(newValue) {
      this.getList(1, newValue.query.homeFenlei)
    },
  },
  computed: {
    role() {
      return localStorage.getItem('frontRole')
    },
    username() {
      return localStorage.getItem('username')
    },
  },
  //方法集合
  methods: {
    queryChange(arr) {
      for (let x in arr) {
        if (arr[x] == this.role) {
          return true
        }
      }
      return false
    },
    add(path) {
      let query = {}
      if (this.centerType) {
        query.centerType = 1
      }
      this.$router.push({ path: path, query: query })
    },
    async getFenlei() {
      await this.$http.get('option/tiezifenlei/tiezifenlei').then((res) => {
        if (res.data.code == 0) {
          this.fenlei = res.data.data
          if (this.$route.query.homeFenlei) {
            for (let i = 0; i < this.fenlei.length; i++) {
              if (this.$route.query.homeFenlei == this.fenlei[i]) {
                this.swiperIndex = i
                const currentRoute = this.$route
                const routeWithoutQuery = { ...currentRoute }
                delete routeWithoutQuery.query
                this.$router.replace(routeWithoutQuery)
                break
              }
            }
          }
        }
      })
    },
    getList(page, fenlei, ref = '') {
      if (fenlei == '全部') this.swiperIndex = -1
      for (let i = 0; i < this.fenlei.length; i++) {
        if (fenlei == this.fenlei[i]) {
          this.swiperIndex = i
          break
        }
      }
      if (fenlei) {
        this.curFenlei = fenlei
      }
      let params = {
        page,
        limit: this.pageSize,
      }
      let searchWhere = {}
      if (this.formSearch.tiezimingcheng != '')
        searchWhere.tiezimingcheng = '%' + this.formSearch.tiezimingcheng + '%'
      if (!this.centerType) {
        params['sfsh'] = '是'
      }
      if (this.curFenlei != '全部') searchWhere.tiezifenlei = this.curFenlei
      let user = JSON.parse(localStorage.getItem('sessionForm'))
      if (this.sortType) searchWhere.sort = this.sortType
      if (this.sortOrder) searchWhere.order = this.sortOrder
      this.$http
        .get(`tiezixinxi/${this.centerType ? 'page' : 'list'}`, {
          params: Object.assign(params, searchWhere),
        })
        .then((res) => {
          if (res.data.code == 0) {
            this.dataList = res.data.data.list
            this.total = Number(res.data.data.total)
            this.pageSize = Number(res.data.data.pageSize)
            this.totalPage = res.data.data.totalPage
            if (this.pageSizes.length == 0) {
              this.pageSizes = [
                this.pageSize,
                this.pageSize * 2,
                this.pageSize * 3,
                this.pageSize * 5,
              ]
            }
          }
        })
    },
    sortClick(type) {
      if (this.sortType == type) {
        if (this.sortOrder == 'desc') {
          this.sortOrder = 'asc'
        } else {
          this.sortOrder = 'desc'
        }
      } else {
        this.sortType = type
        this.sortOrder = 'desc'
      }
      this.getList(1, '全部')
    },
    curChange(page) {
      this.getList(page, this.curFenlei)
    },
    prevClick(page) {
      this.getList(page, this.curFenlei)
    },
    sizeChange(size) {
      this.pageSize = size
      this.getList(1, this.curFenlei)
    },
    nextClick(page) {
      this.getList(page, this.curFenlei)
    },
    imgPreView(url) {
      this.previewImg = url
      this.previewVisible = true
    },
    toDetail(item) {
      let params = {
        id: item.id,
      }
      if (this.centerType) {
        params.centerType = 1
      }
      this.$router.push({ path: '/index/tiezixinxiDetail', query: params })
    },
    btnAuth(tableName, key) {
      if (this.centerType) {
        return this.isBackAuth(tableName, key)
      } else {
        return this.isAuth(tableName, key)
      }
    },
    backClick() {
      this.$router.push({ path: '/index/center' })
    },

    discussClick(row) {
      let params = {
        refid: row.id,
      }
      if (this.centerType) {
        params.centerType = 1
      }
      this.$router.push({ path: '/index/discusstiezixinxi', query: params })
    },
    chapterClick(row) {
      let params = {
        refid: row.id,
      }
      if (this.centerType) {
        params.centerType = 1
      }
      this.$router.push({ path: '/index/chaptertiezixinxi', query: params })
    },
  },
}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
.list-preview {
  padding: 0 10%;
  margin: 0px auto;
  align-content: flex-start;
  background: none;
  display: flex;
  width: 100%;
  align-items: flex-start;
  position: relative;
  flex-wrap: wrap;
  .category-1 {
    border: 0px solid #eee;
    border-radius: 4px;
    padding: 20px;
    margin: 20px 0 0 30px;
    background: #fff;
    display: flex;
    width: 260px;
    justify-content: center;
    flex-wrap: wrap;
    height: auto;
    order: 4;
    .item {
      cursor: pointer;
      padding: 0 20px;
      margin: 0 0 10px 0;
      color: #333;
      font-weight: 500;
      display: flex;
      font-size: 14px;
      border-color: #ddd;
      line-height: 48px;
      border-radius: 4px;
      background: none;
      width: 100%;
      border-width: 0px;
      align-items: center;
      border-style: dashed;
    }
    .item:hover {
      padding: 0 20px;
      color: #fff;
      background: linear-gradient(90deg, #c2005f 0%, #f0600c 100%);
      font-weight: 600;
      width: 100%;
      font-size: 14px;
      line-height: 48px;
    }
    .item.active {
      border-radius: 4px;
      padding: 0 20px;
      margin: 0 0 10px 0;
      color: #fff;
      background: linear-gradient(90deg, #c2005f 0%, #f0600c 100%);
      font-weight: 600;
      width: 100%;
      font-size: 14px;
      border-color: #1f4542;
      border-width: 0px;
      line-height: 48px;
      border-style: solid;
    }
  }
  .list-form-pv {
    padding: 20px 0;
    margin: 0 auto;
    display: flex;
    border-color: #ddd;
    flex-wrap: wrap;
    border-radius: 4px;
    background: #fff;
    width: 100%;
    justify-content: center;
    border-width: 0 0 0px;
    align-items: center;
    border-style: solid;
    height: auto;
    .list-item {
      margin: 0 5px 0 0;
      /deep/.el-form-item__content {
        display: flex;
      }
      .lable {
        padding: 0;
        color: #333;
        white-space: nowrap;
        display: inline-block;
        width: auto;
        line-height: 42px;
      }
      .el-input {
        width: 100%;
      }
      .datetimerange {
        border: 1px solid #ddd;
        border-radius: 2px;
        padding: 3px 0px;
        outline: none;
        background: #fff;
        width: auto;
        justify-content: center;
      }
      .el-input /deep/ .el-input__inner {
        border: 1px solid #ddd;
        border-radius: 2px;
        padding: 0 10px;
        margin: 0;
        outline: none;
        color: #333;
        width: 140px;
        font-size: 14px;
        line-height: 42px;
        height: 42px;
      }
      .el-select {
        width: 100%;
      }
      .el-select /deep/ .el-input__inner {
        border: 1px solid #ddd;
        border-radius: 2px;
        padding: 0 10px;
        margin: 0;
        outline: none;
        color: #333;
        width: 140px;
        font-size: 14px;
        line-height: 42px;
        height: 42px;
      }
      .el-date-editor {
        width: 100%;
      }
      .el-date-editor /deep/ .el-input__inner {
        border: 1px solid #ddd;
        border-radius: 2px;
        padding: 0 30px;
        margin: 0;
        outline: none;
        color: #333;
        width: 140px;
        font-size: 14px;
        line-height: 42px;
        height: 42px;
      }
    }
    .list-btn-box {
      display: flex;
    }
    .list-search-btn {
      cursor: pointer;
      border: 0;
      border-radius: 4px;
      padding: 0px 10px;
      margin: 0 10px 0 0;
      outline: none;
      color: #fff;
      background: linear-gradient(90deg, #c2005f 0%, #f0600c 100%);
      width: auto;
      font-size: 14px;
      line-height: 42px;
      height: 42px;
      .icon {
        margin: 0 3px 0 0;
        color: #fff;
        font-size: 14px;
      }
    }
    .list-add-btn {
      cursor: pointer;
      border: 0;
      border-radius: 4px;
      padding: 0px 10px;
      margin: 0 10px 0 0;
      outline: none;
      color: #fff;
      background: #53cab2;
      width: auto;
      font-size: 14px;
      line-height: 42px;
      height: 42px;
      .icon {
        margin: 0 3px 0 0;
        color: #fff;
        font-size: 14px;
      }
    }
  }
  .sort_view {
    border: 0px solid #ddd;
    border-radius: 4px;
    padding: 0;
    margin: 0 auto;
    color: #333;
    background: #fff;
    width: 100%;
    font-size: 14px;
    text-align: center;
    order: 2;
    .collect-sort-btn {
      border: 0;
      border-radius: 8px;
      padding: 0 10px;
      margin: 0 5px;
      color: inherit;
      background: none;
      font-size: inherit;
      .icon {
        margin: 0 2px 0 0;
        line-height: 40px;
      }
      .text {
        line-height: 40px;
      }
    }
    .like-sort-btn {
      border: 0;
      border-radius: 8px;
      padding: 0 10px;
      margin: 0 5px;
      color: inherit;
      background: none;
      font-size: inherit;
      .icon {
        margin: 0 2px 0 0;
        line-height: 40px;
      }
      .text {
        line-height: 40px;
      }
    }
  }
  .list {
    margin: 20px 0 0;
    background: none;
    flex: 1;
    width: calc(100% - 350px);
    order: 3;
    .index-pv1 .animation-box {
      transform: rotate(0deg) scale(1) skew(0deg, 0deg)
        translate3d(0px, 0px, 0px);
      z-index: initial;
    }

    .index-pv1 .animation-box:hover {
      transform: rotate(0) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
      -webkit-perspective: 1000px;
      perspective: 1000px;
      transition: 0.3s;
      z-index: 1;
    }

    .index-pv1 .animation-box img {
      transform: rotate(0deg) scale(1) skew(0deg, 0deg)
        translate3d(0px, 0px, 0px);
    }

    .index-pv1 .animation-box img:hover {
      transform: rotate(0) scale(1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
      -webkit-perspective: 1000px;
      perspective: 1000px;
      transition: 0.3s;
    }
    .list3 {
      padding: 0;
      color: #999;
      background: none;
      display: flex;
      width: 100%;
      font-size: 14px;
      flex-wrap: wrap;
      height: auto;
      .list-item {
        border-radius: 4px;
        padding: 15px;
        margin: 0 0px 20px;
        background: #fff;
        display: flex;
        width: calc(100% - 0px);
        position: relative;
        height: auto;
        .img {
          overflow: hidden;
          width: auto;
          height: auto;
          .image {
            border-radius: 4px;
            object-fit: cover;
            display: block;
            width: 210px;
            height: 160px;
          }
        }
        .item-info {
          padding: 0 10px;
          overflow: hidden;
          align-content: center;
          flex: 1;
          background: url(http://localhost:8080/sportsHealth/upload/6137d4eff45440e18af7706115b49430.png)
            no-repeat right bottom / 110px;
          display: flex;
          align-items: center;
          height: auto;
          .name {
            padding: 0 10px;
            overflow: hidden;
            color: #333;
            white-space: nowrap;
            font-weight: 600;
            width: 100%;
            font-size: 14px;
            line-height: 24px;
            text-overflow: ellipsis;
          }
          .price {
            padding: 0 10px;
            color: #f00;
            width: 100%;
            font-size: 16px;
            line-height: 36px;
          }
          .time_item {
            padding: 0 10px;
            display: inline-block;
            .icon {
              margin: 0 2px 0 0;
              line-height: 28px;
            }
            .label {
              line-height: 1.5;
            }
            .text {
              line-height: 1.5;
            }
          }
          .publisher_item {
            padding: 0 10px;
            display: inline-block;
            .icon {
              margin: 0 2px 0 0;
              line-height: 28px;
            }
            .label {
              line-height: 1.5;
            }
            .text {
              line-height: 28px;
            }
          }
          .like_item {
            padding: 0 10px;
            display: inline-block;
            .icon {
              margin: 0 2px 0 0;
              line-height: 28px;
            }
            .label {
              line-height: 1.5;
            }
            .text {
              line-height: 28px;
            }
          }
          .collect_item {
            padding: 0 10px;
            display: inline-block;
            .icon {
              margin: 0 2px 0 0;
              line-height: 28px;
            }
            .label {
              line-height: 1.5;
            }
            .text {
              line-height: 28px;
            }
          }
          .view_item {
            padding: 0 10px;
            display: inline-block;
            .icon {
              margin: 0 2px 0 0;
              line-height: 28px;
            }
            .label {
              line-height: 1.5;
            }
            .text {
              line-height: 28px;
            }
          }
        }
        .desc {
          color: #666;
          flex: 1;
          display: none;
          font-size: 12px;
          line-height: 1.5;
        }
      }
      .list-item:hover {
        cursor: pointer;
        box-shadow: 0px 12px 8px -12px #c0bebe;
        background: #fff;
        .item-info {
          .name {
            color: #333;
          }
          .price {
            color: #f00;
          }
          .time_item {
            .icon {
              color: #999;
            }
            .label {
              color: #999;
            }
            .text {
              color: #999;
            }
          }
          .publisher_item {
            .icon {
              color: #999;
            }
            .label {
              color: #999;
            }
            .text {
              color: #999;
            }
          }
          .like_item {
            .icon {
              color: #999;
            }
            .label {
              color: #999;
            }
            .text {
              color: #999;
            }
          }
          .collect_item {
            .icon {
              color: #999;
            }
            .label {
              color: #999;
            }
            .text {
              color: #999;
            }
          }
          .view_item {
            .icon {
              color: #999;
            }
            .label {
              color: #999;
            }
            .text {
              color: #999;
            }
          }
        }
        .desc {
          color: #fff;
        }
      }
    }
  }
}
</style>
