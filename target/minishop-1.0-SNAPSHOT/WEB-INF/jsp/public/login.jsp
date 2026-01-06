<%@ include file="/WEB-INF/jsp/common/header.jspf" %>
<h1>Login</h1>
<% if (request.getAttribute("error") != null) { %>
  <p><strong><%= request.getAttribute("error") %></strong></p>
<% } %>
<form action="${pageContext.request.contextPath}/login" method="post">
  <div>
    <label for="email">Email</label>
    <input type="email" id="email" name="email" required>
  </div>
  <div>
    <label for="password">Password</label>
    <input type="password" id="password" name="password" required>
  </div>
  <button type="submit" class="button">Sign In</button>
</form>
<%@ include file="/WEB-INF/jsp/common/footer.jspf" %>
