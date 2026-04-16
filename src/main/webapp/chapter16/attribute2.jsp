<%@page contentType="text/html; charset=UTF-8" %>
<%@include file="../header.html" %>

<%@page import="bean.Product, java.util.List" %>

<!-- 下記の@SuppressWarningsはEclipseの警告を消すための記述です。 -->
<%
@SuppressWarnings("unchecked")
List<Product> list=(List<Product>)request.getAttribute("list");
%>
<%--Javaの拡張for文を使って、リストの中身を一行ずつ取り出す --%>
<% for (Product p : list) { %>
	<p><%=p.getId() %>：<%=p.getName() %>：<%=p.getPrice() %></p>
<% } %>

<%@include file="../footer.html" %>
