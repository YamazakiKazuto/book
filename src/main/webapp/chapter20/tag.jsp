<%@page contentType="text/html; charset=UTF-8" %>
<%@include file="../header.html" %>
<%--アクションタグを使ってproductビーンを取得 --%>
<jsp:useBean id="product" class="bean.Product" scope="request" />

<p>
<%--getPropatyを使って --%>
<jsp:getProperty name="product" property="id" />：
<jsp:getProperty name="product" property="name" />：
<jsp:getProperty name="product" property="price" />
</p>

<%@include file="../footer.html" %>
