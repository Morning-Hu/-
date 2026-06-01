package control;

import entity.Student;
import model.StudentModel;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class Updateservlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        int id = Integer.parseInt(request.getParameter("id"));
        StudentModel model = new StudentModel();
        Student stu = model.findById(id);
        request.setAttribute("stu", stu);
        // 转发到编辑页面
        request.getRequestDispatcher("/jsp/studentupdate.jsp").forward(request, response);
    }
}