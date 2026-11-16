/* article-view.js · 文章详情页组件（选项式 API）
 * 文章 id 由根组件通过 prop 传入；返回按钮 emit 通知父组件。 */
const ArticleView = {
  props: ['articleId'],
  emits: ['go-home'],
  computed: {
    article() {
      let id = this.articleId;
      return articles.find(function (a) {
        return a.id === id;
      });
    }
  },
  methods: {
    onBackClick() {
      this.$emit('go-home');
    },
    lineType(line) {
      if (line.indexOf('## ') === 0) return 'h2';
      if (line.indexOf('> ') === 0) return 'quote';
      return 'p';
    },
    lineText(line) {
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
          <button type="button" class="back-link" @click="onBackClick">← 返回首页</button>
          <h1>{{ article.title }}</h1>
          <div class="article-meta">
            {{ article.date }} · 分类：{{ article.category }} · 标签：{{ article.tags.join(' / ') }}
          </div>
          <div class="article-body">
            <div v-for="(line, index) in article.body" :key="index">
              <h2 v-if="lineType(line) === 'h2'">{{ lineText(line) }}</h2>
              <blockquote v-else-if="lineType(line) === 'quote'">{{ lineText(line) }}</blockquote>
              <p v-else>{{ lineText(line) }}</p>
            </div>
          </div>
          <div class="article-tags">标签：{{ article.tags.join(' · ') }}</div>
        </article>
      </div>

      <aside class="sidebar">
        <section class="panel">
          <div class="avatar"><img src="assets/avatar.png" alt="头像"></div>
          <h3>关于我</h3>
          <p>黄洁鸿，重庆，计算机科学与技术大二在读。</p>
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
