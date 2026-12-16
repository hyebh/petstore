<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8"/>
    <title>用户登录 - 宠物商城</title>
    <link rel="stylesheet" href="${ctx}/css/login.css">
</head>
<body>

<%-- 顶部只留 logo，和波奇登录页一致：注册登录流程里不放导航，避免用户分心 --%>
<div class="lg_top">
    <a href="${ctx}/index" class="lg_logo">宠物商城<span>PET STORE</span></a>
</div>

<div class="lg_box">
    <div class="lg_switch">还没有账号？<a href="${ctx}/register">免费注册</a></div>

    <div class="lg_tabs"><span class="on">账号登录</span></div>

    <form method="post" action="${ctx}/login">
        <div class="lg_row">
            <label>用户名</label>
            <input type="text" name="username" value="${username}" placeholder="请输入用户名" autocomplete="username">
        </div>
        <div class="lg_row">
            <label>密码</label>
            <input type="password" name="password" placeholder="请输入密码" autocomplete="current-password">
        </div>

        <div class="lg_err">${error}</div>

        <button type="submit" class="lg_btn">登 录</button>
    </form>

    <div class="lg_foot">
        <a href="${ctx}/index">返回首页</a><span>|</span><a href="${ctx}/cart">查看购物车</a>
    </div>
</div>

</body>
</html>
