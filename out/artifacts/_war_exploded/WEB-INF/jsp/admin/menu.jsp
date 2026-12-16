<%@ page pageEncoding="UTF-8" %>
<%-- 后台左侧菜单：静态包含，由各页面设置 active 变量决定高亮项。
     被 <%@ include %> 静态包含的片段必须自己声明 pageEncoding，
     否则 Tomcat 按 ISO-8859-1 解码本文件，中文会变成 ç®¡ç†è 这种乱码。
     这里只声明 pageEncoding，不写 contentType，避免和包含它的页面重复。 --%>
<div class="a_side">
    <h3>管理菜单</h3>
    <ul>
        <li class="${active == 'index' ? 'on' : ''}"><a href="${ctx}/admin/index">后台首页</a></li>
        <li class="${active == 'category' ? 'on' : ''}"><a href="${ctx}/admin/category">分类管理</a></li>
        <li class="${active == 'pet' ? 'on' : ''}"><a href="${ctx}/admin/pet">宠物管理</a></li>
        <li class="${active == 'order' ? 'on' : ''}"><a href="${ctx}/admin/order">订单管理</a></li>
        <li><a href="${ctx}/index">返回前台</a></li>
    </ul>
</div>
