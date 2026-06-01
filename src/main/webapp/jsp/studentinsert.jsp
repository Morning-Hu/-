<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<html>
<head>
    <meta charset="UTF-8">
    <title>新增学生信息</title>
    <style>
        .form-box{width: 500px; margin: 50px auto; padding: 20px; border: 1px solid #ccc; border-radius: 8px;}
        .form-item{margin: 15px 0;}
        label{display: inline-block; width: 100px; text-align: right; margin-right: 10px;}
        input{width: 300px; padding: 8px; border: 1px solid #ccc; border-radius: 4px;}
        .btn-box{text-align: center; margin-top: 30px;}
        .btn{padding: 10px 30px; background: #0066cc; color: white; border: none; border-radius: 4px; cursor: pointer;}
        .btn-back{background: #666; margin-left: 10px;}
    </style>
</head>
<body>
    <div class="form-box">
        <h2 style="text-align: center;">新增学生信息</h2>
        <form action="../Insertservlet.do" method="post">
            <div class="form-item">
                <label>学号：</label>
                <input type="number" name="id" required>
            </div>
            <div class="form-item">
                <label>姓名：</label>
                <input type="text" name="name" required>
            </div>
            <div class="form-item">
                <label>性别：</label>
                <input type="radio" name="sex" value="男" checked> 男
                <input type="radio" name="sex" value="女"> 女
            </div>
            <div class="form-item">
                <label>年龄：</label>
                <input type="number" name="age" required>
            </div>
            <div class="form-item">
                <label>班级：</label>
                <input type="text" name="grade" required>
            </div>
            <div class="form-item">
                <label>分数：</label>
                <input type="number" step="0.5" name="score" required>
            </div>
            <div class="btn-box">
                <button type="submit" class="btn">提交新增</button>
                <button type="button" class="btn btn-back" onclick="history.back()">返回</button>
            </div>
        </form>
    </div>
</body>
</html>