package model;

import dbutil.Dbconn;
import entity.Student;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class StudentModel {
    private Dbconn db = new Dbconn();

    //===================== 核心CRUD方法 =====================
    // 1. 查询全部学生（列表页专用，已正常运行）
    public List<Student> findAll() {
        List<Student> stuList = new ArrayList<>();
        String sql = "SELECT id,name,sex,age,grade,score FROM student";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = db.getConnection();
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                Student stu = new Student();
                stu.setId(rs.getInt("id"));
                stu.setName(rs.getString("name"));
                stu.setSex(rs.getString("sex"));
                stu.setAge(rs.getInt("age"));
                stu.setGrade(rs.getString("grade"));
                stu.setScore(rs.getFloat("score"));
                stuList.add(stu);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            db.close(rs, pstmt, conn);
        }
        return stuList;
    }

    // 2. 根据学号查询单个学生（详情/修改页专用）
    public Student findById(int sid) {
        Student stu = null;
        String sql = "SELECT id,name,sex,age,grade,score FROM student WHERE id=?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = db.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, sid);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                stu = new Student();
                stu.setId(rs.getInt("id"));
                stu.setName(rs.getString("name"));
                stu.setSex(rs.getString("sex"));
                stu.setAge(rs.getInt("age"));
                stu.setGrade(rs.getString("grade"));
                stu.setScore(rs.getFloat("score"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            db.close(rs, pstmt, conn);
        }
        return stu;
    }

    // 3. 新增学生（新增功能专用）
    public int addStudent(Student stu) {
        int rows = 0;
        String sql = "INSERT INTO student(id,name,sex,age,grade,score) VALUES(?,?,?,?,?,?)";
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = db.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, stu.getId());
            pstmt.setString(2, stu.getName());
            pstmt.setString(3, stu.getSex());
            pstmt.setInt(4, stu.getAge());
            pstmt.setString(5, stu.getGrade());
            pstmt.setFloat(6, stu.getScore());
            rows = pstmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            db.close(null, pstmt, conn);
        }
        return rows;
    }

    // 4. 修改学生信息（修改功能专用）
    public int updateStudent(Student stu) {
        int rows = 0;
        String sql = "UPDATE student SET name=?,sex=?,age=?,grade=?,score=? WHERE id=?";
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = db.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, stu.getName());
            pstmt.setString(2, stu.getSex());
            pstmt.setInt(3, stu.getAge());
            pstmt.setString(4, stu.getGrade());
            pstmt.setFloat(5, stu.getScore());
            pstmt.setInt(6, stu.getId());
            rows = pstmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            db.close(null, pstmt, conn);
        }
        return rows;
    }

    // 5. 删除学生（删除功能专用）
    public int deleteStudent(int sid) {
        int rows = 0;
        String sql = "DELETE FROM student WHERE id=?";
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = db.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, sid);
            rows = pstmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            db.close(null, pstmt, conn);
        }
        return rows;
    }
 // Excel批量导入专用批量插入方法
    public int batchInsert(List<Student> stuList) {
        int successCount = 0;
        String insertSql = "INSERT INTO student(id,name,sex,age,grade,score) VALUES(?,?,?,?,?,?)";
        Connection conn = db.getConnection();
        PreparedStatement pstmt = null;
        try {
            pstmt = conn.prepareStatement(insertSql);
            for (Student stu : stuList) {
                pstmt.setInt(1, stu.getId());
                pstmt.setString(2, stu.getName());
                pstmt.setString(3, stu.getSex());
                pstmt.setInt(4, stu.getAge());
                pstmt.setString(5, stu.getGrade());
                pstmt.setFloat(6, stu.getScore());
                pstmt.addBatch();
            }
            int[] batchResult = pstmt.executeBatch();
            for (int state : batchResult) {
                if (state > 0) {
                    successCount++;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            db.close(null, pstmt, conn);
        }
        return successCount;
    }

    //===================== 兼容旧Servlet的重载方法（避免编译报错） =====================
    public Student load(int sid) { return findById(sid); }
    public int delete(int sid) { return deleteStudent(sid); }
    public int insert(int id, String name, String sex, int age, String grade, float score) {
        Student stu = new Student();
        stu.setId(id);
        stu.setName(name);
        stu.setSex(sex);
        stu.setAge(age);
        stu.setGrade(grade);
        stu.setScore(score);
        return addStudent(stu);
    }
    public int update(int id, String name, String sex, int age, String grade, float score) {
        Student stu = new Student();
        stu.setId(id);
        stu.setName(name);
        stu.setSex(sex);
        stu.setAge(age);
        stu.setGrade(grade);
        stu.setScore(score);
        return updateStudent(stu);
    }
}