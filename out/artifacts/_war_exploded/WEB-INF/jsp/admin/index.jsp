<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<c:set var="active" value="index"/>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8"/>
    <title>后台首页 - 宠物商城</title>
    <link rel="stylesheet" href="${ctx}/css/admin.css">
</head>
<body>

<div class="a_top">
    <div class="a_top_in">
        <a class="a_logo" href="${ctx}/admin/index">宠物商城 · 后台管理</a>
        <div class="a_user">
            你好，${sessionScope.user.username}
            <a href="${ctx}/index">返回前台</a>
            <a href="${ctx}/logout">退出</a>
        </div>
    </div>
</div>

<div class="a_wrap">
    <%@ include file="menu.jsp" %>

    <div class="a_main">

        <div class="a_stats">
            <div class="a_stat">分类数量<b>${categoryCount}</b></div>
            <div class="a_stat">宠物数量<b>${petCount}</b></div>
            <div class="a_stat">订单数量<b>${orderCount}</b></div>
            <div class="a_stat">账户数量<b>${userCount}</b></div>
        </div>

        <div class="a_card">
            <h2>最近订单</h2>
            <c:choose>
                <c:when test="${empty orders}">
                    <div class="a_empty">还没有订单</div>
                </c:when>
                <c:otherwise>
                    <table class="a_table">
                        <tr>
                            <th width="90">订单号</th>
                            <th width="120">下单用户</th>
                            <th width="160">下单时间</th>
                            <th width="110">金额</th>
                            <th width="100">状态</th>
                            <th class="left">商品</th>
                        </tr>
                        <c:forEach var="order" items="${orders}" begin="0" end="4">
                            <tr>
                                <td>${order.orderId}</td>
                                <td>${order.username}</td>
                                <td><fmt:formatDate value="${order.orderDate}" pattern="yyyy-MM-dd HH:mm"/></td>
                                <td>￥<fmt:formatNumber value="${order.total}" pattern="0.00"/></td>
                                <td><span class="a_st s${order.status}">${order.statusText}</span></td>
                                <td class="left">
                                    <c:forEach var="item" items="${order.items}">
                                        ${item.petTitle}×${item.quantity}&nbsp;
                                    </c:forEach>
                                </td>
                            </tr>
                        </c:forEach>
                    </table>
                </c:otherwise>
            </c:choose>
        </div>

    </div>
</div>

</body>
</html>
