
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
const postList = document.getElementById('postList');
const articleCount = document.getElementById('articleCount');

function renderData(list) {
   articleCount.textContent = list.length;

   if(list.length === 0){
      postList.innerHTML = '<p class="empty-tip">暂无文章</p>';
      return;
   }
   /*模板字符串+￥{}动态插入属性*/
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
renderData(articles);
  