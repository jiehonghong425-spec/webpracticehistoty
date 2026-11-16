const articles = [
    {
      id: 1,
      category: 'CSS',
      title: '实验 2：CSS 样式重置与组件化拆分',
      date: '2026-09-20',
      tags: ['CSS', '学习笔记'],
      excerpt: '从<!DOCTYPE> 讲起，梳理 header / nav / main / article / footer……',
      body: [
        '实验一我们把所有样式都写在了 1.css 一个文件里。当页面变多后，这种写法会越来越难维护。',
        '## 一、为什么要做样式重置',
        '不同浏览器会给 HTML 元素加默认样式，比如 body 自带外边距、列表自带圆点。',
        '> 注意：不要图省事写 * { margin:0; padding:0; }，它会把标题该有的间距也清掉。',
        '## 二、CSS 文件怎么拆',
        '拆分后的结构：reset.css（重置）→ base.css（基础）→ common.css（公共组件）→ 页面专属 CSS。'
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
        '语义化标签，指的是见名知意的 HTML 标签：header 表示页头、main 表示主体、article 表示文章。',
        '## 一、为什么要用语义化标签',
        '代码可读性强、对 SEO 友好、屏幕阅读器能正确识别页面区域。',
        '> 经验：div 不是不能用，有明确语义的场景优先选择语义标签。'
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
        'Flexbox 是目前最常用的一维布局方案，父元素设置 display: flex 后，子元素就成了弹性项目。',
        '## 一、两个核心概念',
        '主轴由 flex-direction 决定；justify-content 控制主轴对齐，align-items 控制交叉轴对齐。',
        '> 坑点：align-items: center 做垂直居中时，父容器必须有确定高度。'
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
        '实验 3 通过 focus、blur、submit 三个事件配合正则表达式，完成注册表单的实时校验。',
        '## 一、三个关键事件',
        'focus 弹出格式提示；blur 立即校验；submit 时用 preventDefault 阻止页面刷新。',
        '> 注意：前端校验只为改善体验，后端必须再校验一遍。'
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
        '居中是前端面试的经典题，这篇笔记记录实际踩过的坑和几种可行方案。',
        '## 一、水平居中',
        '块级元素定宽后用 margin: 0 auto；Flex 方案直接 justify-content: center。',
        '> 踩坑：line-height 等于高度只适合单行文本，多行内容会错位。'
      ]
    }
  ];

  const tags = ['HTML', 'CSS', 'Flex', '盒模型', '前端', '学习笔记', '生活'];