package com.itheima.bean;

public class Student {
    private String stuname;
    private int stuage;
    private int stuscore;

    public Student() {
    }

    public Student(String stuname, int stuage, int stuscore) {
        this.stuname = stuname;
        this.stuage = stuage;
        this.stuscore = stuscore;
    }

    public String getStuname() {
        return stuname;
    }

    public void setStuname(String stuname) {
        this.stuname = stuname;
    }

    public int getStuage() {
        return stuage;
    }

    public void setStuage(int stuage) {
        this.stuage = stuage;
    }

    public int getStuscore() {
        return stuscore;
    }

    public void setStuscore(int stuscore) {
        this.stuscore = stuscore;
    }
}
