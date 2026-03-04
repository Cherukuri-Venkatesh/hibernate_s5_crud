<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Retrieve data using hibernate framework</title>
</head>
<body>
 <h1>Employee Details are :</h1>
 <h1>Retrive Data</h1>
 <%@page import="java.util.*" %>
 <%@page import="com.model.*"%>
 <% @SuppressWarnings("unchecked") List <Employee> list = (List<Employee>) request.getAttribute("slist"); %>
 <table border="1">
  <tr>
   <th>Employee Id</th>
   <th>Employee Name</th>
   <th>Employee salary</th>
  </tr>
  <%for(Employee e:list) {%>
  <tr>
   <td><%=e.getEid() %></td>
   <td><%=e.getEname() %></td>
   <td><%=e.getEsal() %></td>
  </tr>
  <%} %>
 </table>

</body>
</html>