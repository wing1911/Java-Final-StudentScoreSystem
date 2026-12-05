package model;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * 学生数据管理类，实现增删改查业务逻辑与本地文件持久化
 */
public class StudentManager {
    private List<Student> studentList;
    private static final String DATA_FILE = "students.dat";

    /**
     * 构造方法：初始化集合并从本地文件加载数据
     */
    public StudentManager() {
        studentList = new ArrayList<>();
        loadFromFile();
    }

    /**
     * 添加学生
     * @param student 学生对象
     * @return 添加成功返回true，学号重复返回false
     */
    public boolean addStudent(Student student) {
        for (Student s : studentList) {
            if (s.getId().equals(student.getId())) {
                return false;
            }
        }
        studentList.add(student);
        saveToFile();
        return true;
    }

    /**
     * 根据学号删除学生
     * @param id 学号
     * @return 删除成功返回true，学号不存在返回false
     */
    public boolean deleteStudent(String id) {
        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).getId().equals(id)) {
                studentList.remove(i);
                saveToFile();
                return true;
            }
        }
        return false;
    }

    /**
     * 修改学生信息
     * @param id 原学号
     * @param newStudent 新的学生对象
     * @return 修改成功返回true，学号不存在返回false
     */
    public boolean updateStudent(String id, Student newStudent) {
        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).getId().equals(id)) {
                studentList.set(i, newStudent);
                saveToFile();
                return true;
            }
        }
        return false;
    }

    /**
     * 根据学号查询学生
     * @param id 学号
     * @return 学生对象，未找到返回null
     */
    public Student searchStudent(String id) {
        for (Student s : studentList) {
            if (s.getId().equals(id)) {
                return s;
            }
        }
        return null;
    }

    /**
     * 获取所有学生列表
     * @return 学生集合
     */
    public List<Student> getAllStudents() {
        return studentList;
    }

    /**
     * 将数据序列化保存到本地文件
     */
    private void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(studentList);
        } catch (IOException e) {
            System.err.println("Data save failed: " + e.getMessage());
        }
    }

    /**
     * 从本地文件反序列化加载数据；文件损坏或不存在时初始化空列表
     */
    @SuppressWarnings("unchecked")
    private void loadFromFile() {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            return;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
            studentList = (List<Student>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Data file corrupted, initialized empty list.");
            studentList = new ArrayList<>();
        }
    }
}
