package control;

import model.ExcelStudentReader;
import model.StudentModel;
import entity.Student;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.annotation.MultipartConfig;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

@MultipartConfig
public class ExcelImportServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private ExcelStudentReader excelReader;
    private StudentModel studentModel;

    @Override
    public void init() throws ServletException {
        excelReader = new ExcelStudentReader();
        studentModel = new StudentModel();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String msg = "";
        // 所有IO操作全部放入try块内部
        try {
            request.setCharacterEncoding("gbk");
            response.setContentType("text/html;charset=gbk");
            // IO读取流代码移到try里面
            InputStream inputStream = request.getPart("excelFile").getInputStream();
            List<Student> stuList = excelReader.readExcel(inputStream);
            if (stuList.isEmpty()) {
                msg = "Excel文件内无学生数据！";
            } else {
                int count = studentModel.batchInsert(stuList);
                msg = "导入成功！新增" + count + "条学生数据";
            }
        } catch (IOException e) {
            // 捕获IO相关异常
            e.printStackTrace();
            msg = "文件读取异常：" + e.getMessage();
        } catch (Exception e) {
            // 捕获其余所有业务异常
            e.printStackTrace();
            msg = "导入失败：" + e.getMessage();
        }
        request.setAttribute("msg", msg);
        try {
            request.getRequestDispatcher("/jsp/excelImport.jsp").forward(request, response);
        } catch (ServletException e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doPost(request, response);
    }
}