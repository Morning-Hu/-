package control;

import entity.Student;
import model.StudentModel;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class ShowStudentServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 1. 设置编码
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        // 2. 接收学生学号
        int id = Integer.parseInt(request.getParameter("id"));

        // 3. 查询学生详情
        StudentModel model = new StudentModel();
        Student stu = model.findById(id);

        // 4. 转发到详情页
        request.setAttribute("stu", stu);
        request.getRequestDispatcher("/jsp/studentshow.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}