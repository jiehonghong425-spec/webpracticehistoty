const RegisterView = {

  data (){
    return {
      form: { username: '', email: '', phone: '', password: '', confirm: '' },
      hintShown: { username: false, email: false, phone: false, password: false, confirm: false },
      errorShown: { username: false, email: false, phone: false, password: false, confirm: false },
      errorText: { username: '', email: '', phone: '', password: '', confirm: '' },
      formMsg: '',
      formMsgType: '',
      rules: [
        { key: 'username', re: /^\w{4,12}$/, msg: '用户名不合法：需 4~12 位字母、数字或下划线' },
        { key: 'email', re: /^[\w.-]+@[\w.-]+\.\w{2,}$/, msg: '邮箱格式不正确，例如：name@example.com' },
        { key: 'phone', re: /^1\d{10}$/, msg: '手机号格式不正确：需 11 位数字，且以 1 开头' },
        { key: 'password', re: /^\w{6,18}$/, msg: '密码不合法：需 6~18 位字母、数字、下划线' }
      ]
    };
  },
  methods: {
    onFocus(key) {
      this.hintShown[key] = true;
    },
    onBlur(key) {
      this.checkField(key);
      if (key === 'password') this.checkConfirm();
    },
    checkField(key) {
      let rule = this.rules.find(function (r) { return r.key === key; });
      let value = this.form[key].trim();
      if (value === '') { this.setError(key, '该项不能为空！'); return false; }
      if (!rule.re.test(value)) { this.setError(key, rule.msg); return false; }
      this.clearError(key);
      return true;
    },
    checkConfirm() {
      let value = this.form.confirm.trim();
      if (value === '') { this.setError('confirm', '请再次输入密码！'); return false; }
      if (value !== this.form.password) { this.setError('confirm', '两次输入的密码不一致！'); return false; }
      this.clearError('confirm');
      return true;
    },
    setError (key, text) {
      this.errorText[key] = text;
      this.errorShown[key] = true;
      this.hintShown[key] = false;
    },
    clearError(key) {
      this.errorText[key] = '';
      this.errorShown[key] = false;
    },
    submitForm () {
      let self = this;
      let  allPass = true;
      this.rules.forEach(function (rule) {
        if (!self.checkField(rule.key)) allPass = false;
      });
      if (!this.checkConfirm()) allPass = false;
      if (allPass) {
        this.formMsgType = 'ok';
        this.formMsg = '注册成功！所有信息校验通过。';
      } else {
        this.formMsgType = 'err';
        this.formMsg = '注册失败！请根据各输入框下方的红字提示修正后再提交。';
      }
    }
  },
  template: `
  <main class="reg-main">
    <section class="reg-card">
      <h1>注册表单</h1>
      <p>表单 focus/blur/submit 事件 + 正则校验（Vue3 版）</p>
      <form novalidate @submit.prevent="submitForm">
        <div class="form-item" v-for="rule in rules" :key="rule.key">
          <label>{{ rule.key }}</label>
          <input
            :type="rule.key === 'password' ? 'password' : (rule.key === 'phone' ? 'tel' : 'text')"
            v-model="form[rule.key]"
            @focus="onFocus(rule.key)"
            @blur="onBlur(rule.key)"
            :class="{ 'input-error': errorShown[rule.key] }">
          <span class="hint" :class="{ show: hintShown[rule.key] }">格式要求提示</span>
          <span class="error" :class="{ show: errorShown[rule.key] }">{{ errorText[rule.key] }}</span>
        </div>

        <div class="form-item">
          <label>确认密码</label>
          <input type="password" v-model="form.confirm"
                 @focus="onFocus('confirm')" @blur="checkConfirm"
                 :class="{ 'input-error': errorShown.confirm }">
          <span class="hint" :class="{ show: hintShown.confirm }">格式要求：与密码完全一致。</span>
          <span class="error" :class="{ show: errorShown.confirm }">{{ errorText.confirm }}</span>
        </div>

        <button type="submit" class="submit-btn">立即注册</button>
      </form>
      <div class="form-msg" :class="formMsgType" v-if="formMsg">{{ formMsg }}</div>
    </section>
  </main>`
};