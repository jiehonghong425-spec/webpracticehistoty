/* register-view.js · 注册页组件（选项式 API）
 * 数据驱动复刻原实验：focus 显示格式提示、blur 判空+正则校验、
 * 确认密码一致性校验、submit 逐项校验并显示全局提示。 */
window.RegisterView = {
  name: 'RegisterView',
  data: function () {
    return {
      form: { username: '', email: '', phone: '', password: '', confirm: '' },
      // 每个字段的提示状态
      hintShown: { username: false, email: false, phone: false, password: false, confirm: false },
      errorShown: { username: false, email: false, phone: false, password: false, confirm: false },
      errorText: { username: '', email: '', phone: '', password: '', confirm: '' },
      formMsg: '',
      formMsgType: '',
      // 校验规则（与原 register.js 完全一致）
      rules: [
        { key: 'username', re: /^\w{4,12}$/, msg: '用户名不合法：需 4~12 位字母、数字或下划线' },
        { key: 'email', re: /^[\w.-]+@[\w.-]+\.\w{2,}$/, msg: '邮箱格式不正确，例如：name@example.com' },
        { key: 'phone', re: /^1\d{10}$/, msg: '手机号格式不正确：需 11 位数字，且以 1 开头' },
        { key: 'password', re: /^\w{6,18}$/, msg: '密码不合法：需 6~18 位字母、数字、下划线' }
      ]
    };
  },
  methods: {
    // 获得焦点：显示格式提示
    onFocus: function (key) {
      this.hintShown[key] = true;
    },
    // 失去焦点：校验；密码变化后顺带复查确认密码
    onBlur: function (key) {
      this.checkField(key);
      if (key === 'password') this.checkConfirm();
    },
    // 单字段校验：判空 + 正则
    checkField: function (key) {
      var rule = this.rules.find(function (r) { return r.key === key; });
      var value = this.form[key].trim();
      if (value === '') {
        this.setError(key, '该项不能为空！');
        return false;
      }
      if (!rule.re.test(value)) {
        this.setError(key, rule.msg);
        return false;
      }
      this.clearError(key);
      return true;
    },
    // 确认密码一致性校验
    checkConfirm: function () {
      var value = this.form.confirm.trim();
      if (value === '') {
        this.setError('confirm', '请再次输入密码！');
        return false;
      }
      if (value !== this.form.password) {
        this.setError('confirm', '两次输入的密码不一致！');
        return false;
      }
      this.clearError('confirm');
      return true;
    },
    setError: function (key, text) {
      this.errorText[key] = text;
      this.errorShown[key] = true;
      this.hintShown[key] = false;
    },
    clearError: function (key) {
      this.errorText[key] = '';
      this.errorShown[key] = false;
    },
    // 提交：逐项校验
    submitForm: function () {
      var self = this;
      var allPass = true;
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
      <p>表单 focus/blur/submit 事件 + 正则校验（Vue3 选项式 API 版）</p>
      <form novalidate @submit.prevent="submitForm">
        <div class="form-item" v-for="rule in rules" :key="rule.key">
          <label :for="rule.key">{{ {username:'用户名：',email:'邮箱',phone:'手机号',password:'密码'}[rule.key] }}</label>
          <input
            :type="rule.key === 'password' ? 'password' : (rule.key === 'phone' ? 'tel' : (rule.key === 'email' ? 'email' : 'text'))"
            :id="rule.key"
            v-model="form[rule.key]"
            @focus="onFocus(rule.key)"
            @blur="onBlur(rule.key)"
            :class="{ 'input-error': errorShown[rule.key] }"
            :placeholder="{username:'4-12位字母，数字或下划线',email:'you@example.com',phone:'11 位手机号码',password:'6-18位字母、数字或下划线'}[rule.key]">
          <span class="hint" :class="{ show: hintShown[rule.key] }">
            {{ {username:'格式要求：4~12位字母，数字或下划线',email:'格式要求：形如 name@example.com 的标准邮箱。',phone:'格式要求：11 位数字，以 1 开头。',password:'格式要求：6~18 位，只能包含字母、数字、下划线。'}[rule.key] }}
          </span>
          <span class="error" :class="{ show: errorShown[rule.key] }">{{ errorText[rule.key] }}</span>
        </div>

        <!-- 确认密码 -->
        <div class="form-item">
          <label for="confirm">确认密码</label>
          <input type="password" id="confirm" v-model="form.confirm"
                 @focus="onFocus('confirm')" @blur="checkConfirm"
                 :class="{ 'input-error': errorShown.confirm }"
                 placeholder="再次输入密码">
          <span class="hint" :class="{ show: hintShown.confirm }">格式要求：与上面输入的密码完全一致。</span>
          <span class="error" :class="{ show: errorShown.confirm }">{{ errorText.confirm }}</span>
        </div>

        <button type="submit" class="submit-btn">立即注册</button>
      </form>
      <div class="form-msg" :class="formMsgType" v-if="formMsg">{{ formMsg }}</div>
    </section>
  </main>`
};
