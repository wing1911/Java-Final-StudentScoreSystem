package model;

import java.io.Serializable;

/**
 * 学生实体类，封装学生基本信息与成绩，实现序列化接口用于本地持久化
 */
public class Student implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;       // 学号
    private String name;     // 姓名
    private double mathScore;    // 数学成绩
    private double englishScore; // 英语成绩
    private double javaScore;    // Java成绩

    /**
     * 构造方法
     * @param id 学号
     * @param name 姓名
     * @param mathScore 数学成绩
     * @param englishScore 英语成绩
     * @param javaScore Java成绩
     */
    public Student(String id, String name, double mathScore, double englishScore, double javaScore) {
        this.id = id;
        this.name = name;
        this.mathScore = mathScore;
        this.englishScore = englishScore;
        this.javaScore = javaScore;
    }

    // Getter & Setter
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getMathScore() { return mathScore; }
    public void setMathScore(double mathScore) { this.mathScore = mathScore; }
    public double getEnglishScore() { return englishScore; }
    public void setEnglishScore(double englishScore) { this.englishScore = englishScore; }
    public double getJavaScore() { return javaScore; }
    public void setJavaScore(double javaScore) { this.javaScore = javaScore; }

    /**
     * 计算三门课程平均分
     * @return 平均分
     */
    public double getAverage() {
        return (mathScore + englishScore + javaScore) / 3.0;
    }
}
