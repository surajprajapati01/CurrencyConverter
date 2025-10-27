<%@page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>


<html>
<head>
    <title>History</title>
    <link rel="stylesheet" href="history.css">
</head>
<body>
<div class="container">
    <h2>Transaction History</h2>
    <a href="${pageContext.request.contextPath}/converter.jsp">Back to Converter</a>
    <table>
      <tr>
        <th>Date</th>
        <th>From</th>
        <th>To</th>
        <th>Amount</th>
        <th>Converted</th>
      </tr>
      <c:forEach var="t" items="${transactions}">
        <tr>
          <td>${t.createdAt}</td>
          <td>${t.fromCurrency}</td>
          <td>${t.toCurrency}</td>
          <td>${t.amount}</td>
          <td>${t.convertedAmount}</td>
        </tr>
      </c:forEach>
    </table>
</div>
</body>
</html>
