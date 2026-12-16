<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8"/>
    <title>${pet.title} - 宠物商城</title>
    <link rel="stylesheet" href="${ctx}/css/home.css">
    <style>
        .d_wrap { width: 1190px; margin: 0 auto; }
        .d_crumb { padding: 14px 0; font-size: 13px; color: #999; }
        .d_crumb a { color: #666; }
        .d_crumb a:hover { color: #f65; }
        .d_main { display: flex; padding: 24px; background: #fff; border: 1px solid #e6e6e6; }
        .d_pic { width: 400px; height: 400px; border: 1px solid #eee; }
        .d_pic img { display: block; width: 398px; height: 398px; }
        .d_info { width: 700px; margin-left: 32px; }
        .d_info h1 { font-size: 22px; line-height: 32px; color: #333; font-weight: normal; }
        .d_tag { margin: 10px 0 18px; font-size: 13px; color: #f65; }
        .d_price { padding: 16px 20px; background: #fff7f5; border: 1px solid #ffe2d9; }
        .d_price .now { font-size: 30px; color: #f65; }
        .d_price .now em { font-size: 16px; font-style: normal; }
        .d_price .ext { margin-top: 8px; font-size: 13px; color: #888; }
        .d_row { padding: 13px 0; font-size: 14px; color: #555; border-bottom: 1px dashed #e6e6e6; }
        .d_row .k { display: inline-block; width: 76px; color: #999; }
        .d_buy { margin-top: 26px; }
        .d_buy .btn { display: inline-block; width: 180px; height: 46px; line-height: 46px;
            text-align: center; font-size: 16px; color: #fff; background: #f65; }
        .d_buy .btn:hover { background: #e54; color: #fff; }
        .d_buy .back { margin-left: 14px; font-size: 14px; color: #666; }
        .d_desc { margin-top: 20px; background: #fff; border: 1px solid #e6e6e6; }
        .d_desc h2 { height: 44px; line-height: 44px; padding-left: 20px; font-size: 16px;
            font-weight: normal; color: #f65; border-bottom: 1px solid #e6e6e6; }
        .d_desc .txt { padding: 20px; font-size: 14px; line-height: 28px; color: #555; }
    </style>
</head>
<body>
<div class="d_wrap">

    <%-- 面包屑：分类名与标题都由控制器传入 --%>
    <div class="d_crumb">
        <a href="${ctx}/index">首页</a> &gt;
        <a href="${ctx}/list?categoryId=${pet.categoryId}">${categoryName}</a> &gt;
        <span>${pet.title}</span>
    </div>

    <div class="d_main">
        <div class="d_pic">
            <img src="${ctx}/petimg/${pet.photo}" alt="${pet.title}">
        </div>
        <div class="d_info">
            <h1>${pet.title}</h1>
            <p class="d_tag">${pet.tag}</p>
            <div class="d_price">
                <p class="now"><em>￥</em><fmt:formatNumber value="${pet.price}" pattern="0.00"/></p>
                <p class="ext">库存 ${pet.stock} 件　商品编号 ${pet.id}</p>
            </div>
            <div class="d_row"><span class="k">所属分类</span>${categoryName}</div>
            <div class="d_row"><span class="k">服务保障</span>正品保障　极速发货　七天退换</div>
            <div class="d_row"><span class="k">配　　送</span>全国包邮，下单后 48 小时内发出</div>
            <div class="d_buy">
                <a class="btn" href="${ctx}/cart?action=add&amp;id=${pet.id}">加入购物车</a>
                <a class="back" href="${ctx}/index">继续逛逛</a>
            </div>
        </div>
    </div>

    <div class="d_desc">
        <h2>宠物详情</h2>
        <div class="txt">
            <c:choose>
                <c:when test="${empty pet.descs}">暂无详细介绍。</c:when>
                <c:otherwise>${pet.descs}</c:otherwise>
            </c:choose>
        </div>
    </div>

</div>
</body>
</html>
