<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<c:set var="active" value="list"/>
<!DOCTYPE html>
<html>
<head>
    <title>${listTitle} - 宠物商城</title>
    <meta charset="utf-8"/>
    <link rel="stylesheet" href="${ctx}/css/home.css">
    <link rel="stylesheet" href="${ctx}/css/list.css">
</head>
<body>
<div class="szwrap">

    <%-- ===== 顶部工具条 ===== --%>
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
                <li class="${active == 'user' ? 'on' : ''}"><a href="${ctx}/user">我的订单</a></li>
                <li><a href="#">手机版</a></li>
            </ul>
        </div>
    </div>

    <%-- ===== 头部 ===== --%>
    <div id="header">
        <div class="top_auto">
            <div class="logo">
                <a href="${ctx}/index">
                    <img src="${ctx}/img/logo.png" alt="宠物商城">
                    <span class="lname">宠物商城</span>
                    <span class="len">PET STORE</span>
                </a>
            </div>
            <div class="top_search left">
                <form method="get" action="${ctx}/list">
                    <div class="search_left">
                        <input type="text" name="keyword" class="search" value="${empty keyword ? '请输入关键字' : keyword}">
                    </div>
                    <input type="submit" class="search_btn" value="搜 索">
                </form>
            </div>
            <div class="s_search">热门搜索：
                <a href="${ctx}/list?keyword=猫">布偶猫</a>
                <a href="${ctx}/list?keyword=狗">金毛</a>
                <a href="${ctx}/list?keyword=鸟">鹦鹉</a>
                <a href="${ctx}/list?keyword=鱼">金鱼</a>
                <a href="${ctx}/list">更多&gt;&gt;</a>
            </div>
            <div class="top_ad right">
                <a href="${ctx}/list">
                    <strong>新人专享福利</strong>
                    <span>注册立减 20 元 · 爆款 9.9 包邮</span>
                </a>
            </div>
        </div>
    </div>

    <%-- ===== 导航 ===== --%>
    <div id="nav">
        <div class="nav_auto">
            <ul class="nav">
                <li><p><a href="${ctx}/index">首页</a></p></li>
                <li class="${empty categoryId ? 'current' : ''}"><p><a href="${ctx}/list">全部宠物</a></p></li>
                <c:forEach var="cat" items="${categories}">
                    <li class="menu_list ${categoryId == cat.categoryId ? 'current' : ''}"><p><a href="${ctx}/list?categoryId=${cat.categoryId}">${cat.name}<em></em></a></p></li>
                </c:forEach>
                <li class="menu_list_r"><p><a href="${ctx}/list">宠物商城</a></p></li>
            </ul>
            <div class="wap"><a href="#">手机版</a></div>
        </div>
    </div>

    <%-- ===== 列表主体 ===== --%>
    <div class="p_wrap">
        <div class="p_crumb">
            <a href="${ctx}/index">首页</a> &gt;
            <c:choose>
                <c:when test="${empty categoryId}"><span>${listTitle}</span></c:when>
                <c:otherwise><a href="${ctx}/list">全部宠物</a> &gt; <span>${listTitle}</span></c:otherwise>
            </c:choose>
        </div>

        <div class="p_tabs">
            <a href="${ctx}/list" <c:if test="${empty categoryId and empty keyword}">class="on"</c:if>>全部</a>
            <c:forEach var="cat" items="${categories}">
                <a href="${ctx}/list?categoryId=${cat.categoryId}"
                   <c:if test="${categoryId == cat.categoryId}">class="on"</c:if>>${cat.name}</a>
            </c:forEach>
            <span class="p_total">共 ${empty pets ? 0 : pets.size()} 件商品</span>
        </div>

        <c:choose>
            <c:when test="${empty pets}">
                <div class="p_empty">没有找到相关宠物，换个关键字试试 <a href="${ctx}/list">看看全部宠物</a></div>
            </c:when>
            <c:otherwise>
                <div class="p_list">
                    <c:forEach var="pet" items="${pets}">
                        <div class="p_card">
                            <a class="p_img" href="${ctx}/detail?id=${pet.id}">
                                <img src="${ctx}/petimg/${pet.photo}" alt="${pet.title}">
                            </a>
                            <div class="p_price"><em>￥</em><fmt:formatNumber value="${pet.price}" pattern="0.00"/></div>
                            <div class="p_tags">
                                <c:if test="${pet.id % 3 == 0}"><span>降价</span></c:if>
                                <span>包邮</span>
                                <c:if test="${pet.id % 2 == 0}"><span>换购</span></c:if>
                            </div>
                            <div class="p_name">
                                <a href="${ctx}/detail?id=${pet.id}">${pet.title} · ${pet.tag}</a>
                            </div>
                            <div class="p_desc">${pet.descs}</div>
                            <div class="p_stock">库存 ${pet.stock} 件 · 编号 ${pet.id}</div>
                            <div class="p_btns">
                                <a class="add" href="${ctx}/cart?action=add&amp;id=${pet.id}">加入购物车</a>
                                <a class="fav" href="#">收藏</a>
                            </div>
                        </div>
                    </c:forEach>
                </div>
            </c:otherwise>
        </c:choose>
    </div>

    <%-- ===== 服务保障 ===== --%>
    <div id="foot_service">
        <div class="foot_s_body">
            <dl><dt>正</dt><dd class="name">正品保障</dd><dd>全场正品 假一罚十</dd></dl>
            <dl><dt>快</dt><dd class="name">极速发货</dd><dd>7 省满 59 免运费</dd></dl>
            <dl><dt>退</dt><dd class="name">无忧退换</dd><dd>七天退换 购买无忧</dd></dl>
            <dl><dt>优</dt><dd class="name">优质服务</dd><dd>品类丰富 多快好省</dd></dl>
            <dl class="last"><dt>诚</dt><dd class="name">诚信电商</dd><dd>宠友放心 值得信赖</dd></dl>
        </div>
    </div>

    <%-- ===== 底部 ===== --%>
    <div id="footer">
        <div class="footer_auto">
            <p class="link">
                <a href="#">关于我们</a><span>|</span><a href="#">购物指南</a><span>|</span><a href="#">配送方式</a><span>|</span>
                <a href="#">售后服务</a><span>|</span><a href="#">联系我们</a><span>|</span><a href="#">网站地图</a>
                <span>|</span>客服热线：400-000-0000
            </p>
            <p>Copyright © 2026 PetStore.com All Rights Reserved 宠物商城（Java Web 课程实习项目）</p>
        </div>
    </div>

</div>
</body>
</html>
