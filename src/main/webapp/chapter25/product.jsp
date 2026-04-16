<%@page contentType="text/html; charset=UTF-8" %>
<%@taglib prefix="c" uri="jakarta.tags.core" %>
<%@include file="../header.html" %>
<%@include file="menu.jsp" %>

<p>検索キーワードを入力してください。</p>
<form action="Product.action" method="post">
<input type="text" name="keyword">
<input type="submit" value="検索">
</form>
<p>検索する値段範囲を入力してください。</p>
<form action="Product.action" method="post">
<input type="text" name="price1">～
<input type="text" name="price2">
<input type="submit" value="検索">
</form>

<br><br>
<form action="CartAdd.action" method="post">

<p>注文商品を選択し、送信ボタンを押してください（複数可）
<p><input type="submit" value="注文を送信"></p>
<hr>
<table style="border-collapse:separate;border-spacing:10px;">
<c:forEach var="product" items="${list}">
	<tr>
	<td>商品${product.id}</td>
	<td><img src="image/${product.id}.jpg" height="64"></td>
	<td>${product.name}</td>
	<td><input type="text" name="much[]" value=1>　個</td>
	<td>${product.price}円</td>
	<td>
		<%--　複数選択するためcheckboxを用いリストの変数を宣言？する --%>
        	<input type="checkbox" name="ids[]" value="${product.id}">
		</form>
    	</td>
	</tr>
</c:forEach>
</table>

<%@include file="../footer.html" %>
