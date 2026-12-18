# 个人博客 构建脚本（无需 Maven，直接用 JDK 自带 javac）
# 产物：target\personal-blog 为可直接丢进 Tomcat webapps 的 exploded war 目录
$ErrorActionPreference = 'Stop'
$root = Split-Path -Parent $MyInvocation.MyCommand.Path
$target = Join-Path $root 'target'
$classes = Join-Path $target 'classes'
$wardir = Join-Path $target 'personal-blog'

# 0. 清理旧产物
if (Test-Path $target) { Remove-Item -LiteralPath $target -Recurse -Force }
New-Item -ItemType Directory -Path $classes -Force | Out-Null

# 1. 编译全部 Java（release 17 保证 Tomcat 兼容，UTF-8 防止中文注释报错）
$cp = ((Get-ChildItem (Join-Path $root 'lib') -Filter '*.jar').FullName -join ';')
$sources = Get-ChildItem -LiteralPath (Join-Path $root 'src\main\java') -Recurse -Filter '*.java'
& javac --release 17 -encoding UTF-8 -cp $cp -d $classes $sources.FullName
if ($LASTEXITCODE -ne 0) { throw '编译失败，请检查上面的 javac 报错' }

# 2. 复制资源文件到 classes 根目录
Copy-Item -LiteralPath (Join-Path $root 'src\main\resources\druid.properties') -Destination $classes

# 3. 组装 exploded war 目录
New-Item -ItemType Directory -Path $wardir -Force | Out-Null
Copy-Item -Path (Join-Path $root 'src\main\webapp\*') -Destination $wardir -Recurse
New-Item -ItemType Directory -Path (Join-Path $wardir 'WEB-INF\classes') -Force | Out-Null
New-Item -ItemType Directory -Path (Join-Path $wardir 'WEB-INF\lib') -Force | Out-Null
Copy-Item -Path (Join-Path $classes '*') -Destination (Join-Path $wardir 'WEB-INF\classes') -Recurse

# 运行时依赖（servlet-api 由 Tomcat 提供，排除）
Get-ChildItem -LiteralPath (Join-Path $root 'lib') -Filter '*.jar' |
    Where-Object { $_.Name -notlike '*servlet-api*' } |
    ForEach-Object { Copy-Item -LiteralPath $_.FullName -Destination (Join-Path $wardir 'WEB-INF\lib') }

Write-Output ("BUILD OK -> " + $wardir)
