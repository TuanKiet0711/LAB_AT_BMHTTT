package week_04;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.net.Socket;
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

public class frm_socket_Client extends javax.swing.JFrame {

    private SocketProtocol.Channel channel; // null = chưa kết nối

    private JTextField txt_host;
    private JTextField txt_port;
    private JButton btn_connect;
    private JButton btn_disconnect;
    private JTextArea txt_message;
    private JButton btn_send;
    private JTextArea txt_log;
    private JLabel lbl_status;

    public frm_socket_Client() {
        initComponents();
        setLocationRelativeTo(null);
        btn_send.setEnabled(false);
        btn_disconnect.setEnabled(false);
    }

    private void initComponents() {
        setTitle("Socket Client - DH + AES-GCM");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBorder(new EmptyBorder(16, 20, 16, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 4, 6, 4);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        JLabel lblTitle = new JLabel("TCP SOCKET CLIENT (DIFFIE-HELLMAN + AES-GCM)");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        gbc.gridx = 0;
        gbc.gridy = 0;
        root.add(lblTitle, gbc);

        JPanel connPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        connPanel.add(new JLabel("Server IP:"));
        txt_host = new JTextField("127.0.0.1");
        txt_host.setPreferredSize(new Dimension(150, 28));
        connPanel.add(txt_host);

        connPanel.add(new JLabel("Port:"));
        txt_port = new JTextField("12345");
        txt_port.setPreferredSize(new Dimension(80, 28));
        connPanel.add(txt_port);

        btn_connect = new JButton("Connect");
        btn_connect.setPreferredSize(new Dimension(110, 30));
        btn_connect.addActionListener(this::btn_connectActionPerformed);
        connPanel.add(btn_connect);

        btn_disconnect = new JButton("Disconnect");
        btn_disconnect.setPreferredSize(new Dimension(120, 30));
        btn_disconnect.addActionListener(this::btn_disconnectActionPerformed);
        connPanel.add(btn_disconnect);

        gbc.gridy = 1;
        root.add(connPanel, gbc);

        gbc.gridy = 2;
        root.add(new JLabel("Thông điệp:"), gbc);

        txt_message = new JTextArea(3, 55);
        txt_message.setLineWrap(true);
        JScrollPane spMsg = new JScrollPane(txt_message);
        spMsg.setPreferredSize(new Dimension(640, 75));
        gbc.gridy = 3;
        root.add(spMsg, gbc);

        JPanel sendPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        btn_send = new JButton("Send to Server");
        btn_send.setPreferredSize(new Dimension(160, 30));
        btn_send.addActionListener(this::btn_sendActionPerformed);
        sendPanel.add(btn_send);
        gbc.gridy = 4;
        root.add(sendPanel, gbc);

        gbc.gridy = 5;
        root.add(new JLabel("Nhật ký phía Client:"), gbc);

        txt_log = new JTextArea(6, 55);
        txt_log.setLineWrap(true);
        txt_log.setEditable(false);
        JScrollPane spLog = new JScrollPane(txt_log);
        spLog.setPreferredSize(new Dimension(640, 140));
        gbc.gridy = 6;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        root.add(spLog, gbc);

        lbl_status = new JLabel("Chưa kết nối.");
        lbl_status.setPreferredSize(new Dimension(640, 24));
        gbc.gridy = 7;
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        root.add(lbl_status, gbc);

        setContentPane(root);
        pack();
        setMinimumSize(new Dimension(680, 480));
    }

    private void btn_connectActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String host = txt_host.getText().trim();
            int port = Integer.parseInt(txt_port.getText().trim());
            Socket socket = new Socket(host, port);
            channel = SocketProtocol.client(socket); // bắt tay Diffie-Hellman
            txt_log.append("Đã kết nối " + host + ":" + port
                    + " | vân tay khóa AES = " + channel.keyFingerprint() + "\n");
            btn_connect.setEnabled(false);
            btn_send.setEnabled(true);
            btn_disconnect.setEnabled(true);
            lbl_status.setText("Đã kết nối. "
                    + HistoryDao.tryInsert("Client", "CONNECT " + host + ":" + port, "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("Client", "CONNECT", "FAIL");
            JOptionPane.showMessageDialog(this, "Không kết nối được (Server đã Start chưa?): " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_sendActionPerformed(java.awt.event.ActionEvent evt) {
        String message = txt_message.getText();
        if (message.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Hãy nhập thông điệp.");
            return;
        }
        try {
            String ciphertext = channel.send(message);
            txt_log.append("Đã gửi ciphertext: " + ciphertext + "\n");
            lbl_status.setText("Đã gửi " + message.length() + " ký tự. "
                    + HistoryDao.tryInsert("Client", "SEND", "SUCCESS"));
        } catch (Exception ex) {
            HistoryDao.tryInsert("Client", "SEND", "FAIL");
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_disconnectActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            channel.close();
        } catch (Exception ex) {
            // bỏ qua lỗi khi đóng
        }
        channel = null;
        txt_log.append("Đã ngắt kết nối.\n");
        btn_connect.setEnabled(true);
        btn_send.setEnabled(false);
        btn_disconnect.setEnabled(false);
        lbl_status.setText("Đã ngắt kết nối. "
                + HistoryDao.tryInsert("Client", "DISCONNECT", "SUCCESS"));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frm_socket_Client().setVisible(true));
    }
}
