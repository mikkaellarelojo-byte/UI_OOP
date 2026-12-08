//package timeslots;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;

public class Requestform extends JFrame {

    private ScheduleManager scheduleManager;

    private String requestFirstName;
    private String requestMiddleName;
    private String requestLastName;

    private JPanel pnlCertificates;
    private JPanel pnlAdd;
    private JScrollPane scrollCertificates;

    private JButton btnAddAnother;
    private JButton btnBack;
    private JButton btnNext;

    private ArrayList<CertificatePanel> certificates
            = new ArrayList<>();

    private final Color NAVY = new Color(25, 75, 115);
    private final Color ORANGE = new Color(205, 125, 20);
    private final Color LIGHT = new Color(248, 248, 248);

    private AppointmentData data;

    public Requestform(AppointmentData data, ScheduleManager scheduleManager) {
        this(
                data != null && data.firstName != null ? data.firstName : "",
                data != null && data.middleName != null ? data.middleName : "",
                data != null && data.lastName != null ? data.lastName : "",
                scheduleManager
        );
        this.data = (data != null) ? data : new AppointmentData();
    }

    public Requestform(String firstName, String middleName, String lastName, ScheduleManager scheduleManager) {
        initComponents();

        this.requestFirstName = firstName;
        this.requestMiddleName = middleName;
        this.requestLastName = lastName;
        this.scheduleManager = scheduleManager;

        setSize(1500, 700);
        setResizable(false);

        getContentPane().removeAll();
        getContentPane().setLayout(new BorderLayout());

        // Main Background
        JPanel background = new JPanel(new GridBagLayout());
        background.setBackground(new Color(194, 209, 220));

        // Main Content
        JPanel mainPanel = new JPanel(new BorderLayout(0, 20));
        mainPanel.setPreferredSize(new Dimension(1150, 610));
        mainPanel.setBackground(Color.WHITE);

        // Instruction
        JLabel lblInstruction = new JLabel(
                "Please enter the certificates you are requesting for."
        );

        lblInstruction.setFont(
                new Font("Serif", Font.BOLD, 20)
        );

        lblInstruction.setForeground(NAVY);
        lblInstruction.setBorder(
                new CompoundBorder(
                        new LineBorder(NAVY, 2),
                        new EmptyBorder(8, 10, 8, 10)
                )
        );

        mainPanel.add(lblInstruction, BorderLayout.NORTH);

        // Certificate Container
        pnlCertificates = new JPanel();

        pnlCertificates.setLayout(
                new BoxLayout(pnlCertificates, BoxLayout.Y_AXIS)
        );

        pnlCertificates.setBackground(Color.WHITE);
        pnlCertificates.setBorder(
                new EmptyBorder(5, 5, 5, 5)
        );

        // Add Another Button
        btnAddAnother = new JButton(
                "Add another certificate"
        );

        styleButton(btnAddAnother, Color.BLUE);

        pnlAdd = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 0, 10)
        );

        pnlAdd.setBackground(Color.WHITE);
        pnlAdd.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 60)
        );

        pnlAdd.setAlignmentX(Component.LEFT_ALIGNMENT);
        pnlAdd.add(btnAddAnother);

        // Scroll Pane
        scrollCertificates = new JScrollPane(pnlCertificates);

        scrollCertificates.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );

        scrollCertificates.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        scrollCertificates.setBorder(
                new LineBorder(Color.LIGHT_GRAY, 1)
        );

        scrollCertificates.setPreferredSize(
                new Dimension(1150, 440)
        );

        mainPanel.add(scrollCertificates, BorderLayout.CENTER);

        // Bottom Navigation
        btnBack = new JButton("Back");
        btnNext = new JButton("Next");

        styleButton(btnBack, NAVY);
        styleButton(btnNext, NAVY);

        JPanel navigationPanel = new JPanel(
                new BorderLayout()
        );

        navigationPanel.setBackground(Color.WHITE);
        navigationPanel.setBorder(
                new EmptyBorder(5, 0, 0, 0)
        );

        navigationPanel.add(btnBack, BorderLayout.WEST);
        navigationPanel.add(btnNext, BorderLayout.EAST);

        mainPanel.add(navigationPanel, BorderLayout.SOUTH);

        // Position Main Panel
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        gbc.insets = new Insets(25, 0, 0, 0);

        background.add(mainPanel, gbc);

        getContentPane().add(background, BorderLayout.CENTER);
        revalidate();
        repaint();

        // Add Button Row to Scroll Content
        pnlCertificates.add(pnlAdd);

        addCertificate();

        // Button Actions
        btnAddAnother.addActionListener(e -> addCertificate());

        btnBack.addActionListener(e -> {
            PersonalInfo back = new PersonalInfo(data, scheduleManager);
            back.setVisible(true);
            dispose();
        });

        btnNext.addActionListener(e -> validateCertificates());
    }

    // ADD CERTIFICATE
    private void addCertificate() {

        // Limit it certificate
        if (certificates.size() >= 3) {

            JOptionPane.showMessageDialog(
                    this,
                    "You can only request up to 3 certificates."
            );

            return;
        }

        // if mag add certificate
        CertificatePanel panel
                = new CertificatePanel(certificates.size() + 1);

        // PARA MAG AUTOFILL SA FIRST CERTIFICATE
        if (certificates.isEmpty()) {
            panel.txtFirstName.setText(requestFirstName);
            panel.txtMiddleName.setText(requestMiddleName);
            panel.txtLastName.setText(requestLastName);
        }

        certificates.add(panel);

        //if mag remove
        int addIndex = pnlCertificates.getComponentCount() - 1;

        pnlCertificates.add(panel, addIndex);

        updateNumbers();

        pnlCertificates.revalidate();
        pnlCertificates.repaint();
    }

    // REMOVE CERTIFICATE
    private void removeCertificate(CertificatePanel panel) {

        if (certificates.size() <= 1) {

            JOptionPane.showMessageDialog(
                    this,
                    "At least one certificate is required."
            );

            return;
        }

        certificates.remove(panel);
        pnlCertificates.remove(panel);

        updateNumbers();

        pnlCertificates.revalidate();
        pnlCertificates.repaint();
    }

    // UPDATE NUMBERS
    private void updateNumbers() {

        for (int i = 0; i < certificates.size(); i++) {

            certificates.get(i).setNumber(i + 1);
        }

        for (CertificatePanel panel : certificates) {

            panel.btnRemove.setEnabled(certificates.size() > 1);
        }
    }

    private void validateCertificates() {

        // CHECK IF ALL CERTIFICATE INFORMATION IS COMPLETE
        for (CertificatePanel panel : certificates) {

            if (panel.cmbType.getSelectedIndex() == 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please select a Certificate Type."
                );

                return;
            }

            if (panel.cmbRelationship.getSelectedIndex() == 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please select a Relationship."
                );

                return;
            }

            if (panel.txtFirstName.getText().trim().isEmpty()
                    || panel.txtLastName.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please complete the required name fields."
                );

                return;
            }
        }

        try (FileWriter writer = new FileWriter("Appointment.txt", true)) {

            writer.write("\n===== CERTIFICATE REQUESTS =====\n");

            for (CertificatePanel panel : certificates) {

                String certificateType
                        = panel.cmbType.getSelectedItem().toString();

                String relationship
                        = panel.cmbRelationship.getSelectedItem().toString();

                String firstName
                        = panel.txtFirstName.getText().trim();

                String middleName
                        = panel.txtMiddleName.getText().trim();

                String lastName
                        = panel.txtLastName.getText().trim();

                writer.write("\nCertificate Type: " + certificateType + "\n");
                writer.write("Relationship: " + relationship + "\n");
                writer.write("First Name: " + firstName + "\n");
                writer.write("Middle Name: " + middleName + "\n");
                writer.write("Last Name: " + lastName + "\n");
                writer.write("-----------------------------\n");
            }

            JOptionPane.showMessageDialog(
                    this,
                    "Certificate information saved successfully!"
            );

            if (data == null) {
                data = new AppointmentData();
            }

            data.cert1 = "";
            data.cert2 = "";
            data.cert3 = "";

            if (certificates.size() > 0) {
                data.cert1 = certificates.get(0).getSelectedCertificate();
            }
            if (certificates.size() > 1) {
                data.cert2 = certificates.get(1).getSelectedCertificate();
            }
            if (certificates.size() > 2) {
                data.cert3 = certificates.get(2).getSelectedCertificate();
            }

            SelectDate next = new SelectDate(data);
            next.setVisible(true);
            this.dispose();

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error saving certificate information!"
            );
        }
    }

    // BUTTON STYLE
    private void styleButton(JButton button, Color color) {

        button.setBackground(Color.LIGHT_GRAY);
        button.setForeground(Color.BLACK);

        button.setFont(
                new Font("Serif", Font.BOLD, 15)
        );

        button.setFocusPainted(false);
        button.setBorder(
                new EmptyBorder(8, 18, 8, 18)
        );

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );
    }

    // CERTIFICATE PANEL
    class CertificatePanel extends JPanel {

        JLabel lblTitle;
        JButton btnRemove;

        JComboBox<String> cmbType;
        JComboBox<String> cmbRelationship;

        JTextField txtFirstName;
        JTextField txtMiddleName;
        JTextField txtLastName;

        CertificatePanel(int number) {

            setLayout(new GridBagLayout());
            setBackground(LIGHT);

            setBorder(
                    new CompoundBorder(
                            new LineBorder(Color.GRAY, 1),
                            new EmptyBorder(15, 15, 15, 15)
                    )
            );

            GridBagConstraints gbc = new GridBagConstraints();

            gbc.insets = new Insets(5, 5, 5, 5);
            gbc.fill = GridBagConstraints.HORIZONTAL;

            // TITLE
            lblTitle = new JLabel("Certificate #" + number);

            lblTitle.setFont(
                    new Font("Serif", Font.BOLD, 17)
            );

            lblTitle.setBorder(
                    new CompoundBorder(
                            new LineBorder(NAVY, 2),
                            new EmptyBorder(5, 10, 5, 10)
                    )
            );

            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.gridwidth = 2;
            gbc.weightx = 1;

            add(lblTitle, gbc);

            // REMOVE BUTTON
            btnRemove = new JButton("Remove Certificate");

            styleButton(btnRemove, ORANGE);

            gbc.gridx = 2;
            gbc.gridy = 0;
            gbc.gridwidth = 1;
            gbc.weightx = 0;

            add(btnRemove, gbc);

            btnRemove.addActionListener(e
                    -> removeCertificate(this)
            );

            // CERTIFICATE TYPE LABEL
            gbc.gridx = 0;
            gbc.gridy = 1;
            gbc.gridwidth = 3;
            gbc.weightx = 1;

            add(createLabel("Certificate Type"), gbc);

            // CERTIFICATE TYPE COMBOBOX
            ArrayList<String> certificateTypes = new ArrayList<>();

            certificateTypes.add("--Certificate Type--");
            certificateTypes.add("Birth Certificate");
            certificateTypes.add("Marriage Certificate");
            certificateTypes.add("Death Certificate");
            certificateTypes.add("CENOMAR");

            cmbType = new JComboBox<>(certificateTypes.toArray(new String[0]));

            gbc.gridy = 2;
            gbc.ipady = 5;

            add(cmbType, gbc);

            gbc.ipady = 0;

            // RELATIONSHIP LABEL
            gbc.gridy = 3;

            add(createLabel("Relationship"), gbc);

            // RELATIONSHIP COMBOBOX
            ArrayList<String> relationships = new ArrayList<>();

            relationships.add("--Relationship--");
            relationships.add("Self");
            relationships.add("Spouse");
            relationships.add("Father");
            relationships.add("Mother");
            relationships.add("Son");
            relationships.add("Daughter");
            relationships.add("Grandparent");
            relationships.add("Grandchild");
            relationships.add("Authorized Representative");

            cmbRelationship = new JComboBox<>(relationships.toArray(new String[0]));

            gbc.gridy = 4;
            gbc.ipady = 5;

            add(cmbRelationship, gbc);

            gbc.ipady = 0;

            // NAME LABELS
            gbc.gridwidth = 1;
            gbc.gridy = 5;

            gbc.gridx = 0;
            add(createLabel("First Name"), gbc);

            gbc.gridx = 1;
            add(createLabel("Middle Name"), gbc);

            gbc.gridx = 2;
            add(createLabel("Last Name"), gbc);

            // NAME FIELDS
            txtFirstName = new JTextField();
            txtMiddleName = new JTextField();
            txtLastName = new JTextField();

            txtFirstName.setPreferredSize(
                    new Dimension(250, 40)
            );

            txtMiddleName.setPreferredSize(
                    new Dimension(250, 40)
            );

            txtLastName.setPreferredSize(
                    new Dimension(250, 40)
            );

            gbc.gridy = 6;

            gbc.gridx = 0;
            add(txtFirstName, gbc);

            gbc.gridx = 1;
            add(txtMiddleName, gbc);

            gbc.gridx = 2;
            add(txtLastName, gbc);

            // PANEL SIZE
            setPreferredSize(
                    new Dimension(1120, 260)
            );

            setMaximumSize(
                    new Dimension(1120, 260)
            );

            setAlignmentX(Component.LEFT_ALIGNMENT);
        }

        String getSelectedCertificate() {
            Object selected = cmbType.getSelectedItem();
            return selected != null ? selected.toString() : "";
        }

        private JLabel createLabel(String text) {

            JLabel label = new JLabel(text);

            label.setFont(
                    new Font("Serif", Font.BOLD, 16)
            );

            return label;
        }

        void setNumber(int number) {

            lblTitle.setText("Certificate #" + number);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel4 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel2 = new javax.swing.JPanel();

        jLabel4.setText("jLabel4");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jPanel2.setBackground(new java.awt.Color(204, 204, 204));
        jPanel2.setPreferredSize(new java.awt.Dimension(1399, 480));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1399, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 502, Short.MAX_VALUE)
        );

        jScrollPane1.setViewportView(jPanel2);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(187, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1125, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(188, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(115, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 514, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(83, 83, 83))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Requestform.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Requestform.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Requestform.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Requestform.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Requestform(new AppointmentData(), null).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
