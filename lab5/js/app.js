/* app.js · 根应用（变量控制页面切换，无 hash 路由） */
Vue.createApp({
  data() {
    return {
      currentPage: 'home',     // 当前页面：home / register / article
      articleId: null,         // 打开文章时记录文章编号
      isNight: false           // 夜间模式状态
    };
  },
  computed: {
    // 根据当前页面变量返回对应视图组件依赖变化才重算，缓存
    currentView() {
      if (this.currentPage === 'register') return RegisterView;
      if (this.currentPage === 'article') return ArticleView;
      return HomeView;
    }
  },
  mounted() {
    // 恢复夜间模式（localStorage 持久化）组件挂载后自动执行一次
    this.isNight = localStorage.getItem('nightMode') === '1';
    this.applyNightClass();
  },
  methods: {
    /* ---------- 页面切换（由子组件 emit 事件触发） ----------调用才执行，不缓存
     */
    goHome() {
      this.currentPage = 'home';
      this.articleId = null;
      window.scrollTo(0, 0);
    },
    goRegister() {
      this.currentPage = 'register';
      window.scrollTo(0, 0);
    },
    openArticle(id) {
      this.currentPage = 'article';
      this.articleId = id;
      window.scrollTo(0, 0);
    },
    /* ---------- 夜间模式 ---------- */
    toggleNight() {
      this.isNight = !this.isNight;
      localStorage.setItem('nightMode', this.isNight ? '1' : '0');
      this.applyNightClass();
    },
    applyNightClass() {
      document.body.classList.toggle('night', this.isNight);
    }
  },
  components: {
    SiteHeader,
    SiteFooter
  }
}).mount('#app');
