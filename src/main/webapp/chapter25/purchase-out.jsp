<%@page contentType="text/html; charset=UTF-8" %>
<%@include file="../header.html" %>
<%@include file="menu.jsp" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<p>購入商品一覧。</p>
<hr>
<table style="border-collapse:separate;border-spacing:10px;">
<c:forEach var="item" items="${carta}">
	<tr>
	<td>商品${item.product.id}</td>
	<td><img src="image/${item.product.id}.jpg" height="96"></td>
	<td>${item.product.name}</td>
	<td>${item.product.price}円</td>
	<td>${item.count}個</td>
	</tr>
</c:forEach>
</table>
<hr>

<p>${name}さん、購入手続きが完了しました</p>
<p>${address}にお届けします</p>

<%@include file="../footer.html" %>
