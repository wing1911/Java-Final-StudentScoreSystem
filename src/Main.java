import view.StudentScoreUI;
import javax.swing.*;

/**
 * 程序入口类
 */
public class Main {
    public static void main(String[] args) {
        // Swing组件需在事件调度线程中创建，保证线程安全
        SwingUtilities.invokeLater(() -> new StudentScoreUI().setVisible(true));
    }
}
