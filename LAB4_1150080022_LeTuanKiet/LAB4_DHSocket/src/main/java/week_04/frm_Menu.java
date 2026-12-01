package week_04;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;

public class frm_Menu extends javax.swing.JFrame {

    private JButton btn_alice;
    private JButton btn_bob;
    private JButton btn_descs;
    private JButton btn_server;
    private JButton btn_client;
    private JButton btn_sql;
    private JButton btn_history;

    public frm_Menu() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("LAB 4 - Diffie-Hellman và Socket");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBorder(new EmptyBorder(20, 24, 24, 24));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitle = new JLabel("LAB 4 - DIFFIE-HELLMAN VÀ TCP SOCKET");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 3;
        root.add(lblTitle, gbc);

        JLabel lblSub = new JLabel("Chọn form cần mở (có thể mở nhiều form cùng lúc):");
        gbc.gridy = 1;
        root.add(lblSub, gbc);

        Dimension btnSize = new Dimension(200, 32);
        gbc.gridwidth = 1;
        gbc.weightx = 1.0;

        btn_alice = new JButton("4.1 Alice");
        btn_alice.setPreferredSize(btnSize);
        btn_alice.addActionListener(this::btn_aliceActionPerformed);
        gbc.gridy = 2;
        gbc.gridx = 0;
        root.add(btn_alice, gbc);

        btn_bob = new JButton("4.1 Bob");
        btn_bob.setPreferredSize(btnSize);
        btn_bob.addActionListener(this::btn_bobActionPerformed);
        gbc.gridx = 1;
        root.add(btn_bob, gbc);

        btn_descs = new JButton("4.1 DESCS");
        btn_descs.setPreferredSize(btnSize);
        btn_descs.addActionListener(this::btn_descsActionPerformed);
        gbc.gridx = 2;
        root.add(btn_descs, gbc);

        btn_server = new JButton("4.2 Socket Server");
        btn_server.setPreferredSize(btnSize);
        btn_server.addActionListener(this::btn_serverActionPerformed);
        gbc.gridy = 3;
        gbc.gridx = 0;
        root.add(btn_server, gbc);

        btn_client = new JButton("4.2 Socket Client");
        btn_client.setPreferredSize(btnSize);
        btn_client.addActionListener(this::btn_clientActionPerformed);
        gbc.gridx = 1;
        root.add(btn_client, gbc);

        btn_sql = new JButton("Kết nối SQL Server");
        btn_sql.setPreferredSize(btnSize);
        btn_sql.addActionListener(this::btn_sqlActionPerformed);
        gbc.gridx = 2;
        root.add(btn_sql, gbc);

        btn_history = new JButton("Xem lịch sử");
        btn_history.setPreferredSize(btnSize);
        btn_history.addActionListener(this::btn_historyActionPerformed);
        gbc.gridy = 4;
        gbc.gridx = 0;
        root.add(btn_history, gbc);

        setContentPane(root);
        pack();
        setMinimumSize(new Dimension(680, 260));
    }

    private void btn_aliceActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_Alice().setVisible(true);
    }

    private void btn_bobActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_Bob().setVisible(true);
    }

    private void btn_descsActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_DESCS().setVisible(true);
    }

    private void btn_serverActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_socket_Server().setVisible(true);
    }

    private void btn_clientActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_socket_Client().setVisible(true);
    }

    private void btn_sqlActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_KetNoiSQL().setVisible(true);
    }

    private void btn_historyActionPerformed(java.awt.event.ActionEvent evt) {
        new frm_LichSu().setVisible(true);
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }
        SwingUtilities.invokeLater(() -> new frm_Menu().setVisible(true));
    }
}
