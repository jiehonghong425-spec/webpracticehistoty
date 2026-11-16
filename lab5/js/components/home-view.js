/* home-view.js · 首页组件（选项式 API）
 * 跳转类元素全部用 button + emit，无 hash、无 $root、无 click.prevent。 */
const HomeView = {
  emits: ['open-article'],
  data() {
    return {
      articles: articles,
      tags: tags,
      keyword: '',                 // 搜索关键词
      subName: '',                 // 订阅昵称
      subEmail: '',                // 订阅邮箱
      subMsg: '',                  // 订阅提示
      subMsgType: '',              // ok 或 err
      msgName: '',                 // 留言用户名
      msgContent: '',              // 留言内容
      messages: []                 // 留言列表
    };
  },
  computed: {
    // 根据关键词实时过滤文章
    filteredArticles() {
      let kw = this.keyword.trim();
      if (kw === '') return this.articles;
      return this.articles.filter(function (a) {
        return a.title.includes(kw) || a.excerpt.includes(kw);
      });
    }
  },
  mounted() {
     this.messages = JSON.parse(localStorage.getItem('messages') || '[]');
  },
  methods: {
    resetSearch() {
      this.keyword = '';
    },
    scrollToPosts() {
      let el = document.getElementById('posts');
      if (el) el.scrollIntoView({ behavior: 'smooth' });
    },
    // 文章标题点击：抛出事件并带上文章 id
    onArticleClick(id) {
      this.$emit('open-article', id);
    },
    /* ---------- 订阅提交 ---------- */
    submitSubscribe() {
      let name = this.subName.trim();
      let email = this.subEmail.trim();
      let reEmail = /^[\w.-]+@[\w.-]+\.\w{2,}$/;
      if (name === '' || email === '') {
        this.subMsgType = 'err';
        this.subMsg = '昵称和邮箱都不能为空。';
        return;
      }
      if (!reEmail.test(email)) {
        this.subMsgType = 'err';
        this.subMsg = '邮箱格式不正确，例如：name@example.com';
        return;
      }
      let subscribers = JSON.parse(localStorage.getItem('subscribers') || '[]');
      subscribers.push({ name: name, email: email });
      localStorage.setItem('subscribers', JSON.stringify(subscribers));
      this.subMsgType = 'ok';
      this.subMsg = '订阅成功！新文章将第一时间发送到 ' + email;
      this.subName = '';
      this.subEmail = '';
    },
    /* ---------- 留言 ---------- */
    submitMessage() {
      let name = this.msgName.trim();
      let content = this.msgContent.trim();
      if (name === '' || content === '') return;
      this.messages.push({
        id: Date.now(),
        name: name,
        content: content,
        time: this.formatTime(new Date())
      });
      localStorage.setItem('messages', JSON.stringify(this.messages));
      this.msgName = '';
      this.msgContent = '';
    },
    deleteMessage(id) {
      this.messages = this.messages.filter(function (m) { return m.id !== id; });
      localStorage.setItem('messages', JSON.stringify(this.messages));
    },
    formatTime(d) {
      let pad = function (n) { return n < 10 ? '0' + n : '' + n; };
      return d.getFullYear() + '-' + pad(d.getMonth() + 1) + '-' + pad(d.getDate()) +
        ' ' + pad(d.getHours()) + ':' + pad(d.getMinutes());
    }
  },
  template: `
  <main class="site-main">
    <section class="hero">
      <p class="eyebrow">HELLO, WORLD</p>
      <h1>记录代码、学习与生活的<br>一个普通计科学生的自留地</h1>
      <p class="muted-sub">在这里写写 HTML/CSS 的练习笔记，也写写踩过的坑。</p>
      <button type="button" class="btn" @click="scrollToPosts">开始阅读 ↓</button>
    </section>

    <div class="layout" id="posts">
      <div class="content">
        <section class="content1">
          <h2 class="section-title">最新文章 <span class="count-badge">{{ filteredArticles.length }}</span></h2>
          <div>
            <input type="text" v-model="keyword" id="searchInput" placeholder="搜索文章">
            <button id="resetButton" type="button" @click="resetSearch">重置</button>
          </div>

          <p v-if="filteredArticles.length === 0" class="empty-tip">暂无相关文章，换个关键词试试。</p>

          <article v-for="article in filteredArticles" :key="article.id" class="article1">
            <h3>
              <button type="button" class="link-btn" @click="onArticleClick(article.id)">{{ article.title }}</button>
            </h3>
            <p class="article-meta">{{ article.category }} · {{ article.date }}</p>
            <p class="excerpt">{{ article.excerpt }}</p>
          </article>
        </section>

        <section class="content2">
          <h3>标签云</h3>
          <ul class="tag-cloud">
            <li v-for="tag in tags" :key="tag">
              <button type="button" class="tag-btn">{{ tag }}</button>
            </li>
          </ul>
        </section>

        <section class="panel">
          <h3>订阅更新</h3>
          <p class="hint-text">留下邮箱，新文章第一时间通知你。</p>
          <form class="sub-form" @submit.prevent="submitSubscribe">
            <label>昵称</label>
            <input type="text" v-model="subName" placeholder="怎么称呼你">
            <label>邮箱</label>
            <input type="email" v-model="subEmail" placeholder="you@example.com">
            <button type="submit">订阅</button>
          </form>
          <p v-if="subMsg" :class="['form-msg', subMsgType]">{{ subMsg }}</p>

          <p class="hint-text">共 {{ messages.length }} 条留言</p>
          <form class="sub-form" @submit.prevent="submitMessage">
            <label>用户名</label>
            <input type="text" v-model="msgName" placeholder="你的名字">
            <label>留言内容</label>
            <textarea rows="3" v-model="msgContent" placeholder="写点留言吧"></textarea><br>
            <button type="submit">提交留言</button>
          </form>

          <ul class="message-list">
            <li v-for="m in messages" :key="m.id" class="message-item">
              <span class="msg-name">{{ m.name }}：</span>
              <span class="msg-content">{{ m.content }}</span>
              <span v-if="m.time" class="hint-text">（{{ m.time }}）</span>
              <button type="button" class="msg-del-btn" @click="deleteMessage(m.id)">删除</button>
            </li>
          </ul>
        </section>
      </div>

      <aside class="sidebar">
        <section class="panel">
          <div class="avatar"><img src="assets/avatar.png" alt="头像"></div>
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
