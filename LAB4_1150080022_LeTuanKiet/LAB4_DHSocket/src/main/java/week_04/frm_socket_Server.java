package week_04;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

public class frm_socket_Server extends javax.swing.JFrame {

    private ServerWorker worker; // server chạy ở luồng nền

    private JTextField txt_port;
    private JButton btn_start;
    private JButton btn_stop;
    private JTextArea txt_log;
    private JLabel lbl_status;

    public frm_socket_Server() {
        initComponents();
        setLocationRelativeTo(null);
        btn_stop.setEnabled(false);
    }

    /** Thêm một dòng vào ô nhật ký (an toàn khi gọi từ luồng nền). */
    private void log(String line) {
        SwingUtilities.invokeLater(() -> txt_log.append(line + "\n"));
    }

    private void initComponents() {
        setTitle("Socket Server - DH + AES-GCM");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBorder(new EmptyBorder(16, 20, 16, 20));

        JPanel top = new JPanel();
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));

        JLabel lblTitle = new JLabel("TCP SOCKET SERVER (DIFFIE-HELLMAN + AES-GCM)");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTitle.setAlignmentX(LEFT_ALIGNMENT);
        top.add(lblTitle);

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        controls.setAlignmentX(LEFT_ALIGNMENT);
        controls.add(new JLabel("Port:"));

        txt_port = new JTextField("12345");
        txt_port.setPreferredSize(new Dimension(100, 28));
        controls.add(txt_port);

        btn_start = new JButton("Start");
        btn_start.setPreferredSize(new Dimension(100, 30));
        btn_start.addActionListener(this::btn_startActionPerformed);
        controls.add(btn_start);

        btn_stop = new JButton("Stop");
        btn_stop.setPreferredSize(new Dimension(100, 30));
        btn_stop.addActionListener(this::btn_stopActionPerformed);
        controls.add(btn_stop);
        top.add(controls);

        JLabel lblLog = new JLabel("Nhật ký: bản mã nhận được và bản rõ sau khi giải mã");
        lblLog.setAlignmentX(LEFT_ALIGNMENT);
        top.add(lblLog);

        root.add(top, BorderLayout.NORTH);

        txt_log = new JTextArea(12, 60);
        txt_log.setLineWrap(true);
        txt_log.setEditable(false);
        JScrollPane sp = new JScrollPane(txt_log);
        sp.setPreferredSize(new Dimension(640, 260));
        root.add(sp, BorderLayout.CENTER);

        lbl_status = new JLabel("Server chưa chạy.");
        lbl_status.setPreferredSize(new Dimension(640, 24));
        root.add(lbl_status, BorderLayout.SOUTH);

        setContentPane(root);
        pack();
        setMinimumSize(new Dimension(680, 440));
    }

    private void btn_startActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            int port = Integer.parseInt(txt_port.getText().trim());
            worker = new ServerWorker(port, this::log);
            worker.start();
            btn_start.setEnabled(false);
            btn_stop.setEnabled(true);
            lbl_status.setText("Đang chạy ở cổng " + port + ". "
                    + HistoryDao.tryInsert("Server", "START " + port, "SUCCESS"));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Không mở được cổng: " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_stopActionPerformed(java.awt.event.ActionEvent evt) {
        if (worker != null) {
            worker.stop();
        }
        btn_start.setEnabled(true);
        btn_stop.setEnabled(false);
        lbl_status.setText("Đã dừng server. " + HistoryDao.tryInsert("Server", "STOP", "SUCCESS"));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frm_socket_Server().setVisible(true));
    }
}
