package week_05;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class frm_Menu extends JFrame {

    private JButton btn_md5;
    private JButton btn_sha;
    private JButton btn_file;
    private JButton btn_ssl;
    private JButton btn_bcrypt;
    private JButton btn_sql;
    private JButton btn_history;

    public frm_Menu() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("LAB 5 - Hàm băm");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel root = new JPanel(new BorderLayout(10, 14));
        root.setBorder(BorderFactory.createEmptyBorder(18, 22, 20, 22));

        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        JLabel lblTitle = new JLabel("LAB 5 - HÀM BĂM, CHỨNG CHỈ SỐ, BCRYPT");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        JLabel lblSub = new JLabel("Chọn bài để mở form tương ứng:");
        header.add(lblTitle);
        header.add(Box.createVerticalStrut(6));
        header.add(lblSub);
        root.add(header, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(3, 3, 12, 12));
        Dimension btnSize = new Dimension(200, 34);

        btn_md5 = createButton("5.1 MD5", btnSize, () -> new frm_MD5().setVisible(true));
        btn_sha = createButton("5.2 SHA", btnSize, () -> new frm_SHA().setVisible(true));
        btn_file = createButton("5.3 File Hash", btnSize, () -> new frm_FileHash().setVisible(true));
        btn_ssl = createButton("5.4 Chứng chỉ X.509", btnSize, () -> new frm_SSL().setVisible(true));
        btn_bcrypt = createButton("5.5 BCrypt", btnSize, () -> new frm_BCrypt().setVisible(true));
        btn_sql = createButton("Kết nối SQL Server", btnSize, () -> new frm_KetNoiSQL().setVisible(true));
        btn_history = createButton("Xem lịch sử băm", btnSize, () -> new frm_LichSu().setVisible(true));

        grid.add(btn_md5);
        grid.add(btn_sha);
        grid.add(btn_file);
        grid.add(btn_ssl);
        grid.add(btn_bcrypt);
        grid.add(btn_sql);
        grid.add(btn_history);
        grid.add(new JLabel());
        grid.add(new JLabel());

        root.add(grid, BorderLayout.CENTER);
        setContentPane(root);
        pack();
    }

    private JButton createButton(String text, Dimension size, Runnable action) {
        JButton btn = new JButton(text);
        btn.setPreferredSize(size);
        btn.addActionListener(e -> action.run());
        return btn;
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }
        SwingUtilities.invokeLater(() -> new frm_Menu().setVisible(true));
    }
}
