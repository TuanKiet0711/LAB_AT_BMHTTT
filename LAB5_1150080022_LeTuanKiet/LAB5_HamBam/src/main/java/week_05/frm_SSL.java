package week_05;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.security.cert.X509Certificate;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class frm_SSL extends JFrame {

    private X509Certificate certificate; // chứng chỉ vừa tạo

    private JTextField txt_cn;
    private JTextField txt_o;
    private JTextField txt_ou;
    private JTextField txt_l;
    private JTextField txt_st;
    private JTextField txt_c;
    private JButton btn_generate;
    private JButton btn_save;
    private JTextArea txt_info;
    private JTextArea txt_certificate;
    private JLabel lbl_status;

    public frm_SSL() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("X.509 Certificate");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(14, 18, 14, 18));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 6, 5, 6);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitle = new JLabel("CHỨNG CHỈ X.509 TỰ KÝ (RSA 2048 + SHA256withRSA)");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 4;
        panel.add(lblTitle, gbc);

        gbc.gridwidth = 1;

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        panel.add(new JLabel("CN (tên miền):"), gbc);
        txt_cn = new JTextField("lab5.local");
        txt_cn.setPreferredSize(new Dimension(200, 28));
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(txt_cn, gbc);

        gbc.gridx = 2; gbc.weightx = 0;
        panel.add(new JLabel("O (tổ chức):"), gbc);
        txt_o = new JTextField("Truong Dai hoc");
        txt_o.setPreferredSize(new Dimension(230, 28));
        gbc.gridx = 3; gbc.weightx = 1;
        panel.add(txt_o, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        panel.add(new JLabel("OU (đơn vị):"), gbc);
        txt_ou = new JTextField("Khoa CNTT");
        txt_ou.setPreferredSize(new Dimension(200, 28));
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(txt_ou, gbc);

        gbc.gridx = 2; gbc.weightx = 0;
        panel.add(new JLabel("L (thành phố):"), gbc);
        txt_l = new JTextField("Ho Chi Minh");
        txt_l.setPreferredSize(new Dimension(230, 28));
        gbc.gridx = 3; gbc.weightx = 1;
        panel.add(txt_l, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0;
        panel.add(new JLabel("ST (tỉnh):"), gbc);
        txt_st = new JTextField("Ho Chi Minh");
        txt_st.setPreferredSize(new Dimension(200, 28));
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(txt_st, gbc);

        gbc.gridx = 2; gbc.weightx = 0;
        panel.add(new JLabel("C (quốc gia):"), gbc);
        txt_c = new JTextField("VN");
        txt_c.setPreferredSize(new Dimension(60, 28));
        gbc.gridx = 3; gbc.weightx = 0; gbc.fill = GridBagConstraints.NONE;
        panel.add(txt_c, gbc);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        btn_generate = new JButton("Generate Certificate");
        btn_generate.setPreferredSize(new Dimension(180, 30));
        btn_generate.addActionListener(e -> btn_generateActionPerformed());

        btn_save = new JButton("Save Certificate");
        btn_save.setPreferredSize(new Dimension(160, 30));
        btn_save.addActionListener(e -> btn_saveActionPerformed());

        btnPanel.add(btn_generate);
        btnPanel.add(btn_save);
        gbc.gridx = 1; gbc.gridy = 4; gbc.gridwidth = 3; gbc.insets = new Insets(8, 0, 8, 6);
        panel.add(btnPanel, gbc);

        gbc.insets = new Insets(5, 6, 5, 6);
        gbc.anchor = GridBagConstraints.NORTHWEST;
        Font mono = new Font("Monospaced", Font.PLAIN, 12);

        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 5; gbc.weightx = 0;
        panel.add(new JLabel("Thông tin:"), gbc);
        txt_info = new JTextArea(6, 55);
        txt_info.setLineWrap(true);
        txt_info.setEditable(false);
        txt_info.setFont(mono);
        JScrollPane spInfo = new JScrollPane(txt_info);
        spInfo.setPreferredSize(new Dimension(560, 120));
        gbc.gridx = 1; gbc.gridwidth = 3; gbc.weightx = 1;
        panel.add(spInfo, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 6; gbc.weightx = 0;
        panel.add(new JLabel("PEM:"), gbc);
        txt_certificate = new JTextArea(8, 55);
        txt_certificate.setLineWrap(false);
        txt_certificate.setEditable(false);
        txt_certificate.setFont(mono);
        JScrollPane spPem = new JScrollPane(txt_certificate);
        spPem.setPreferredSize(new Dimension(560, 160));
        gbc.gridx = 1; gbc.gridwidth = 3; gbc.weightx = 1;
        panel.add(spPem, gbc);

        lbl_status = new JLabel("Nhập thông tin rồi bấm Generate Certificate.");
        lbl_status.setPreferredSize(new Dimension(560, 36));
        gbc.gridx = 1; gbc.gridy = 7; gbc.gridwidth = 3;
        panel.add(lbl_status, gbc);

        setContentPane(panel);
        pack();
    }

    private void btn_generateActionPerformed() {
        try {
            certificate = SSLUtil.generate(
                    txt_cn.getText(), txt_o.getText(), txt_ou.getText(),
                    txt_l.getText(), txt_st.getText(), txt_c.getText());
            txt_info.setText(SSLUtil.describe(certificate));
            txt_info.setCaretPosition(0);
            txt_certificate.setText(SSLUtil.toPem(certificate));
            txt_certificate.setCaretPosition(0);
            lbl_status.setText("<html>Đã tạo chứng chỉ. "
                    + HistoryDao.tryInsertCertificate(certificate) + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Không tạo được chứng chỉ: " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_saveActionPerformed() {
        if (certificate == null) {
            JOptionPane.showMessageDialog(this, "Hãy Generate Certificate trước.");
            return;
        }
        String path = FileTextIO.saveString(this, txt_certificate.getText(), "lab5_certificate.pem.txt");
        if (path != null) {
            lbl_status.setText("<html>Đã lưu chứng chỉ PEM: " + path + "</html>");
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }
        SwingUtilities.invokeLater(() -> new frm_SSL().setVisible(true));
    }
}
