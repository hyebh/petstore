<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8"/>
    <title>用户注册 - 宠物商城</title>
    <link rel="stylesheet" href="${ctx}/css/login.css">
</head>
<body>

<div class="lg_top">
    <a href="${ctx}/index" class="lg_logo">宠物商城<span>PET STORE</span></a>
</div>

<div class="lg_box">
    <div class="lg_switch">已有账号？<a href="${ctx}/login">直接登录</a></div>

    <div class="lg_tabs"><span class="on">账号注册</span></div>

    <form method="post" action="${ctx}/register">
        <div class="lg_row">
            <label>用户名</label>
            <input type="text" name="username" value="${username}" placeholder="3-20 位字母、数字或下划线"
                   autocomplete="username">
        </div>
        <div class="lg_row">
            <label>密码</label>
            <input type="password" name="password" placeholder="6-20 位，区分大小写" autocomplete="new-password">
        </div>
        <div class="lg_row">
            <label>确认密码</label>
            <input type="password" name="repassword" placeholder="请再次输入密码" autocomplete="new-password">
        </div>

        <div class="lg_err">${error}</div>

        <label class="lg_agree">
            <input type="checkbox" checked> 我已阅读并同意《宠物商城用户协议》
        </label>

        <button type="submit" class="lg_btn">立即注册</button>
    </form>

    <div class="lg_foot">
        <a href="${ctx}/index">返回首页</a>
    </div>
</div>

</body>
</html>
