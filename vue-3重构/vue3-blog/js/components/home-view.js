/* home-view.js · 首页组件（选项式 API）
 * 功能：Hero 区、文章列表渲染、数量徽标、关键词搜索/重置、
 * 空结果提示、标签云、订阅表单、留言（localStorage 持久化）、关于我侧栏。 */
window.HomeView = {
  name: 'HomeView',
  data: function () {
    return {
      articles: window.BLOG_DATA.articles,
      tags: window.BLOG_DATA.tags,
      keyword: '',                    // 搜索关键词
      // 订阅表单
      subName: '',
      subEmail: '',
      subMsg: '',
      subMsgType: '',
      // 留言表单
      msgName: '',
      msgContent: '',
      messages: []
    };
  },
  computed: {
    // 搜索过滤：标题或摘要包含关键词即命中
    filteredArticles: function () {
      var kw = this.keyword.trim();
      if (kw === '') return this.articles;
      return this.articles.filter(function (a) {
        return a.title.indexOf(kw) !== -1 || a.excerpt.indexOf(kw) !== -1;
      });
    }
  },
  mounted: function () {
    this.loadMessages();
  },
  methods: {
    /* ---------- 搜索重置 ---------- */
    resetSearch: function () {
      this.keyword = '';
    },
    // 平滑滚动到文章区
    scrollToPosts: function () {
      var el = document.getElementById('posts');
      if (el) el.scrollIntoView({ behavior: 'smooth' });
    },
    /* ---------- 订阅表单（原项目只有表单，重构补全提交逻辑） ---------- */
    submitSubscribe: function () {
      var name = this.subName.trim();
      var email = this.subEmail.trim();
      var reEmail = /^[\w.-]+@[\w.-]+\.\w{2,}$/;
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
      var subscribers = JSON.parse(localStorage.getItem('subscribers') || '[]');
      subscribers.push({ name: name, email: email });
      localStorage.setItem('subscribers', JSON.stringify(subscribers));
      this.subMsgType = 'ok';
      this.subMsg = '订阅成功！新文章将第一时间发送到 ' + email;
      this.subName = '';
      this.subEmail = '';
    },
    /* ---------- 留言：本地存储 ---------- */
    loadMessages: function () {
      this.messages = JSON.parse(localStorage.getItem('messages') || '[]');
    },
    submitMessage: function () {
      var name = this.msgName.trim();
      var content = this.msgContent.trim();
      if (name === '' || content === '') return;   // 空内容不提交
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
    deleteMessage: function (id) {
      this.messages = this.messages.filter(function (m) { return m.id !== id; });
      localStorage.setItem('messages', JSON.stringify(this.messages));
    },
    formatTime: function (d) {
      var pad = function (n) { return n < 10 ? '0' + n : '' + n; };
      return d.getFullYear() + '-' + pad(d.getMonth() + 1) + '-' + pad(d.getDate()) +
        ' ' + pad(d.getHours()) + ':' + pad(d.getMinutes());
    }
  },
  template: `
  <main class="site-main">
    <!-- Hero 标语区 -->
    <section class="hero">
      <p class="eyebrow">HELLO, WORLD</p>
      <h1>记录代码、学习与生活的<br>一个普通计科学生的自留地</h1>
      <p class="muted-sub">在这里写写 HTML/CSS 的练习笔记，也写写踩过的坑。</p>
      <a class="btn" href="#/home" @click.prevent="scrollToPosts">开始阅读 ↓</a>
    </section>

    <div class="layout" id="posts">
      <div class="content">
        <section class="content1">
          <h2 class="section-title">最新文章 <span class="count-badge">{{ filteredArticles.length }}</span></h2>
          <div>
            <input type="text" v-model="keyword" id="searchInput" placeholder="搜索文章">
            <button id="resetButton" @click="resetSearch">重置</button>
          </div>

          <!-- 空结果提示 -->
          <p v-if="filteredArticles.length === 0" class="empty-tip">暂无相关文章，换个关键词试试。</p>

          <!-- 文章列表 -->
          <article v-for="article in filteredArticles" :key="article.id" class="article1">
            <h3><a :href="'#/article/' + article.id">{{ article.title }}</a></h3>
            <p class="article-meta">{{ article.category }} · {{ article.date }}</p>
            <p class="excerpt">{{ article.excerpt }}</p>
          </article>
        </section>

        <section class="content2">
          <h3>标签云</h3>
          <ul class="tag-cloud">
            <li v-for="tag in tags" :key="tag"><a href="#/home#posts">{{ tag }}</a></li>
          </ul>
        </section>

        <!-- 订阅 + 留言 -->
        <section class="panel">
          <h3>订阅更新</h3>
          <p class="hint-text">留下邮箱，新文章第一时间通知你。</p>
          <form class="sub-form" @submit.prevent="submitSubscribe">
            <label for="subNameInput">昵称</label>
            <input type="text" id="subNameInput" v-model="subName" placeholder="怎么称呼你">
            <label for="subEmailInput">邮箱</label>
            <input type="email" id="subEmailInput" v-model="subEmail" placeholder="you@example.com">
            <button type="submit">订阅</button>
          </form>
          <p v-if="subMsg" :class="['form-msg', subMsgType]">{{ subMsg }}</p>

          <p class="hint-text">共 {{ messages.length }} 条留言</p>
          <form class="sub-form" @submit.prevent="submitMessage">
            <label for="msgNameInput">用户名</label>
            <input type="text" id="msgNameInput" v-model="msgName" placeholder="你的名字">
            <label for="msgContentInput">留言内容</label>
            <textarea id="msgContentInput" rows="3" v-model="msgContent" placeholder="写点留言吧"></textarea>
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

      <!-- 侧边栏 -->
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
