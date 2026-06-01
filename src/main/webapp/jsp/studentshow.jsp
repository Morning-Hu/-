<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<html>
<head>
    <meta charset="UTF-8">
    <title>学生详情信息</title>
    <style>
        .detail-box{width: 500px; margin: 50px auto; padding: 20px; border: 1px solid #ccc; border-radius: 8px;}
        .detail-item{margin: 15px 0; font-size: 16px;}
        label{display: inline-block; width: 100px; font-weight: bold;}
        .btn-box{text-align: center; margin-top: 30px;}
        .btn{padding: 10px 30px; background: #0066cc; color: white; border: none; border-radius: 4px; cursor: pointer; text-decoration: none;}
    </style>
</head>
<body>
    <div class="detail-box">
        <h2 style="text-align: center;">学生详情信息</h2>
        <div class="detail-item">
            <label>学号：</label>
            <span>${stu.id}</span>
        </div>
        <div class="detail-item">
            <label>姓名：</label>
            <span>${stu.name}</span>
        </div>
        <div class="detail-item">
            <label>性别：</label>
            <span>${stu.sex}</span>
        </div>
        <div class="detail-item">
            <label>年龄：</label>
            <span>${stu.age}</span>
        </div>
        <div class="detail-item">
            <label>班级：</label>
            <span>${stu.grade}</span>
        </div>
        <div class="detail-item">
            <label>分数：</label>
            <span>${stu.score}</span>
        </div>
        <div class="btn-box">
            <a href="ListStudentServlet.do" class="btn">返回列表</a>
        </div>
    </div>
</body>
</html>