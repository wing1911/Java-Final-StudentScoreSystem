package view;

import model.Student;
import model.StudentManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * 学生成绩管理系统主界面，基于Swing实现
 */
public class StudentScoreUI extends JFrame {
    private final StudentManager manager;
    private JTextField idField, nameField, mathField, englishField, javaField;
    private DefaultTableModel tableModel;
    private JTable table;

    private static final String[] COLUMN_NAMES = {"Student ID", "Name", "Math", "English", "Java", "Average"};

    /**
     * 构造方法：初始化业务逻辑与界面
     */
    public StudentScoreUI() {
        manager = new StudentManager();
        initUI();
        refreshTable();
    }

    /**
     * 初始化界面组件与布局
     */
    private void initUI() {
        setTitle("Student Score Management System");
        setSize(850, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // 窗口居中
        setLayout(new BorderLayout(10, 10));

        // 顶部输入面板
        JPanel inputPanel = buildInputPanel();
        add(inputPanel, BorderLayout.NORTH);

        // 中部数据表格
        JScrollPane tablePanel = buildTablePanel();
        add(tablePanel, BorderLayout.CENTER);

        // 底部按钮面板
        JPanel buttonPanel = buildButtonPanel();
        add(buttonPanel, BorderLayout.SOUTH);

        // 表格选中事件：点击行自动填充表单
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                fillFieldsFromRow(table.getSelectedRow());
            }
        });
    }

    /**
     * 构建输入面板
     */
    private JPanel buildInputPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 6, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 10, 15));

        panel.add(new JLabel("Student ID:"));
        idField = new JTextField();
        panel.add(idField);

        panel.add(new JLabel("Name:"));
        nameField = new JTextField();
        panel.add(nameField);

        panel.add(new JLabel("Math Score:"));
        mathField = new JTextField();
        panel.add(mathField);

        panel.add(new JLabel("English Score:"));
        englishField = new JTextField();
        panel.add(englishField);

        panel.add(new JLabel("Java Score:"));
        javaField = new JTextField();
        panel.add(javaField);

        return panel;
    }

    /**
     * 构建表格面板
     */
    private JScrollPane buildTablePanel() {
        tableModel = new DefaultTableModel(COLUMN_NAMES, 0) {
            // 表格单元格不可直接编辑，通过表单修改
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setRowHeight(28);
        table.getTableHeader().setReorderingAllowed(false);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 15));
        return scrollPane;
    }

    /**
     * 构建按钮面板
     */
    private JPanel buildButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 18, 12));
        JButton addBtn = new JButton("Add");
        JButton deleteBtn = new JButton("Delete");
        JButton updateBtn = new JButton("Update");
        JButton searchBtn = new JButton("Search");
        JButton clearBtn = new JButton("Clear");

        panel.add(addBtn);
        panel.add(deleteBtn);
        panel.add(updateBtn);
        panel.add(searchBtn);
        panel.add(clearBtn);

        // 绑定事件
        addBtn.addActionListener(new AddActionListener());
        deleteBtn.addActionListener(new DeleteActionListener());
        updateBtn.addActionListener(new UpdateActionListener());
        searchBtn.addActionListener(new SearchActionListener());
        clearBtn.addActionListener(e -> clearInputFields());

        return panel;
    }

    /**
     * 刷新表格数据
     */
    private void refreshTable() {
        tableModel.setRowCount(0);
        List<Student> students = manager.getAllStudents();
        for (Student s : students) {
            Object[] row = {
                    s.getId(), s.getName(),
                    s.getMathScore(), s.getEnglishScore(), s.getJavaScore(),
                    String.format("%.2f", s.getAverage())
            };
            tableModel.addRow(row);
        }
    }

    /**
     * 将选中行数据填充到输入框
     */
    private void fillFieldsFromRow(int row) {
        idField.setText(tableModel.getValueAt(row, 0).toString());
        nameField.setText(tableModel.getValueAt(row, 1).toString());
        mathField.setText(tableModel.getValueAt(row, 2).toString());
        englishField.setText(tableModel.getValueAt(row, 3).toString());
        javaField.setText(tableModel.getValueAt(row, 4).toString());
    }

    /**
     * 清空输入框
     */
    private void clearInputFields() {
        idField.setText("");
        nameField.setText("");
        mathField.setText("");
        englishField.setText("");
        javaField.setText("");
        table.clearSelection();
    }

    /**
     * 成绩输入校验：非空、数字、0-100范围
     * @param text 输入文本
     * @param fieldName 字段名，用于提示
     * @return 合法返回分数值，非法返回-1
     */
    private double parseAndValidateScore(String text, String fieldName) {
        if (text == null || text.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, fieldName + " cannot be empty.");
            return -1;
        }
        try {
            double score = Double.parseDouble(text.trim());
            if (score < 0 || score > 100) {
                JOptionPane.showMessageDialog(this, fieldName + " must be between 0 and 100.");
                return -1;
            }
            return score;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, fieldName + " must be a valid number.");
            return -1;
        }
    }

    // ====== 事件监听内部类（控制层逻辑） ======
    private class AddActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String id = idField.getText().trim();
            String name = nameField.getText().trim();

            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(StudentScoreUI.this, "Student ID cannot be empty.");
                return;
            }
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(StudentScoreUI.this, "Name cannot be empty.");
                return;
            }

            double math = parseAndValidateScore(mathField.getText(), "Math Score");
            double english = parseAndValidateScore(englishField.getText(), "English Score");
            double java = parseAndValidateScore(javaField.getText(), "Java Score");
            if (math == -1 || english == -1 || java == -1) return;

            boolean success = manager.addStudent(new Student(id, name, math, english, java));
            if (success) {
                JOptionPane.showMessageDialog(StudentScoreUI.this, "Student added successfully.");
                refreshTable();
                clearInputFields();
            } else {
                JOptionPane.showMessageDialog(StudentScoreUI.this, "Student ID already exists.");
            }
        }
    }

    private class DeleteActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String id = idField.getText().trim();
            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(StudentScoreUI.this, "Please select or enter a Student ID.");
                return;
            }

            int option = JOptionPane.showConfirmDialog(StudentScoreUI.this,
                    "Are you sure to delete student: " + id + "?",
                    "Confirm Delete", JOptionPane.YES_NO_OPTION);
            if (option != JOptionPane.YES_OPTION) return;

            boolean success = manager.deleteStudent(id);
            if (success) {
                JOptionPane.showMessageDialog(StudentScoreUI.this, "Student deleted successfully.");
                refreshTable();
                clearInputFields();
            } else {
                JOptionPane.showMessageDialog(StudentScoreUI.this, "Student ID not found.");
            }
        }
    }

    private class UpdateActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String id = idField.getText().trim();
            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(StudentScoreUI.this, "Please select or enter a Student ID.");
                return;
            }

            String name = nameField.getText().trim();
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(StudentScoreUI.this, "Name cannot be empty.");
                return;
            }

            double math = parseAndValidateScore(mathField.getText(), "Math Score");
            double english = parseAndValidateScore(englishField.getText(), "English Score");
            double java = parseAndValidateScore(javaField.getText(), "Java Score");
            if (math == -1 || english == -1 || java == -1) return;

            boolean success = manager.updateStudent(id, new Student(id, name, math, english, java));
            if (success) {
                JOptionPane.showMessageDialog(StudentScoreUI.this, "Student updated successfully.");
                refreshTable();
                clearInputFields();
            } else {
                JOptionPane.showMessageDialog(StudentScoreUI.this, "Student ID not found.");
            }
        }
    }

    private class SearchActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String id = idField.getText().trim();
            if (id.isEmpty()) {
                refreshTable();
                return;
            }

            Student student = manager.searchStudent(id);
            tableModel.setRowCount(0);
            if (student != null) {
                Object[] row = {
                        student.getId(), student.getName(),
                        student.getMathScore(), student.getEnglishScore(), student.getJavaScore(),
                        String.format("%.2f", student.getAverage())
                };
                tableModel.addRow(row);
            } else {
                JOptionPane.showMessageDialog(StudentScoreUI.this, "No matching student found.");
                refreshTable();
            }
        }
    }
}
