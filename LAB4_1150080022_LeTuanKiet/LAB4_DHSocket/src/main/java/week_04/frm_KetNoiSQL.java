package week_04;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

public class frm_KetNoiSQL extends javax.swing.JFrame {

    private JTextField txt_server;
    private JTextField txt_port;
    private JTextField txt_database;
    private JTextField txt_user;
    private JPasswordField txt_password;
    private JButton btn_test;
    private JButton btn_history;
    private JLabel lbl_status;

    public frm_KetNoiSQL() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("Kết nối Microsoft SQL Server");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBorder(new EmptyBorder(16, 20, 16, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitle = new JLabel("KẾT NỐI MICROSOFT SQL SERVER");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 3;
        root.add(lblTitle, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        gbc.weightx = 0;
        root.add(new JLabel("Server:"), gbc);

        txt_server = new JTextField("127.0.0.1");
        txt_server.setPreferredSize(new Dimension(320, 28));
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        root.add(txt_server, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.weightx = 0;
        root.add(new JLabel("Port:"), gbc);

        txt_port = new JTextField("14333");
        txt_port.setPreferredSize(new Dimension(120, 28));
        gbc.gridx = 1;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        root.add(txt_port, gbc);

        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.weightx = 0;
        root.add(new JLabel("Database:"), gbc);

        txt_database = new JTextField("LAB4_DHSocket");
        txt_database.setPreferredSize(new Dimension(320, 28));
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        root.add(txt_database, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 4;
        gbc.gridx = 0;
        gbc.weightx = 0;
        root.add(new JLabel("User:"), gbc);

        txt_user = new JTextField("lab4_user");
        txt_user.setPreferredSize(new Dimension(320, 28));
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        root.add(txt_user, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 5;
        gbc.gridx = 0;
        gbc.weightx = 0;
        root.add(new JLabel("Password:"), gbc);

        txt_password = new JPasswordField("");
        txt_password.setPreferredSize(new Dimension(320, 28));
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        root.add(txt_password, gbc);

        JPanel btnPanel = new JPanel(new GridBagLayout());
        GridBagConstraints bg = new GridBagConstraints();
        bg.insets = new Insets(4, 0, 4, 10);
        btn_test = new JButton("Test Connection");
        btn_test.setPreferredSize(new Dimension(150, 30));
        btn_test.addActionListener(this::btn_testActionPerformed);
        bg.gridx = 0;
        btnPanel.add(btn_test, bg);

        btn_history = new JButton("Xem lịch sử");
        btn_history.setPreferredSize(new Dimension(130, 30));
        btn_history.addActionListener(this::btn_historyActionPerformed);
        bg.gridx = 1;
        btnPanel.add(btn_history, bg);

        gbc.gridy = 6;
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        root.add(btnPanel, gbc);

        lbl_status = new JLabel("Chưa kết nối.");
        lbl_status.setPreferredSize(new Dimension(450, 44));
        gbc.gridy = 7;
        gbc.gridx = 0;
        gbc.gridwidth = 3;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        root.add(lbl_status, gbc);

        setContentPane(root);
        pack();
        setMinimumSize(new Dimension(500, 340));
    }

    private void btn_testActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            int port = Integer.parseInt(txt_port.getText().trim());
            DbConfig.set(txt_server.getText().trim(), port, txt_database.getText().trim(),
                    txt_user.getText().trim(), txt_password.getPassword());
            lbl_status.setText("<html>" + DbConfig.test() + "</html>");
        } catch (Exception ex) {
            DbConfig.clear();
            lbl_status.setText("<html>Kết nối thất bại: " + ex.getMessage() + "</html>");
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Không kết nối được SQL Server", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_historyActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_LichSu().setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frm_KetNoiSQL().setVisible(true));
    }
}
