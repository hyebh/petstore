<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<c:set var="active" value="cart"/>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8"/>
    <title>确认订单 - 宠物商城</title>
    <link rel="stylesheet" href="${ctx}/css/home.css">
    <link rel="stylesheet" href="${ctx}/css/user.css">
</head>
<body>
<div class="szwrap">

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
                <li><a href="${ctx}/user">你好，${sessionScope.user.username}</a></li>
                <li><a href="${ctx}/logout">退出</a></li>
                <li class="${active == 'cart' ? 'on' : ''}"><a href="${ctx}/cart">购物车</a></li>
                <li><a href="#">手机版</a></li>
            </ul>
        </div>
    </div>

    <div class="u_wrap">

        <div class="u_crumb">
            <a href="${ctx}/index">首页</a> &gt; <a href="${ctx}/cart">购物车</a> &gt; <span>确认订单</span>
        </div>

        <div class="u_step">
            <span class="done">1. 我的购物车</span>
            <span class="on">2. 确认订单信息</span>
            <span>3. 提交成功</span>
        </div>

        <form method="post" action="${ctx}/order?action=submit">

            <div class="u_card">
                <h2>收货信息</h2>
                <div class="u_info">
                    <p><span>收货人</span>${sessionScope.user.username}</p>
                    <p><span>联系电话</span>${empty sessionScope.user.phone ? '未填写（可在用户中心补充）' : sessionScope.user.phone}</p>
                    <c:choose>
                        <c:when test="${empty sessionScope.user.addr}">
                            <p class="u_addr">
                                <span>收货地址</span>
                                <textarea name="addr" rows="2" placeholder="还没有填写收货地址，请在这里补充，提交后会自动保存到账户"></textarea>
                            </p>
                        </c:when>
                        <c:otherwise>
                            <p><span>收货地址</span>${sessionScope.user.addr}</p>
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>

            <div class="u_card">
                <h2>商品清单</h2>
                <table class="u_table">
                    <tr>
                        <th>宠物</th>
                        <th width="110">单价</th>
                        <th width="80">数量</th>
                        <th width="120">小计</th>
                    </tr>
                    <c:forEach var="item" items="${sessionScope.cart.items}">
                        <tr>
                            <td class="pic">
                                <img src="${ctx}/petimg/${item.pet.photo}" alt="${item.pet.title}">
                                <a href="${ctx}/detail?id=${item.pet.id}">${item.pet.title}</a>
                            </td>
                            <td>￥<fmt:formatNumber value="${item.pet.price}" pattern="0.00"/></td>
                            <td>${item.quantity}</td>
                            <td class="sub">￥<fmt:formatNumber value="${item.subtotal}" pattern="0.00"/></td>
                        </tr>
                    </c:forEach>
                </table>
            </div>

            <div class="u_submit_box">
                <div class="u_amount">
                    商品共 ${sessionScope.cart.count} 种，
                    应付总额：<strong>￥<fmt:formatNumber value="${sessionScope.cart.total}" pattern="0.00"/></strong>
                </div>
                <button type="submit" class="u_btn">提交订单</button>
                <a class="u_back" href="${ctx}/cart">返回购物车修改</a>
            </div>

        </form>
    </div>

    <div id="footer">
        <div class="footer_auto">
            <p>Copyright © 2026 PetStore.com All Rights Reserved 宠物商城（Java Web 课程实习项目）</p>
        </div>
    </div>

</div>
</body>
</html>
