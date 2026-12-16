<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<c:set var="active" value="cart"/>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8"/>
    <title>购物车 - 宠物商城</title>
    <link rel="stylesheet" href="${ctx}/css/home.css">
    <style>
        .c_wrap { width: 1190px; margin: 0 auto; }
        .c_head { padding: 18px 0 10px; }
        .c_head h1 { font-size: 22px; font-weight: normal; color: #f65; }
        .c_crumb { padding: 0 0 14px; font-size: 13px; color: #999; }
        .c_crumb a { color: #666; }
        .c_crumb a:hover { color: #f65; }
        .c_table { width: 100%; border-collapse: collapse; background: #fff; border: 1px solid #e6e6e6; }
        .c_table th { height: 40px; font-size: 14px; font-weight: normal; color: #666;
                      background: #fafafa; border-bottom: 1px solid #e6e6e6; }
        .c_table td { padding: 14px 10px; font-size: 14px; color: #555;
                      border-bottom: 1px solid #f0f0f0; text-align: center; }
        .c_table td.pic { text-align: left; }
        .c_table td.pic img { width: 80px; height: 80px; border: 1px solid #eee; vertical-align: middle; }
        .c_table td.pic span { display: inline-block; width: 460px; margin-left: 14px;
                               vertical-align: middle; color: #333; }
        .c_table td.price, .c_table td.sub { color: #f65; }
        .c_table a.del { color: #999; }
        .c_table a.del:hover { color: #f65; }
        .c_table td.num { white-space: nowrap; }
        .c_table td.num a.step { display: inline-block; width: 22px; height: 22px; margin: 0 4px;
                                 font-size: 14px; line-height: 20px; color: #666;
                                 border: 1px solid #ddd; background: #fff; vertical-align: middle; }
        .c_table td.num a.step:hover { color: #f65; border-color: #f65; }
        .c_table td.num input { width: 42px; height: 22px; padding: 0 4px; text-align: center;
                                font-size: 13px; color: #333; border: 1px solid #ddd;
                                vertical-align: middle; box-sizing: border-box; }
        .c_sum { margin-top: 16px; padding: 14px 20px; background: #fff; border: 1px solid #e6e6e6;
                 text-align: right; font-size: 14px; color: #555; }
        .c_sum strong { font-size: 24px; color: #f65; }
        .c_sum .btn { display: inline-block; margin-left: 20px; padding: 0 30px;
                      font-size: 16px; line-height: 40px; color: #fff; background: #f65; }
        .c_sum .btn:hover { background: #e54; color: #fff; }
        .c_sum a.clear { margin-left: 16px; font-size: 13px; color: #999; }
        .c_empty { padding: 60px 0; background: #fff; border: 1px solid #e6e6e6; text-align: center;
                   font-size: 14px; color: #888; }
        .c_empty a { color: #f65; }
    </style>
</head>
<body>

<%-- ===== 顶部工具条（与首页同一套，当前页高亮） ===== --%>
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
            <c:choose>
                <c:when test="${empty sessionScope.user}">
                    <li><a href="${ctx}/login">登录</a></li>
                    <li><a href="${ctx}/register">注册</a></li>
                </c:when>
                <c:otherwise>
                    <li><a href="${ctx}/user">你好，${sessionScope.user.username}</a></li>
                    <li><a href="${ctx}/logout">退出</a></li>
                </c:otherwise>
            </c:choose>
            <li class="${active == 'cart' ? 'on' : ''}"><a href="${ctx}/cart">购物车</a></li>
            <li><a href="${ctx}/user">我的订单</a></li>
            <li><a href="#">手机版</a></li>
        </ul>
    </div>
</div>

<div class="c_wrap">

    <div class="c_head"><h1>购物车</h1></div>
    <div class="c_crumb">
        <a href="${ctx}/index">首页</a> &gt; <span>购物车</span>
    </div>

    <c:choose>
        <%-- 购物车为空或还没加过商品 --%>
        <c:when test="${empty sessionScope.cart.items}">
            <div class="c_empty">
                购物车还是空的，<a href="${ctx}/index">去首页挑一只吧</a>
            </div>
        </c:when>
        <c:otherwise>
            <table class="c_table">
                <tr>
                    <th>商品</th>
                    <th width="140">单价</th>
                    <th width="100">数量</th>
                    <th width="140">小计</th>
                    <th width="100">操作</th>
                </tr>
                <c:forEach var="item" items="${sessionScope.cart.items}">
                    <tr>
                        <td class="pic">
                            <img src="${ctx}/petimg/${item.pet.photo}" alt="${item.pet.title}">
                            <span>
                                <a href="${ctx}/detail?id=${item.pet.id}">${item.pet.title}</a>
                            </span>
                        </td>
                        <td class="price">￥<fmt:formatNumber value="${item.pet.price}" pattern="0.00"/></td>
                        <td class="num">
                            <a class="step" href="${ctx}/cart?action=update&amp;id=${item.pet.id}&amp;quantity=${item.quantity - 1}">－</a>
                            <input type="text" value="${item.quantity}"
                                   onchange="location.href='${ctx}/cart?action=update&amp;id=${item.pet.id}&amp;quantity=' + this.value">
                            <a class="step" href="${ctx}/cart?action=update&amp;id=${item.pet.id}&amp;quantity=${item.quantity + 1}">＋</a>
                        </td>
                        <td class="sub">￥<fmt:formatNumber value="${item.subtotal}" pattern="0.00"/></td>
                        <td><a class="del" href="${ctx}/cart?action=del&amp;id=${item.pet.id}">删除</a></td>
                    </tr>
                </c:forEach>
            </table>

            <div class="c_sum">
                共 ${sessionScope.cart.count} 种商品，合计：<strong>￥<fmt:formatNumber value="${sessionScope.cart.total}" pattern="0.00"/></strong>
                <a class="btn" href="${ctx}/order?action=confirm">去结算</a>
                <a class="clear" href="${ctx}/cart?action=clear">清空购物车</a>
            </div>
        </c:otherwise>
    </c:choose>

</div>
</body>
</html>
