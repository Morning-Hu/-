package control;

import model.StudentModel;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class Deleteservlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 1. 设置编码
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        // 2. 接收要删除的学生学号
        int id = Integer.parseInt(request.getParameter("id"));

        // 3. 调用Model执行删除
        StudentModel model = new StudentModel();
        int result = model.deleteStudent(id);

        // 4. 删除后跳回列表页
        response.sendRedirect("ListStudentServlet.do");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}