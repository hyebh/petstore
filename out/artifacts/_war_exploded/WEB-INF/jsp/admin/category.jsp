<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<c:set var="active" value="category"/>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8"/>
    <title>分类管理 - 宠物商城后台</title>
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
            <h2>${empty editing ? '新增分类' : '修改分类（编号 '}${empty editing ? '' : editing.categoryId}${empty editing ? '' : '）'}</h2>
            <div class="in">
                <c:if test="${not empty error}">
                    <div class="a_err">${error}</div>
                </c:if>
                <form class="a_form" method="post" action="${ctx}/admin/category">
                    <input type="hidden" name="categoryId" value="${editing.categoryId}">
                    <div class="row">
                        <label>分类名称</label>
                        <input type="text" name="name" value="${editing.name}" placeholder="如：猫">
                    </div>
                    <div class="row">
                        <label>分类描述</label>
                        <input type="text" name="description" value="${editing.description}" placeholder="如：猫咪专区">
                    </div>
                    <div class="btns">
                        <button type="submit" class="a_btn">${empty editing ? '新增分类' : '保存修改'}</button>
                        <c:if test="${not empty editing}">
                            <a class="a_btn plain" href="${ctx}/admin/category">取消修改</a>
                        </c:if>
                    </div>
                </form>
            </div>
        </div>

        <div class="a_card">
            <h2>分类列表（共 ${categories.size()} 个）</h2>
            <table class="a_table">
                <tr>
                    <th width="100">分类编号</th>
                    <th width="180">分类名称</th>
                    <th class="left">分类描述</th>
                    <th width="160">操作</th>
                </tr>
                <c:forEach var="cat" items="${categories}">
                    <tr>
                        <td>${cat.categoryId}</td>
                        <td>${cat.name}</td>
                        <td class="left">${cat.description}</td>
                        <td class="op">
                            <a href="${ctx}/admin/category?action=edit&amp;id=${cat.categoryId}">编辑</a>
                            <a class="del" href="${ctx}/admin/category?action=delete&amp;id=${cat.categoryId}"
                               onclick="return confirm('确定删除该分类吗？分类下还有宠物时无法删除。');">删除</a>
                        </td>
                    </tr>
                </c:forEach>
            </table>
        </div>

    </div>
</div>

</body>
</html>
