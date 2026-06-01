package model;

import entity.Student;
import org.apache.poi.ss.usermodel.*;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class ExcelStudentReader {

    // 工具方法：统一获取单元格字符串，兼容数字/文本/空单元格
    private String getCellStr(Cell cell) {
        if (cell == null) return "";
        DataFormatter formatter = new DataFormatter();
        return formatter.formatCellValue(cell);
    }

    // 工具方法：统一获取单元格数字，空/文本返回0
    private double getCellNum(Cell cell) {
        if (cell == null) return 0;
        String val = getCellStr(cell);
        try {
            return Double.parseDouble(val);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public List<Student> readExcel(InputStream inputStream) throws Exception{
        List<Student> studentList = new ArrayList<>();
        Workbook workbook = WorkbookFactory.create(inputStream);
        Sheet sheet = workbook.getSheetAt(0);

        // 跳过表头第0行，从i=1开始读取数据行
        for(int i = 1; i <= sheet.getLastRowNum(); i++){
            Row row = sheet.getRow(i);
            if(row == null) continue;

            try {
                Student stu = new Student();
                // 学号
                Cell cellId = row.getCell(0);
                stu.setId((int) getCellNum(cellId));
                // 姓名
                Cell cellName = row.getCell(1);
                stu.setName(getCellStr(cellName));
                // 性别
                Cell cellSex = row.getCell(2);
                stu.setSex(getCellStr(cellSex));
                // 年龄
                Cell cellAge = row.getCell(3);
                stu.setAge((int) getCellNum(cellAge));
                // 年级
                Cell cellGrade = row.getCell(4);
                stu.setGrade(getCellStr(cellGrade));
                // 分数
                Cell cellScore = row.getCell(5);
                stu.setScore((float) getCellNum(cellScore));

                studentList.add(stu);
            } catch (Exception e) {
                // 单行读取异常不影响其他行，跳过当前行并打印日志
                System.out.println("第" + (i+1) + "行数据读取失败，跳过：" + e.getMessage());
                continue;
            }
        }
        workbook.close();
        System.out.println("Excel总共读取到学生数据：" + studentList.size() + "条");
        return studentList;
    }
}