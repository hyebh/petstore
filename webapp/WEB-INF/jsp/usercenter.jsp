<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<c:set var="active" value="user"/>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8"/>
    <title>用户中心 - 宠物商城</title>
    <link rel="stylesheet" href="${ctx}/css/home.css">
    <link rel="stylesheet" href="${ctx}/css/user.css">
</head>
<body>
<div class="szwrap">

    <%-- 顶部工具条 --%>
    <div id="toolbar">
        <div class="toolbar_auto">
            <ul class="toolbar_left left">
                <li class="${active == 'home' ? 'toolbarColor' : ''}"><a href="${ctx}/index">宠物商城</a></li>
                <li class="${active == 'list' ? 'toolbarColor' : ''}"><a href="${ctx}/list">全部宠物</a></li>
                <li class="${active == 'user' ? 'toolbarColor' : ''}"><a href="${ctx}/user">用户中心</a></li>
                <li><a href="#">宠物百科</a></li>
                <li><a href="#">关于我们</a></li>
            </ul>
            <ul class="toolbar_right right">
                <li class="${active == 'user' ? 'on' : ''}"><a href="${ctx}/user">你好，${sessionScope.user.username}</a></li>
                <li><a href="${ctx}/logout">退出</a></li>
                <li class="${active == 'cart' ? 'on' : ''}"><a href="${ctx}/cart">购物车</a></li>
                <li><a href="#">手机版</a></li>
            </ul>
        </div>
    </div>

    <div class="u_wrap">

        <div class="u_crumb">
            <a href="${ctx}/index">首页</a> &gt; <span>用户中心</span>
        </div>

        <c:if test="${not empty param.order}">
            <div class="u_ok">订单提交成功，订单号 ${param.order}，我们会尽快安排发货。</div>
        </c:if>

        <div class="u_body">

            <%-- 左侧菜单 --%>
            <div class="u_side">
                <div class="u_side_tit">我的账户</div>
                <ul>
                    <li class="on"><a href="${ctx}/user">账户信息与订单</a></li>
                    <li><a href="${ctx}/cart">我的购物车</a></li>
                    <li><a href="${ctx}/list">继续挑选宠物</a></li>
                    <li><a href="${ctx}/logout">退出登录</a></li>
                </ul>
            </div>

            <%-- 右侧主体 --%>
            <div class="u_main">

                <div class="u_card">
                    <h2>账户信息</h2>
                    <div class="u_info">
                        <p><span>用户名</span>${sessionScope.user.username}</p>
                        <p><span>用户编号</span>${sessionScope.user.userId}</p>
                        <p><span>联系电话</span>${empty sessionScope.user.phone ? '未填写' : sessionScope.user.phone}</p>
                        <p><span>电子邮箱</span>${empty sessionScope.user.email ? '未填写' : sessionScope.user.email}</p>
                        <p><span>收货地址</span>${empty sessionScope.user.addr ? '未填写，下单确认页可以补填' : sessionScope.user.addr}</p>
                    </div>
                </div>

                <div class="u_card" id="orders">
                    <h2>我的订单</h2>

                    <c:choose>
                        <c:when test="${empty orders}">
                            <div class="u_empty">还没有下过单，<a href="${ctx}/list">去挑一只宠物吧</a></div>
                        </c:when>
                        <c:otherwise>
                            <c:forEach var="order" items="${orders}">
                                <div class="u_order">
                                    <div class="u_order_hd">
                                        <span class="no">订单号：${order.orderId}</span>
                                        <span class="time"><fmt:formatDate value="${order.orderDate}" pattern="yyyy-MM-dd HH:mm"/></span>
                                        <span class="st">${order.statusText}</span>
                                        <span class="sum">合计：￥<fmt:formatNumber value="${order.total}" pattern="0.00"/></span>
                                    </div>
                                    <table class="u_table">
                                        <tr>
                                            <th>宠物</th>
                                            <th width="110">单价</th>
                                            <th width="80">数量</th>
                                            <th width="120">小计</th>
                                        </tr>
                                        <c:forEach var="item" items="${order.items}">
                                            <tr>
                                                <td class="pic">
                                                    <img src="${ctx}/petimg/${item.petPhoto}" alt="${item.petTitle}">
                                                    <a href="${ctx}/detail?id=${item.petId}">${item.petTitle}</a>
                                                </td>
                                                <td>￥<fmt:formatNumber value="${item.unitPrice}" pattern="0.00"/></td>
                                                <td>${item.quantity}</td>
                                                <td class="sub">￥<fmt:formatNumber value="${item.subtotal}" pattern="0.00"/></td>
                                            </tr>
                                        </c:forEach>
                                    </table>
                                    <div class="u_order_bt">
                                        共 ${order.quantitySum} 件商品
                                        <a class="u_more" href="${ctx}/order?action=detail&amp;id=${order.orderId}">查看订单详情</a>
                                    </div>
                                </div>
                            </c:forEach>
                        </c:otherwise>
                    </c:choose>
                </div>

            </div>
        </div>
    </div>

    <div id="footer">
        <div class="footer_auto">
            <p>Copyright © 2026 PetStore.com All Rights Reserved 宠物商城（Java Web 课程实习项目）</p>
        </div>
    </div>

</div>
</body>
</html>
