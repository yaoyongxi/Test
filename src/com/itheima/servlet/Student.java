package com.itheima.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
@WebServlet("/Student")
public class Student extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取表单数据
        String stuname = req.getParameter("stuname");
        String stuage = req.getParameter("stuage");
        String stuscore = req.getParameter("stuscore");
        //采用字符输出流保存到文件中
        BufferedWriter bw = new BufferedWriter(new FileWriter("D:\\java_wenjian\\StudentPorject\\Student.txt", true));
        bw.write(stuname+","+stuage+","+stuscore);
        bw.newLine();
        bw.close();

        //响应客户端浏览器
        PrintWriter pw = resp.getWriter();
        pw.println("添加成功。2秒后自动跳转首页...");
        pw.close();
        //跳转页面
        resp.sendRedirect("http://localhost:8080/StudentPorject/web/index");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
}
