<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <meta charset="UTF-8">
    <title>学生列表</title>
    <style>
        table{border-collapse: collapse;width: 90%;margin: 20px auto;}
        th,td{border:1px solid #666;padding:8px;text-align:center;}
        th{background:#eef}
        a{margin:0 5px;text-decoration:none;color:#0066cc}
        .btn-box{text-align:center;margin:15px 0;}
        .btn{
            display:inline-block;
            padding:6px 14px;
            border:1px solid #0066cc;
            border-radius:4px;
            margin:0 8px;
        }
        .btn-green{
            border-color:#28a745;
            color:#28a745;
        }
    </style>
</head>
<body>
<h2 style="text-align:center">学生信息列表</h2>

<!-- 新增按钮区域：单个新增 + Excel批量导入 -->
<div class="btn-box">
    <a href="jsp/studentinsert.jsp" class="btn">新增学生</a>
    <a href="jsp/excelImport.jsp" class="btn btn-green">Excel批量导入学生</a>
</div>

<table>
    <tr>
        <th>学号</th>
        <th>姓名</th>
        <th>性别</th>
        <th>年龄</th>
        <th>班级</th>
        <th>分数</th>
        <th>操作</th>
    </tr>
    <c:forEach items="${students}" var="stu">
        <tr>
            <td>${stu.id}</td>
            <td>${stu.name}</td>
            <td>${stu.sex}</td>
            <td>${stu.age}</td>
            <td>${stu.grade}</td>
            <td>${stu.score}</td>
            <td>
                <a href="Updateservlet.do?id=${stu.id}">编辑</a>
                <a href="Deleteservlet.do?id=${stu.id}" onclick="return confirm('确定删除该学生？')">删除</a>
            </td>
        </tr>
    </c:forEach>
</table>

<c:if test="${empty students}">
    <h3 style="text-align:center;color:red">暂无学生数据</h3>
</c:if>
</body>
</html>