/*
 * posts.js —— 重构博客主页的模拟数据（单独存放，对应实验文档"模拟数据单独放一个 js 文件"的要求）
 * 字段与实验文档图示保持一致：
 *   文章 article：id / date / category / title / summary
 *   留言 message：id / nickname / content
 * 内容沿用实验4 posts.js 的数据，只把 excerpt 改名为 summary，并补齐了 id 与日期。
 */

// 博文数组：index.html 里的 v-for 直接遍历它
const blogArticles = [
  {
    id: 1,
    date: '2026-09-01',
    category: 'CSS',
    title: '我的第一篇博客',
    summary: '用文字记录学习与生活，从一个小小的博客开始。没什么大道理，就是想找个地方写日常、说说想法。'
  },
  {
    id: 2,
    date: '2026-09-03',
    category: 'HTML',
    title: '用 HTML 搭建文章结构',
    summary: '先让内容有清晰的结构，再考虑页面的外观。由外到内分层写，每步都在浏览器里验证。'
  },
  {
    id: 3,
    date: '2026-10-02',
    category: 'CSS',
    title: 'Flexbox 布局从入门到实战',
    summary: '主轴与交叉轴、justify-content、align-items，手写导航栏与卡片栅格。'
  },
  {
    id: 4,
    date: '2026-10-10',
    category: 'JavaScript',
    title: '实验3：表单事件与正则校验',
    summary: 'focus / blur / submit 事件与正则表达式，实现注册表单的逐项校验。'
  },
  {
    id: 5,
    date: '2026-10-15',
    category: '生活',
    title: '记录一次踩坑：浏览器兼容与居中问题',
    summary: '常见居中方案的对比与踩坑记录，顺便聊聊浏览器调试工具的使用。'
  }
];

// 留言数组：初始放两条，方便打开页面就能看到 v-for 渲染和删除效果
const blogMessages = [
  {
    id: 1,
    nickname: '小林',
    content: '写得很清楚，跟着做了一遍，样式重置那节很有用。'
  },
  {
    id: 2,
    nickname: '阿泽',
    content: '请问 Flexbox 那篇后面会更新实战案例吗？'
  }
];
