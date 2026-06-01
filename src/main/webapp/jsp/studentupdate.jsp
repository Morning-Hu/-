<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<html>
<head>
    <meta charset="UTF-8">
    <title>编辑学生信息</title>
    <style>
        .box{width:600px;margin:50px auto;border:1px solid #ccc;padding:30px;border-radius:8px;}
        h2{text-align:center;}
        .item{margin:16px 0;font-size:18px;}
        label{display:inline-block;width:80px;}
        input{padding:6px;width:300px;font-size:16px;}
        .btn{display:block;margin:30px auto;padding:12px 40px;background:#0066cc;color:white;border:none;border-radius:6px;font-size:18px;cursor:pointer;}
    </style>
</head>
<body>
<div class="box">
    <h2>编辑学生信息</h2>

    <form action="/studentmanager/DoUpdateservlet.do" method="post">
        <input type="hidden" name="id" value="${stu.id}">

        <div class="item">
            <label>学号：</label>
            <input type="number" value="${stu.id}" disabled>
        </div>
        <div class="item">
            <label>姓名：</label>
            <input type="text" name="name" value="${stu.name}" required>
        </div>
        <div class="item">
            <label>性别：</label>
            <input type="radio" name="sex" value="男" ${stu.sex == '男' ? 'checked' : ''}>男
            <input type="radio" name="sex" value="女" ${stu.sex == '女' ? 'checked' : ''}>女
        </div>
        <div class="item">
            <label>年龄：</label>
            <input type="number" name="age" value="${stu.age}" required>
        </div>
        <div class="item">
            <label>班级：</label>
            <input type="text" name="grade" value="${stu.grade}" required>
        </div>
        <div class="item">
            <label>分数：</label>
            <input type="number" step="0.5" name="score" value="${stu.score}" required>
        </div>

        <button class="btn" type="submit">保存修改</button>
    </form>
</div>
</body>
</html>