<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<c:set var="active" value="pet"/>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8"/>
    <title>宠物管理 - 宠物商城后台</title>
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

        <div class="a_card">
            <h2>${empty editing ? '新增宠物' : '修改宠物（编号 '}${empty editing ? '' : editing.id}${empty editing ? '' : '）'}</h2>
            <div class="in">
                <c:if test="${not empty error}">
                    <div class="a_err">${error}</div>
                </c:if>
                <form class="a_form" method="post" action="${ctx}/admin/pet" enctype="multipart/form-data">
                    <input type="hidden" name="id" value="${editing.id}">
                    <input type="hidden" name="photo" value="${editing.photo}">
                    <div class="row">
                        <label>所属分类</label>
                        <select name="categoryId">
                            <c:forEach var="cat" items="${categories}">
                                <option value="${cat.categoryId}" ${editing.categoryId == cat.categoryId ? 'selected' : ''}>${cat.name}</option>
                            </c:forEach>
                        </select>
                    </div>
                    <div class="row">
                        <label>宠物名称</label>
                        <input type="text" name="title" value="${editing.title}" placeholder="如：猫·11号">
                    </div>
                    <div class="row">
                        <label>标签</label>
                        <input type="text" name="tag" value="${editing.tag}" placeholder="如：猫">
                    </div>
                    <div class="row wide">
                        <label>商品图片</label>
                        <input type="file" name="photoFile" accept="image/*">
                        <c:if test="${not empty editing.photo}">
                            <img class="thumb" src="${ctx}/petimg/${editing.photo}" alt="当前图片">
                        </c:if>
                    </div>
                    <div class="row">
                        <label>价格</label>
                        <input type="text" name="price" value="${editing.price}" placeholder="如：280.00">
                    </div>
                    <div class="row">
                        <label>库存</label>
                        <input type="text" name="stock" value="${editing.stock}" placeholder="如：15">
                    </div>
                    <div class="row wide">
                        <label>描述</label>
                        <textarea name="descs" placeholder="健康猫，已接种疫苗…">${editing.descs}</textarea>
                    </div>
                    <div class="btns">
                        <button type="submit" class="a_btn">${empty editing ? '新增宠物' : '保存修改'}</button>
                        <c:if test="${not empty editing}">
                            <a class="a_btn plain" href="${ctx}/admin/pet">取消修改</a>
                        </c:if>
                        <span class="a_tip">图片支持 jpg/png/gif 等格式，不超过 5MB；修改时不选文件则沿用原图</span>
                    </div>
                </form>
            </div>
        </div>

        <div class="a_card">
            <h2>宠物列表（共 ${pets.size()} 件）</h2>
            <div class="in" style="padding-bottom:0;">
                <a class="a_btn ${empty categoryId ? '' : 'plain'}" href="${ctx}/admin/pet">全部</a>
                <c:forEach var="cat" items="${categories}">
                    <a class="a_btn ${categoryId == cat.categoryId ? '' : 'plain'}"
                       href="${ctx}/admin/pet?categoryId=${cat.categoryId}">${cat.name}</a>
                </c:forEach>
            </div>
            <table class="a_table">
                <tr>
                    <th width="70">编号</th>
                    <th width="70">图片</th>
                    <th width="150">名称</th>
                    <th width="70">标签</th>
                    <th width="110">价格</th>
                    <th width="70">库存</th>
                    <th class="left">描述</th>
                    <th width="120">操作</th>
                </tr>
                <c:forEach var="pet" items="${pets}">
                    <tr>
                        <td>${pet.id}</td>
                        <td><img src="${ctx}/petimg/${pet.photo}" alt="${pet.title}"></td>
                        <td>${pet.title}</td>
                        <td>${pet.tag}</td>
                        <td>￥<fmt:formatNumber value="${pet.price}" pattern="0.00"/></td>
                        <td>${pet.stock}</td>
                        <td class="left">${pet.descs}</td>
                        <td class="op">
                            <a href="${ctx}/admin/pet?action=edit&amp;id=${pet.id}">编辑</a>
                            <a class="del" href="${ctx}/admin/pet?action=delete&amp;id=${pet.id}"
                               onclick="return confirm('确定删除这只宠物吗？已被订单引用的宠物不能删除。');">删除</a>
                        </td>
                    </tr>
                </c:forEach>
            </table>
        </div>

    </div>
</div>

</body>
</html>
