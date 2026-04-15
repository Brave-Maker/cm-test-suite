# CaseManager UI 自动化测试

基于 TestNG + Selenium + Page Object 搭建 UI 自动化测试框架，设计并实现 10+ 条 Web 端测试用例

## 前置条件

1. `backend` 已启动，默认 `http://127.0.0.1:8081`
2. `frontend` 已启动，默认 `http://127.0.0.1:5173`
3. 本机安装 Edge 或 Chrome 浏览器

## 运行方式

```bash
mvn test
```

## 配置文件

配置文件位于：

- `src/test/resources/config/test-config.properties`

关键配置：

- `base.url`
- `browser`
- `headless`

## 当前自动化覆盖

- 登录页空表单校验
- 注册成功并跳转项目页
- 退出后重新登录成功
- 创建项目、搜索项目
- 进入项目详情后创建目录、重命名目录
- 创建用例、打开用例、保存用例
- 删除用例、删除目录、删除项目、退出登录
