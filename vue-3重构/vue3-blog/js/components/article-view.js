/* article-view.js · 文章详情页组件（选项式 API）
 * 接收根组件传入的文章 id，渲染对应文章；
 * body 数组按行类型渲染：## 标题、> 引用、普通段落。 */
window.ArticleView = {
  name: 'ArticleView',
  props: {
    articleId: { type: Number, required: true }
  },
  computed: {
    article: function () {
      var id = this.articleId;
      return window.BLOG_DATA.articles.find(function (a) { return a.id === id; });
    }
  },
  methods: {
    // 判断正文行类型
    lineType: function (line) {
      if (line.indexOf('## ') === 0) return 'h2';
      if (line.indexOf('> ') === 0) return 'quote';
      return 'p';
    },
    lineText: function (line) {
      if (line.indexOf('## ') === 0) return line.slice(3);
      if (line.indexOf('> ') === 0) return line.slice(2);
      return line;
    }
  },
  template: `
  <main class="site-main">
    <div class="layout">
      <div class="content">
        <article class="article-detail" v-if="article">
          <a class="back-link" href="#/home">← 返回首页</a>
          <h1>{{ article.title }}</h1>
          <div class="article-meta">
            {{ article.date }} · 分类：{{ article.category }} · 标签：{{ article.tags.join(' / ') }}
          </div>
          <div class="article-body">
            <template v-for="(line, index) in article.body" :key="index">
              <h2 v-if="lineType(line) === 'h2'">{{ lineText(line) }}</h2>
              <blockquote v-else-if="lineType(line) === 'quote'">{{ lineText(line) }}</blockquote>
              <p v-else>{{ lineText(line) }}</p>
            </template>
          </div>
          <div class="article-tags">标签：{{ article.tags.join(' · ') }}</div>
        </article>
        <!-- id 不存在时的兜底 -->
        <article class="article-detail" v-else>
          <a class="back-link" href="#/home">← 返回首页</a>
          <h1>文章不存在</h1>
          <p>你访问的文章编号无效，可能已被删除。</p>
        </article>
      </div>

      <aside class="sidebar">
        <section class="panel">
          <div class="avatar"><img src="assets/avatar.png" alt="黄洁鸿的头像"></div>
          <h3>关于我</h3>
          <p>黄洁鸿，重庆，计算机科学与技术大二在读。喜欢折腾前端，也在慢慢学 AI。</p>
          <ul class="social">
            <li><a href="#">GitHub</a></li>
            <li><a href="#">知乎</a></li>
            <li><a href="#">邮箱</a></li>
          </ul>
        </section>
      </aside>
    </div>
  </main>`
};
