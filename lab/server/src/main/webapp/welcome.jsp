<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>经典 JSP 欢迎页</title>
    <style>
        body { font-family: sans-serif; margin: 40px; background: #f0f4ef; }
        .box { background: #fff; padding: 30px; border-radius: 8px; max-width: 480px; }
    </style>
</head>
<body>
<div class="box">
    <h2>校园社团管理系统（JSP + JSTL 版欢迎页）</h2>

    <%-- JSTL 条件判断：未登录提示 --%>
    <c:if test="${empty loginUser}">
        <p>您还未登录，请先回到前端页面登录。</p>
    </c:if>

    <%-- JSTL 输出登录用户信息，并按身份展示不同按钮 --%>
    <c:if test="${not empty loginUser}">
        <p>
            欢迎，<c:out value="${loginUser.realName}"/>
            （<c:out value="${loginUser.username}"/>）
        </p>
        <c:choose>
            <c:when test="${loginUser.role == 'admin'}">
                <p>您的身份：<b>管理员</b>，可以使用社团管理和活动发布功能。</p>
            </c:when>
            <c:otherwise>
                <p>您的身份：<b>普通社团成员</b>，可以浏览活动和报名。</p>
            </c:otherwise>
        </c:choose>
    </c:if>
</div>
</body>
</html>
