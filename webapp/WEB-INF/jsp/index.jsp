<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<c:set var="active" value="home"/>
<!DOCTYPE html>
<html>
<head>
    <title>宠物商城 - 宠物猫 宠物狗 鸟类 水族</title>
    <meta charset="utf-8"/>
    <link rel="stylesheet" href="${ctx}/css/home.css">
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
                        <input type="text" name="keyword" class="search" value="请输入关键字">
                    </div>
                    <input type="submit" class="search_btn" value="搜 索">
                </form>
            </div>
            <div class="s_search">热门搜索：
                <a href="${ctx}/list?keyword=猫">猫咪</a>
                <a href="${ctx}/list?keyword=狗">狗狗</a>
                <a href="${ctx}/list?keyword=鸟">鸟类</a>
                <a href="${ctx}/list?keyword=鱼">水族</a>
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
                <li class="current"><p><a href="${ctx}/index">首页</a></p></li>
                <li><p><a href="${ctx}/list">全部宠物</a></p></li>
                <c:forEach var="cat" items="${categories}">
                    <li class="menu_list"><p><a href="${ctx}/list?categoryId=${cat.categoryId}">${cat.name}<em></em></a></p></li>
                </c:forEach>
                <li class="menu_list_r"><p><a href="${ctx}/list">宠物商城</a></p></li>
            </ul>
            <div class="wap"><a href="#">手机版</a></div>
        </div>
    </div>

    <%-- ===== 全宽轮播 ===== --%>
    <div id="content">
        <div id="banner">
            <div class="banner_body">
                <div class="banner_list b1">
                    <dl>
                        <dt>布偶 · 英短 · 暹罗<br>把一份温柔带回家</dt>
                        <dd>正规猫舍合作 · 健康检测齐全 · 全场包邮</dd>
                        <dd><a class="bl_btn" href="${ctx}/list?categoryId=${categories[0].categoryId}">立即选购</a></dd>
                    </dl>
                    <a class="b_img" href="${ctx}/detail?id=${bannerMap['cat2.jpg']}">
                        <img src="${ctx}/petimg/cat2.jpg" alt="猫咪专场">
                    </a>
                </div>
                <div class="banner_list b2">
                    <dl>
                        <dt>金毛 · 柯基 · 哈士奇<br>忠实的伙伴在等你</dt>
                        <dd>疫苗齐全 · 附赠新手饲养指南</dd>
                        <dd><a class="bl_btn" href="${ctx}/list?categoryId=${categories[1].categoryId}">立即选购</a></dd>
                    </dl>
                    <a class="b_img" href="${ctx}/detail?id=${bannerMap['dog2.jpg']}">
                        <img src="${ctx}/petimg/dog2.jpg" alt="狗狗专区">
                    </a>
                </div>
                <div class="banner_list b3">
                    <dl>
                        <dt>斗鱼 · 金鱼 · 草金<br>给桌面添一点灵动</dt>
                        <dd>专业打包发货 · 存活率保障</dd>
                        <dd><a class="bl_btn" href="${ctx}/list?categoryId=${categories[3].categoryId}">立即选购</a></dd>
                    </dl>
                    <a class="b_img" href="${ctx}/detail?id=${bannerMap['fish2.jpg']}">
                        <img src="${ctx}/petimg/fish2.jpg" alt="水族新宠">
                    </a>
                </div>
            </div>
            <div class="banner_num"><span class="current">1</span><span>2</span><span>3</span></div>
        </div>

        <%-- ===== 楼层 ===== --%>
        <div class="body_auto">
            <c:forEach var="cat" items="${categories}">
                <c:set var="pets" value="${hotMap[cat.categoryId]}"/>
                <div class="dog mt20">

                    <div class="dog_tit">
                        <c:if test="${not empty pets}">
                            <img class="ft_ico" src="${ctx}/petimg/${pets[0].photo}" alt="${cat.name}">
                        </c:if>
                        <h2>${cat.name}</h2>
                    </div>

                    <div class="dog_body">
                        <div class="dog_top">

                                <%-- 左：360×360 轮播 --%>
                            <div class="dog_left left">
                                <div class="dog_banner">
                                    <c:forEach var="pet" items="${pets}" varStatus="ps">
                                        <c:if test="${ps.index < 3}">
                                            <a href="${ctx}/detail?id=${pet.id}">
                                                <img src="${ctx}/petimg/${pet.photo}" alt="${pet.title}">
                                            </a>
                                        </c:if>
                                    </c:forEach>
                                    <div class="dog_num"><span class="on"></span><span></span><span></span></div>
                                </div>
                            </div>

                                <%-- 右：上 4 个商品 + 下 3 个分类 --%>
                            <div class="dog_rig left">
                                <div class="dog_r_t">
                                    <div class="dog_r_t_t">
                                        <a href="${ctx}/list?categoryId=${cat.categoryId}">${cat.name}热门宠物 »</a>
                                    </div>
                                    <div class="dog_r_t_c">
                                        <div class="dog_r_t_c_body">
                                            <c:forEach var="pet" items="${pets}">
                                                <a href="${ctx}/detail?id=${pet.id}">
                                                    <dl>
                                                        <dt><img src="${ctx}/petimg/${pet.photo}" alt="${pet.title}"></dt>
                                                        <dd class="name">${pet.title}</dd>
                                                        <dd>￥<fmt:formatNumber value="${pet.price}" pattern="0.00"/></dd>
                                                    </dl>
                                                </a>
                                            </c:forEach>
                                        </div>
                                    </div>
                                </div>
                                <div class="dog_r_b">
                                    <div class="dog_r_t_t">
                                        <a href="${ctx}/list?categoryId=${cat.categoryId}">${cat.name}·品种导航 »</a>
                                    </div>
                                    <div class="dog_r_b_c">
                                        <div class="dog_r_b_c_body">
                                            <c:forEach var="breed" items="${breedMap[cat.categoryId]}">
                                                <a href="${ctx}/detail?id=${breed.pet.id}">
                                                    <dl>
                                                        <dt><img src="${ctx}/petimg/${breed.pet.photo}" alt="${breed.name}"></dt>
                                                        <dd class="name">${breed.name}</dd>
                                                        <dd>￥<fmt:formatNumber value="${breed.pet.price}" pattern="0.00"/> 起</dd>
                                                    </dl>
                                                </a>
                                            </c:forEach>
                                        </div>
                                    </div>
                                </div>
                            </div>

                        </div>
                    </div>
                </div>
            </c:forEach>
        </div>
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

    <div class="rightside"><a href="#top">顶部</a></div>

</div>
<script src="${ctx}/js/home.js"></script>
</body>
</html>
