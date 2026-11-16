/* site-header.js · 页头组件（选项式 API）
 * 导航全部改为 button，点击通过 emit 通知父组件，无 prevent、无 $root。 */
const SiteHeader = {
  props: {
    isNight: { type: Boolean, default: false }
  },
  emits: ['toggle-skin', 'go-home', 'go-register'],
  computed: {
    skinText() {
      return this.isNight ? '恢复日间' : '更换皮肤';
    }
  },
  methods: {
    onSkinClick() {
      this.$emit('toggle-skin');
    },
    onHomeClick() {
      this.$emit('go-home');
    },
    onRegisterClick() {
      this.$emit('go-register');
    }
  },
  template: `
  <header class="site-header">
    <div class="header-inner">
      <button type="button" class="brand" @click="onHomeClick">洁鸿.blog</button>
      <nav class="site-nav">
        <ul class="main-menu">
          <li><button type="button" class="hello" @click="onHomeClick">首页</button></li>
          <li><button type="button" class="printer" @click="onRegisterClick">注册</button></li>
        </ul>
      </nav>
      <button class="skin-btn" type="button" @click="onSkinClick">{{ skinText }}</button>
    </div>
  </header>`
};
