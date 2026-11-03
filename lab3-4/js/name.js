
/* 获取「更换皮肤」按钮 */
const skinBtn = document.getElementById('skinBtn');
/* 给按钮绑定单击事件 */
skinBtn.addEventListener('click', function () {
  const body = document.body;

  /* 判断：如果 <body> 已有 night 类就移除（切回白天），否则添加（切到夜晚） */
  if (body.classList.contains('night')) {
    body.classList.remove('night');
    skinBtn.textContent = '更换皮肤';   // 按钮文案切回
  } else {
    body.classList.add('night');
    skinBtn.textContent = '恢复日间';   // 按钮文案变为恢复日间
  }
  //body.classList.toggle('night');  // 也可以用 toggle 方法切换类名
});
 
console.log('换肤功能已加载：点击页头的「更换皮肤」按钮，可在白天/夜晚之间切换。');

//实验4
//步骤1：动态加载文章列表（模板字符串 + innerHTML）
const postList = document.getElementById('postList');
const articleCount = document.getElementById('articleCount');
function renderData(list) {
   articleCount.textContent = list.length;            // 数量徽标始终等于当前列表长度
   if (list.length === 0) {                           // 空结果提示
      postList.innerHTML = '<p class="empty-tip">暂无相关文章，换个关键词试试。</p>';
      return;
   }
   /*模板字符串+${}动态插入属性*/
   let html = '';
   list.forEach(function(article){
      html += `
      <article class="article1">
          <h3><a href="${article.link}">${article.title}</a></h3>
          <p class="article-meta">${article.category} · ${article.date}</p>
          <p class="excerpt">${article.excerpt}</p>

      </article>`
   })
   postList.innerHTML = html;
}
renderData(articles);                                 // 页面加载时渲染全部文章

//步骤3：本地存储读写（对象数组 ⇄ JSON 字符串）
function saveToLocal(key, value) {
   localStorage.setItem(key, JSON.stringify(value));
}
function getFromLocal(key) {
   const str = localStorage.getItem(key);
   return str ? JSON.parse(str) : [];
}

//步骤2：显示留言信息（createElement + append）
let messages = [];
let messageId = 1;                                    // 自增编号

function renderMessage() {
  messages = getFromLocal('messages');                // 每次从本地读取最新数据
  messageId = messages.reduce(function (max, m) {     // 恢复编号：已有最大值 + 1
    return Math.max(max, m.messageId || 0);
  }, 0) + 1;

  const list = document.getElementById('messageList');
  list.innerHTML = '';                                // ① 清空旧节点

  messages.forEach(function (m) {
    const li = document.createElement('li');          // ② 创建 li
    li.className = 'message-item';

    const name = document.createElement('span');      // ③ 创建用户名 span
    name.className = 'msg-name';
    name.textContent = m.name + '：';

    const content = document.createElement('span');   // ④ 创建内容 span
    content.className = 'msg-content';
    content.textContent = m.content;

    li.append(name, content);                         // ⑤ 子节点挂到 li
    list.append(li);                                  // ⑥ li 挂到 ul
  });

  document.getElementById('msgCount').textContent = messages.length; // ⑦ 数量
}
//写入
document.getElementById('msgForm').addEventListener('submit', function(event) {
    event.preventDefault(); // 阻止表单默认提交行为
    const name = document.getElementById('msgName').value.trim();
    const msgContent = document.getElementById('msgContent').value.trim();
    if (name && msgContent) {
        messages.push({ messageId: messageId++, name:name, content:msgContent });
        saveToLocal('messages', messages);             // 全部留言写入本地
    }
    renderMessage(); // 重新渲染留言列表
    this.reset();
});
//步骤4：搜索框（filter 条件查询）与重置
document.getElementById('searchInput').addEventListener('input', function() {
    const keyword = document.getElementById('searchInput').value.trim();
    const result = articles.filter(article => article.title.includes(keyword) || article.excerpt.includes(keyword));
    renderData(result);
});
document.getElementById('resetButton').addEventListener('click', function() {
    document.getElementById('searchInput').value = '';  // 清空输入框
    renderData(articles);                               // 恢复全部文章
});

//页面加载时恢复本地留言
renderMessage();
