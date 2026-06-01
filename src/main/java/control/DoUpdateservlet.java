package control;

import entity.Student;
import model.StudentModel;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class DoUpdateservlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String sex = request.getParameter("sex");
        int age = Integer.parseInt(request.getParameter("age"));
        String grade = request.getParameter("grade");
        float score = Float.parseFloat(request.getParameter("score"));

        Student stu = new Student();
        stu.setId(id);
        stu.setName(name);
        stu.setSex(sex);
        stu.setAge(age);
        stu.setGrade(grade);
        stu.setScore(score);

        StudentModel model = new StudentModel();
        int result = model.updateStudent(stu);

        if (result > 0) {
            response.sendRedirect("ListStudentServlet.do");
        } else {
            request.setAttribute("errorMsg", "修改学生信息失败！");
            request.getRequestDispatcher("/jsp/error.jsp").forward(request, response);
        }
    }

    // 新增doGet方法，转发到doPost，兼容GET访问
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doPost(request, response);
    }
}