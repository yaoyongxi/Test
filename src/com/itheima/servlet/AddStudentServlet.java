package com.itheima.servlet;

import com.itheima.bean.Student;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
@WebServlet("/AddStudentServlet")
public class AddStudentServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        this.doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取表单中的数据
        String stuname = req.getParameter("stuname");
        String stuage = req.getParameter("stuage");
        String stuscore = req.getParameter("stuscore");
        //将获取到的数据封装成Student对象（注意将字符串类型转成整型）
        Student stu = new Student();
        stu.setStuname(stuname);
        stu.setStuage(Integer.parseInt(stuage));
        stu.setStuscore(Integer.parseInt(stuscore));
        //将Student对象中的数据保存到d:\\stu.txt文件中
        //采用字符输出流保存到文件中（"D:\\java_wenjian\\StudentPorject\\Student.txt"：要写入的文件地址；true：在文件中可以续写）
        BufferedWriter bw = new BufferedWriter(new FileWriter("D:\\java_wenjian\\StudentPorject\\Student.txt",true));
        bw.write(stuname+","+stuage+","+stuscore);
        bw.newLine();
        bw.close();
        //响应客户端浏览器
        PrintWriter pw = resp.getWriter();
        pw.println("添加成功。2秒后自动跳转首页...");
        //跳转页面（一旦关闭输出流（pw.close()），就不能再修改响应头或写入响应体，浏览器必须收到完整的响应头后，才会解析并执行跳转。close()要放在最后关闭）
        resp.setHeader("Refresh","2;URL=/StudentPorject/index.html");
        pw.close();
    }
}
