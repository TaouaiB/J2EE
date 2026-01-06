<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="/WEB-INF/jsp/common/header.jspf" %>
<h1>Products</h1>
<table class="table">
  <thead>
    <tr>
      <th>Name</th>
      <th>Price</th>
      <th></th>
    </tr>
  </thead>
  <tbody>
    <c:forEach items="${products}" var="product">
      <tr>
        <td><c:out value="${product.name}" /></td>
        <td>€<c:out value="${product.priceCents / 100.0}" /></td>
        <td><a class="button" href="${pageContext.request.contextPath}/product?id=${product.id}">View</a></td>
      </tr>
    </c:forEach>
  </tbody>
</table>
<%@ include file="/WEB-INF/jsp/common/footer.jspf" %>
