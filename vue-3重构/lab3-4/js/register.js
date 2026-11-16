const RE_USERNAME = /^\w{4,12}$/;     // 4-12 位，字母/数字/下划线
const RE_EMAIL    = /^[\w.-]+@[\w.-]+\.\w{2,}$/;  // 标准邮箱
const RE_PHONE    = /^1\d{10}$/;      // 11 位手机号，以 1 开头
const RE_PASSWORD = /^\w{6,18}$/;     // 6-18 位，字母/数字/下划线

const form = document.getElementById('regForm');
const fields = [
    { id: 'username', re: RE_USERNAME, msg: '用户名不合法：需 4~12 位字母、数字或下划线' },
    { id: 'email',    re: RE_EMAIL,    msg: '邮箱格式不正确，例如：name@example.com' },
    { id: 'phone',    re: RE_PHONE,    msg: '手机号格式不正确：需 11 位数字，且以 1 开头' },
    { id: 'password', re: RE_PASSWORD, msg: '密码不合法：需 6~18 位字母、数字或下划线' },
];

/* ---------- 3. 通用：单个表单项的校验 ----------
   返回 true 表示通过，false 表示不通过（并显示错误提示） */
function checkField(field) {
    const input  = document.getElementById(field.id);
    const error  = input.parentElement.querySelector('.error'); // 该项的报错 span
    const hint   = input.parentElement.querySelector('.hint');  // 该项的格式提示 span
    const value = input.value.trim();

    // 3.1 判空
    if (value === '') {
        error.textContent = '该项不能为空！';
        error.classList.add('show');
        input.classList.add('input-error');
        hint.classList.remove('show');
        return false;
    }

    // 3.2 正则校验
    if (!field.re.test(value)) {
        error.textContent = field.msg;
        error.classList.add('show');
        input.classList.add('input-error');
        hint.classList.remove('show');
        return false;
    }

    // 3.3 通过：清除错误提示和红框
    error.textContent = '';
    error.classList.remove('show');
    input.classList.remove('input-error');
    return true;
}

/* ---------- 4. 确认密码的一致性校验 ---------- */
function checkConfirm() {
    const pwd      = document.getElementById('password');
    const confirm  = document.getElementById('confirm');
    const error    = confirm.parentElement.querySelector('.error');
    const hint     = confirm.parentElement.querySelector('.hint');

    if (confirm.value.trim() === '') {
        error.textContent = '请再次输入密码！';
        error.classList.add('show');
        confirm.classList.add('input-error');
        hint.classList.remove('show');
        return false;
    }
    if (confirm.value !== pwd.value) {
        error.textContent = '两次输入的密码不一致！';
        error.classList.add('show');
        confirm.classList.add('input-error');
        hint.classList.remove('show');
        return false;
    }

    error.textContent = '';
    error.classList.remove('show');
    confirm.classList.remove('input-error');
    return true;
}

/* ---------- 5. focus 事件：获得焦点时提示格式要求 ---------- */
fields.forEach(function (field) {
    const input = document.getElementById(field.id);
    input.addEventListener('focus', function () {
        input.parentElement.querySelector('.hint').classList.add('show');
    });
});

// 确认密码框也要提示
document.getElementById('confirm').addEventListener('focus', function () {
    this.parentElement.querySelector('.hint').classList.add('show');
});

/* ---------- 6. blur 事件：失去焦点时进行校验 ---------- */
fields.forEach(function (field) {
    const input = document.getElementById(field.id);
    input.addEventListener('blur', function () {
        checkField(field);            // 判空 + 正则
        if (field.id === 'password') {
            checkConfirm();           // 密码改变后，顺带复查确认密码
        }
    });
});
// 确认密码失去焦点时校验一致性
document.getElementById('confirm').addEventListener('blur', function () {
    checkConfirm();
});

/* ---------- 7. submit 事件：提交校验，阻止默认刷新 ---------- */
form.addEventListener('submit', function (event) {
    event.preventDefault();          // 阻止页面默认刷新/跳转
    const formMsg = document.getElementById('formMsg');
    // 逐项校验
    let allPass = true;
    fields.forEach(function (field) {
        if (!checkField(field)) allPass = false;
    });
    if (!checkConfirm()) allPass = false;
    
    // 根据结果显示全局提示
    formMsg.className = 'form-msg';   // 清掉上一次的样式残留 ok/err
    if (allPass) {
        formMsg.classList.add('ok');
        formMsg.textContent = '注册成功！所有信息校验通过。';

    } else {
        formMsg.classList.add('err');
        formMsg.textContent = '注册失败！请根据各输入框下方的红字提示修正后再提交。';
        console.log('【提交】表单校验未通过，请修正后重试');
    }
});


