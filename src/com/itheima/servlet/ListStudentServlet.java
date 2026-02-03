package com.itheima.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import com.itheima.bean.Student;
@WebServlet("/ListStudentServlet")
public class ListStudentServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        this.doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //创建字符输入流对象，关联读取的文件
        BufferedReader br = new BufferedReader(new FileReader("D:\\java_wenjian\\StudentPorject\\Student.txt"));
        //创建集合对象，用于保存Student对象
        ArrayList<Student> list = new ArrayList<>();
        //循环读取文件中的数据，将数据封装到Student对象中，再把多个学生对象添加到集合中
        String line;
        while ((line = br.readLine())!=null){
            Student stu = new Student();
            String[] arr = line.split(",");
            stu.setStuname(arr[0]);
            stu.setStuage(Integer.parseInt(arr[1]));
            stu.setStuscore(Integer.parseInt(arr[2]));
            list.add(stu);
        }
        //遍历集合，将数据响应给浏览器
        PrintWriter pw = resp.getWriter();
        for (Student s : list) {
            pw.write("学生姓名："+s.getStuname()+",学生年龄："+s.getStuage()+",学生成绩："+s.getStuscore());
            pw.write("<br>");
        }
        pw.close();
    }
}
