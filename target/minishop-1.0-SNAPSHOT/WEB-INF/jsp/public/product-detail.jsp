<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="/WEB-INF/jsp/common/header.jspf" %>
<h1><c:out value="${product.name}" /></h1>
<p><c:out value="${product.description}" /></p>
<p><strong>Price:</strong> €<c:out value="${product.priceCents / 100.0}" /></p>

<div id="cart-actions">
  <div id="cart-logged-in" style="display: none;">
    <form action="${pageContext.request.contextPath}/app/cart/add" method="post">
      <input type="hidden" name="productId" value="${product.id}">
      <input type="hidden" name="qty" value="1">
      <button type="submit" class="button">Add to Cart</button>
    </form>
  </div>
  <div id="cart-guest" style="display: none;">
    <button type="button" class="button" onclick="addToLocalCart(${product.id}, 1)">Add to Cart</button>
  </div>
</div>

<script>
  if (window.isLoggedIn) {
    document.getElementById("cart-logged-in").style.display = "block";
  } else {
    document.getElementById("cart-guest").style.display = "block";
  }
</script>
<%@ include file="/WEB-INF/jsp/common/footer.jspf" %>
