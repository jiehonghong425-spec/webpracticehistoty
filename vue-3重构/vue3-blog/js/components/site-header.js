/* site-header.js · 页头组件（选项式 API）
 * 导航链接改为 hash 路由；换肤按钮通过自定义事件通知根组件。 */
window.SiteHeader = {
  name: 'SiteHeader',
  props: {
    isNight: { type: Boolean, default: false }
  },
  emits: ['toggle-skin'],
  computed: {
    skinText: function () {
      return this.isNight ? '恢复日间' : '更换皮肤';
    }
  },
  methods: {
    onSkinClick: function () {
      this.$emit('toggle-skin');
    }
  },
  template: `
  <header class="site-header">
    <div class="header-inner">
      <a href="#/home" class="brand">洁鸿.blog</a>
      <nav class="site-nav">
        <ul class="main-menu">
          <li><a href="#/home" class="hello">首页</a></li>
          <li><a href="#/register" class="printer">注册</a></li>
        </ul>
      </nav>
      <button class="skin-btn" type="button" @click="onSkinClick">{{ skinText }}</button>
    </div>
  </header>`
};
