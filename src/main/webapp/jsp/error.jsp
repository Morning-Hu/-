<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<html>
<head>
    <meta charset="UTF-8">
    <title>操作错误</title>
    <style>
        .error-box{width: 500px; margin: 100px auto; text-align: center;}
        .error-msg{color: red; font-size: 18px; margin: 20px 0;}
        .btn{padding: 10px 30px; background: #0066cc; color: white; border: none; border-radius: 4px; cursor: pointer; text-decoration: none;}
    </style>
</head>
<body>
    <div class="error-box">
        <h2>操作失败</h2>
        <div class="error-msg">${errorMsg}</div>
        <a href="ListStudentServlet.do" class="btn">返回列表</a>
    </div>
</body>
</html>