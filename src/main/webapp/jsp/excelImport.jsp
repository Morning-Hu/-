<%@ page language="java" pageEncoding="gbk"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="gbk">
<title>Excel批量导入学生</title>
</head>
<body>
    <center>
        <h2>上传Excel批量导入学生信息</h2>
        <!-- 绝对路径写法，彻底解决404 -->
        <form action="/studentmanager/ExcelImportServlet.do" method="post" enctype="multipart/form-data">
            <p>选择Excel文件：<input type="file" name="excelFile" accept=".xls,.xlsx"/></p>
            <p><input type="submit" value="开始导入"></p>
        </form>
        <p style="color:red">${msg}</p>
        <!-- 绝对路径返回链接 -->
        <p><a href="/studentmanager/ListStudentServlet.do">返回学生列表</a></p>
    </center>
</body>
</html>