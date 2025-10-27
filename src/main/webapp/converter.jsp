<%@page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<head>
    <title>Converter</title>
    <link rel="stylesheet" href="converter.css">
</head>
<body>
<div class="container">
    <h2>Currency Converter</h2>

    <c:if test="${not empty sessionScope.user}">
      <div class="welcome-bar">
        Welcome, ${sessionScope.user.username}
        |
        <a href="${pageContext.request.contextPath}/history.jsp">History</a>
        |
        <a href="${pageContext.request.contextPath}/logout.jsp">Logout</a>
      </div>
    </c:if>

    <form action="${pageContext.request.contextPath}/convert" method="post">
      <label>Amount:</label>
      <input type="number" step="0.01" name="amount" value="${amount}"/>

      <label>From:</label>
      <select name="fromCurrency">
        <c:forEach var="c" items="${currencies}">
          <option value="${c.code}" ${c.code==from ? 'selected' : ''}>${c.code} - ${c.name}</option>
        </c:forEach>
      </select>

      <label>To:</label>
      <select name="toCurrency">
        <c:forEach var="c" items="${currencies}">
          <option value="${c.code}" ${c.code==to ? 'selected' : ''}>${c.code} - ${c.name}</option>
        </c:forEach>
      </select>

      <button type="submit">Convert</button>
    </form>

    <c:if test="${not empty convertedAmount}">
      <h3>Result: ${amount} ${from} = ${convertedAmount} ${to}</h3>
    </c:if>
</div>
</body>
</html>
