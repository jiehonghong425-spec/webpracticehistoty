/* app.js · 根应用（选项式 API）
 * 职责：hash 路由解析、视图切换、夜间模式全局状态与 localStorage 持久化。 */
(function () {
  var app = Vue.createApp({
    data: function () {
      return {
        routeName: 'home',       // home | register | article
        routeArticleId: null,
        isNight: false
      };
    },
    computed: {
      // 根据路由名返回视图组件对象
      currentView: function () {
        if (this.routeName === 'register') return window.RegisterView;
        if (this.routeName === 'article') return window.ArticleView;
        return window.HomeView;
      }
    },
    mounted: function () {
      // 恢复夜间模式
      this.isNight = localStorage.getItem('nightMode') === '1';
      this.applyNightClass();
      // 首次进入无 hash 时补默认路由
      if (window.location.hash === '') {
        window.location.replace('#/home');
      }
      this.parseHash();
      window.addEventListener('hashchange', this.parseHash);
    },
    methods: {
      // 解析 hash：#/home、#/register、#/article/3
      parseHash: function () {
        var hash = window.location.hash.replace(/^#/, '');
        var path = hash.split('#')[0];              // 去掉页内锚点
        if (path === '' || path === '/home') {
          this.routeName = 'home';
        } else if (path === '/register') {
          this.routeName = 'register';
        } else if (path.indexOf('/article/') === 0) {
          var id = parseInt(path.slice('/article/'.length), 10);
          this.routeName = 'article';
          this.routeArticleId = isNaN(id) ? null : id;
        } else {
          this.routeName = 'home';                  // 未知路径兜底
        }
        window.scrollTo(0, 0);
      },
      // 切换夜间模式
      toggleNight: function () {
        this.isNight = !this.isNight;
        localStorage.setItem('nightMode', this.isNight ? '1' : '0');
        this.applyNightClass();
      },
      applyNightClass: function () {
        document.body.classList.toggle('night', this.isNight);
      }
    }
  });

  // 注册全部组件
  app.component('site-header', window.SiteHeader);
  app.component('site-footer', window.SiteFooter);
  app.mount('#app');
})();
