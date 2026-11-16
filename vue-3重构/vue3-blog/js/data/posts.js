/* ============================================================
 * posts.js · 博客数据模块（Vue3 重构版）
 * 采用普通 script 标签挂载到 window.BLOG_DATA，
 * 避免 file:// 直接打开时 ES Module 的跨域限制。
 * ============================================================ */
(function () {
  // 文章列表（原 posts.js 的 5 篇文章，新增 body 正文字段供详情页渲染）
  const articles = [
    {
      id: 1,
      category: 'CSS',
      title: '实验 2：CSS 样式重置与组件化拆分',
      date: '2026-09-20',
      tags: ['CSS', '学习笔记'],
      excerpt: '从<!DOCTYPE> 讲起，梳理 header / nav / main / article / footer……',
      body: [
        '实验一我们把所有样式都写在了 1.css 一个文件里。当页面变多后，这种写法会越来越难维护。实验二要做的，就是把样式按职责拆开，让多个页面能复用同一套页头、页脚和卡片样式。',
        '## 一、为什么要做样式重置',
        '不同浏览器会给 HTML 元素加默认样式，比如 body 自带外边距、列表自带圆点。为了让页面在所有浏览器上从同一起点开始，我们新建 reset.css 把这些默认值清掉。',
        '> 注意：不要图省事写 * { margin:0; padding:0; }，它会把标题、段落该有的间距也清掉。',
        '## 二、CSS 文件怎么拆',
        '拆分后的结构：reset.css（重置）→ base.css（基础）→ common.css（公共组件）→ 页面专属 CSS。在 HTML 的 head 里按顺序引用：先重置，再基础，再公共组件，最后才是当前页面自己的样式。',
        '## 三、新建内容页复用公共样式',
        '页头、页脚、导航直接复用公共组件，CSS 只加载三个公共文件，再额外加载文章页自己的样式。以后改导航颜色，只改 common.css 一处，所有页面同时生效。'
      ]
    },
    {
      id: 2,
      category: 'HTML',
      title: 'HTML5 语义化标签实战笔记',
      date: '2026-09-21',
      tags: ['HTML', '前端'],
      excerpt: '用 <header>、<main>、<aside> 重排博客结构，理解「内容与样式分离」的写法。',
      body: [
        '语义化标签，指的是见名知意的 HTML 标签：header 表示页头、nav 表示导航、main 表示主体、article 表示独立文章、aside 表示侧边栏、footer 表示页脚。',
        '## 一、为什么要用语义化标签',
        '第一，代码可读性强，结构一眼就能看懂；第二，搜索引擎更容易抓取页面内容，对 SEO 友好；第三，屏幕阅读器等无障碍工具能正确识别页面区域。',
        '## 二、重构思路',
        '把原来满屏的 div 换成对应语义标签，最外层用 header 包裹导航，主体内容放进 main，文章卡片用 article，侧边栏用 aside，最后用 footer 收尾。',
        '> 经验：div 不是不能用，而是在有明确语义的场景下，优先选择语义标签；纯布局容器再用 div。',
        '## 三、踩坑记录',
        'section 标签一般要带标题（h1~h6），不要把它当普通容器滥用；article 强调「可独立分发的内容」，一篇博客正文、一条评论都可以是 article。'
      ]
    },
    {
      id: 3,
      category: 'CSS',
      title: 'Flexbox 布局从入门到实战',
      date: '2026-10-02',
      tags: ['CSS', 'Flex'],
      excerpt: '主轴与交叉轴、justify-content、align-items，手写导航栏与卡片栅格。',
      body: [
        'Flexbox 是目前最常用的一维布局方案，父元素设置 display: flex 后，子元素就成了弹性项目，可以沿主轴灵活排列。',
        '## 一、两个核心概念',
        '主轴（main axis）由 flex-direction 决定，默认水平从左到右；交叉轴（cross axis）与主轴垂直。justify-content 控制主轴对齐，align-items 控制交叉轴对齐。',
        '## 二、常用属性速查',
        'justify-content: center / space-between / space-around 控制项目间距；flex: 1 让项目按比例瓜分剩余空间；flex-wrap: wrap 允许换行。',
        '> 坑点：align-items: center 做垂直居中时，父容器必须有确定高度，否则看不出效果。',
        '## 三、实战场景',
        '本博客的页头导航就是 Flex 三栏布局：品牌在左、导航居中、按钮在右，用 justify-content: space-between 一行搞定，比 float 方案清爽很多。'
      ]
    },
    {
      id: 4,
      category: 'JavaScript',
      title: '实验3：表单事件与正则校验',
      date: '2026-10-10',
      tags: ['JavaScript', '学习笔记'],
      excerpt: 'focus / blur / submit 事件与正则表达式，实现注册表单的逐项校验。',
      body: [
        '表单是网页收集用户输入的主要方式，实验 3 通过 focus、blur、submit 三个事件配合正则表达式，完成注册表单的实时校验。',
        '## 一、三个关键事件',
        'focus：输入框获得焦点时弹出格式提示；blur：失去焦点时立即校验并给出红字错误；submit：点击提交时逐项校验，event.preventDefault() 阻止页面默认刷新。',
        '## 二、正则表达式',
        '用户名 /^\\w{4,12}$/、邮箱 /^[\\w.-]+@[\\w.-]+\\.\\w{2,}$/、手机号 /^1\\d{10}$/、密码 /^\\w{6,18}$/，确认密码还要额外比对两次输入是否一致。',
        '> 注意：校验永远不能只靠前端，后端必须再校验一遍；前端校验只为改善体验。',
        '## 三、重构演进',
        '在 Vue3 版本中，DOM 操作全部交给数据驱动：输入框值、错误文案、红框状态都收进 data，方法只负责改数据，模板自动更新。'
      ]
    },
    {
      id: 5,
      category: '生活',
      title: '记录一次踩坑：浏览器兼容与居中问题',
      date: '2026-10-15',
      tags: ['生活', '前端'],
      excerpt: '常见居中方案的对比与踩坑记录，顺便聊聊浏览器调试工具的使用。',
      body: [
        '居中是前端面试的经典题，也是新手最容易卡住的地方。这篇笔记记录我实际踩过的坑和几种可行方案。',
        '## 一、水平居中',
        '行内元素给父元素 text-align: center；块级元素定宽后用 margin: 0 auto；Flex 方案直接 justify-content: center，最通用。',
        '## 二、垂直居中',
        '父元素 display: flex 加 align-items: center 即可；不知道高度时还可以用绝对定位配合 transform: translate(-50%, -50%)。',
        '> 踩坑：line-height 等于高度只适合单行文本，多行内容会错位。',
        '## 三、调试工具',
        'F12 打开开发者工具，Elements 面板可以实时改样式看效果，Computed 面板能看到元素最终生效的样式，排查样式冲突全靠它。'
      ]
    }
  ];

  // 标签云
  const tags = ['HTML', 'CSS', 'Flex', '盒模型', '前端', '学习笔记', '生活'];

  // 暴露到全局
  window.BLOG_DATA = { articles: articles, tags: tags };
})();
