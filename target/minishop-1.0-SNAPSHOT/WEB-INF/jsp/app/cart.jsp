<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="/WEB-INF/jsp/common/header.jspf" %>
<h1>Your Cart</h1>
<table class="table">
  <thead>
    <tr>
      <th>Product</th>
      <th>Qty</th>
      <th>Total</th>
      <th></th>
    </tr>
  </thead>
  <tbody>
    <c:forEach items="${cart.items}" var="entry">
      <tr>
        <td><c:out value="${entry.value.product.name}" /></td>
        <td><c:out value="${entry.value.quantity}" /></td>
        <td>€<c:out value="${(entry.value.product.priceCents * entry.value.quantity) / 100.0}" /></td>
        <td>
          <form action="${pageContext.request.contextPath}/app/cart/remove" method="post">
            <input type="hidden" name="productId" value="${entry.key}">
            <button type="submit" class="button">Remove</button>
          </form>
        </td>
      </tr>
    </c:forEach>
  </tbody>
</table>
<p><strong>Total:</strong> €<c:out value="${cart.totalCents / 100.0}" /></p>
<%@ include file="/WEB-INF/jsp/common/footer.jspf" %>
