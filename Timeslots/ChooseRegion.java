//package timeslots;

import java.io.FileWriter;
import java.io.IOException;
import javax.swing.JOptionPane;

public class ChooseRegion extends javax.swing.JFrame {

    private AppointmentData data = new AppointmentData();
    private ScheduleManager scheduleManager;

    public ChooseRegion() {

        initComponents();

        setSize(1500, 700);

        instructionsEditor.setContentType("text/html");
        instructionsEditor.setEditable(false);
        instructionsEditor.setText(getInstructions());

        jComboBox2.setVisible(false);
    }

    private String getInstructions() {

        return "<html>"
                + "<body style='font-family:Arial; font-size:12px;'"
                + "<h3 style='color:#0066A4;'>Additional instructions</h3>"
                + "<p>1. Securing an appointment is FREE OF CHANGE and Civil Registration Service Appointment Slip is NON_TRANSFERABLE.</li>"
                + "<p>2. MINORS are not allowed to book an appointment.</li>"
                + "<p>3. The appointment must be named after the requester who will personally apply at the PSA Registry System Outlet.</li>"
                + "<p>4. Be at the PSA Civil Registry System Outlet at least 30 minutes Before the appointment schedule</li>"
                + "<p>5. Monitor the encoded e-mail account regularly for any announcement regarding the appointment schedule.</li>"
                + "<p>6. The document owner, who is also the requester, is require to present a copy of his/her valid ID.</li>"
                + "<p>7. An Authorization representatives must present the required valid IDs and Authorization Letter or otherapplicable authorization document.</li>"
                + "<p>8. The valid IDs must match the names encoded in the appointment system.</li>"
                + "<p>9.  An Athorized representative is only allowed to request for 2 unrelated individuals.</li>"
                + "<p>10. An authorized is not allowed to delegate their authority to another person.</li>"
                + "<h3 style='color:#0066a4;'>Fees and Processing Time of Request:</h3>"
                + "<table border='1' cellpadding='8' cellspacing= '0' width= '100%'>"
                + "<tr bgcolor='#E8E8E8'>"
                + "<th>Services</th>"
                + "<th>Fees</th>"
                + "<th>Processing Time</th>"
                + "</tr>"
                + "<tr>"
                + "<td>1. Copy Issuance of Birth, Marriage, and Death Certificates already available in the Civil Registry System Database</td>"
                + "<td>Php 155.00 per copy</td>"
                + "<td>One (1) hour upon receipt of request.</td>"
                + "</tr>"
                + "<tr>"
                + "<td>2. Copy Issuance of Birth, Marriage, and Death Certificates already not yet available in the Civil Registry System Database</td>"
                + "<td>Php 155.00 per copy</td>"
                + "<td>Seven (7) working days upon receipt of the request.</td>"
                + "</tr>"
                + "<tr>"
                + "<td>3. Authentication of Birth, Marriage, and Death Certificates certified by the Local  Civil Registry Office</td>"
                + "<td>Php 155.00 per copy</td>"
                + "<td>One (1) whour upon receipt of request.</td>"
                + "</tr>"
                + "<tr>"
                + "<td>4. Certificate of No Marriage (CENOMAR) / Advisory on Marriages</td>"
                + "<td>Php 210.00 per copy</td>"
                + "<td>One (1) working day/eight (8) working hours upon receipt of the request.</td>"
                + "</tr>"
                + "<tr>"
                + "<td>5. Certificate of No Death (CENODEATH) / Advisory on Marriages</td>"
                + "<td>Php 210.00 per copy</td>"
                + "<td>One (1) working day/eight (8) working hours upon receipt of the request.</td>"
                + "</tr>"
                + "<tr>"
                + "<td>6. Viewable Online"
                + "</tr>"
                + "<tr>"
                + "<td>a) Viewable online Request for Birth, marriage, and Death Certificates</td>"
                + "<td>Php 130.00 per copy</td>"
                + "<td>One (1) working day/eight (8) working hours upon receipt of the request.</td>"
                + "</tr>"
                + "<tr>"
                + "<td>b) Viewable online Request for CENOMAR/ Advisory on Marriages, or CENODEATH/ Advisory on Deaths</td>"
                + "<td>Php 130.00 per copy</td>"
                + "<td>One (1) working day/eight (8) working hours upon receipt of the request..</td>"
                + "</tr>"
                + "<tr>"
                + "<td>7. DocPrint of Viewable Online request for Birth, Marriage, and Death certificates</td>"
                + "<td>Php 80.00 per copy</td>"
                + "<td>Within one (1) working day/eight (8) working hours upon receipt of the request.</td>"
                + "</tr>"
                + "<tr>"
                + "<td>8. DocPrint of Viewable Online request for CENOMAR/ Advisory on Marriages, or CENODEATH/ Advisoory on Deaths</td>"
                + "<td>Php 80.00 per copy</td>"
                + "<td>Within 15 minutes upon receipt of the request.</td>"
                + "</tr>"
                + "<tr>"
                + "<td>9. Premium Annotation</td>"
                + "<td>Php 255.00 per copy</td>"
                + "<td>Within five (5) working day upon receipt of the request.</td>"
                + "</tr>"
                + "</table>"
                + "</body></html>";

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        instructionsPane1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jComboBox2 = new javax.swing.JComboBox<>();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        instructionsScrollPane = new javax.swing.JScrollPane();
        instructionsEditor = new javax.swing.JEditorPane();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        instructionsPane1.setBackground(new java.awt.Color(255, 255, 255));
        instructionsPane1.setPreferredSize(new java.awt.Dimension(1050, 450));

        jLabel1.setFont(new java.awt.Font("Bell MT", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 102));
        jLabel1.setText("Please specify the PSA Civil Registry System Outlet where you want to set an appointment.");
        jLabel1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 102), 3, true));

        jPanel2.setBackground(new java.awt.Color(194, 209, 220));
        jPanel2.setPreferredSize(new java.awt.Dimension(1227, 219));

        jComboBox1.setBackground(new java.awt.Color(255, 255, 255));
        jComboBox1.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-- Choose a Region --", "NCR", "BARMM", "CAR", "CARAGA", "Region I", "Region II", "Region III", "Region IV-A", "MIMAROPA Region", "Region V ", "Region VI", "Region VII", "Region VIII", "Region IX", "Region X", "Region XI", "Region XII", "Negros Island Region" }));
        jComboBox1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 102), 3, true));
        jComboBox1.setMinimumSize(new java.awt.Dimension(685, 31));
        jComboBox1.setPreferredSize(new java.awt.Dimension(685, 31));
        jComboBox1.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                jComboBox1ItemStateChanged(evt);
            }
        });
        jComboBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox1ActionPerformed(evt);
            }
        });

        jComboBox2.setBackground(new java.awt.Color(255, 255, 255));
        jComboBox2.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " " }));
        jComboBox2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 102), 3, true));
        jComboBox2.setMinimumSize(new java.awt.Dimension(685, 31));
        jComboBox2.setPreferredSize(new java.awt.Dimension(685, 31));
        jComboBox2.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                jComboBox2ItemStateChanged(evt);
            }
        });
        jComboBox2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(51, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 1148, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, 1148, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(31, 31, 31))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(14, Short.MAX_VALUE))
        );

        jButton1.setBackground(new java.awt.Color(204, 204, 204));
        jButton1.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        jButton1.setForeground(new java.awt.Color(0, 0, 0));
        jButton1.setText("Back");
        jButton1.setPreferredSize(new java.awt.Dimension(72, 29));
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setBackground(new java.awt.Color(204, 204, 204));
        jButton2.setFont(new java.awt.Font("Bell MT", 0, 18)); // NOI18N
        jButton2.setForeground(new java.awt.Color(0, 0, 0));
        jButton2.setText("Next");
        jButton2.setPreferredSize(new java.awt.Dimension(72, 29));
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        instructionsScrollPane.setBackground(new java.awt.Color(255, 255, 255));

        instructionsEditor.setEditable(false);
        instructionsEditor.setBackground(new java.awt.Color(194, 209, 220));
        instructionsEditor.setBorder(null);
        instructionsEditor.setContentType("text/html"); // NOI18N
        instructionsEditor.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        instructionsScrollPane.setViewportView(instructionsEditor);

        javax.swing.GroupLayout instructionsPane1Layout = new javax.swing.GroupLayout(instructionsPane1);
        instructionsPane1.setLayout(instructionsPane1Layout);
        instructionsPane1Layout.setHorizontalGroup(
            instructionsPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, instructionsPane1Layout.createSequentialGroup()
                .addGap(17, 136, Short.MAX_VALUE)
                .addGroup(instructionsPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(instructionsPane1Layout.createSequentialGroup()
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(1060, 1060, 1060)
                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(instructionsPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(instructionsScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 1230, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 1230, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 1230, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(128, 128, 128))
        );
        instructionsPane1Layout.setVerticalGroup(
            instructionsPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(instructionsPane1Layout.createSequentialGroup()
                .addGap(49, 49, 49)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(instructionsScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 345, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 30, Short.MAX_VALUE)
                .addGroup(instructionsPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(instructionsPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 1494, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(instructionsPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 700, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        Purpose back = new Purpose();
        back.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed

        if (jComboBox1.getSelectedIndex() <= 0) {
            JOptionPane.showMessageDialog(this, "Please choose a region!");
            return;
        }

        if (jComboBox2.getSelectedIndex() <= 0) {
            JOptionPane.showMessageDialog(this, "Please choose an outlet!");
            return;
        }

        String region = jComboBox1.getSelectedItem().toString();
        String outlet = jComboBox2.getSelectedItem().toString();

        if (data == null) {
            data = new AppointmentData();
        }
        data.outlet = outlet;

        try {
            FileWriter writer = new FileWriter("Appointment.txt", true);

            writer.write("Region: " + region + "\n");
            writer.write("Outlet: " + outlet + "\n");

            JOptionPane.showMessageDialog(this, "Region and outlet saved successfully!");

            PersonalInfo next = new PersonalInfo(data, scheduleManager);
            next.setVisible(true);
            this.dispose();

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving file!");
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed


    }//GEN-LAST:event_jComboBox1ActionPerformed

    private void jComboBox2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox2ActionPerformed

    private void jComboBox1ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jComboBox1ItemStateChanged

        if (evt.getStateChange() == java.awt.event.ItemEvent.SELECTED) {

            // Clear previous outlets
            jComboBox2.removeAllItems();

            // Default selection
            jComboBox2.addItem(" -- Choose Outlet --");

            // Get selected region
            String region = jComboBox1.getSelectedItem().toString();

            switch (region) {

                case "NCR":
                    addOutlets(
                            "PSA CRS Outlet East Avenue",
                            "PSA CRS Outlet Makati",
                            "PSA CRS Outlet North Caloocan",
                            "PSA CRS Outlet Muntinlupa",
                            "PSA CRS Outlet Valenzuela"
                    );
                    break;

                case "BARMM":
                    addOutlets(
                            "PSA CRS Outlet Cotabato City",
                            "PSA CRS Outlet Bongao Tawitawi",
                            "PSA CRS Outlet Marawi City"
                    );
                    break;

                case "CAR":
                    addOutlets(
                            "PSA CRS Outlet Baguio City",
                            "PSA CRS Outlet Abra",
                            "PSA CRS Outlet Tabuk City, Kalinga",
                            "PSA CRS Outlet Mobile UP Baguio",
                            "PSA CRS Outlet Luna, Apayao"
                    );
                    break;

                case "CARAGA":
                    addOutlets(
                            "PSA CRS Outlet Butuan City, Agusan Del Norte",
                            "PSA CRS Outlet Surigao City",
                            "PSA CRS Outlet Tandag city, Surigao Del Sur",
                            "PSA CRS Outlet San Francisco Agusan Del Sur"
                    );
                    break;

                case "Region I":
                    addOutlets(
                            "PSA CRS Outlet City of San Fernando, La Union",
                            "PSA CRS Outlet Calasiao, Pangasinan",
                            "PSA CRS Outlet Vigan",
                            "PSA CRS Outlet Ilocos Norte",
                            "PSA CRS Outlet Rosales Pangasinan",
                            "PSA CRS Outlet Candon, Ilocos Sur"
                    );
                    break;

                case "Region II":
                    addOutlets(
                            "PSA CRS Outlet Bayombong, Nueva Vizcaya",
                            "PSA CRS Outlet Tuguegarao City",
                            "PSA CRS Outlet Quirino",
                            "PSA CRS Outlet Isabela"
                    );
                    break;

                case "Region III":
                    addOutlets(
                            "PSA CRS Outlet San Fernando, Pampanga",
                            "PSA CRS Outlet Cabanatuan City, Nueva Ecija",
                            "PSA CRS Outlet Olongapo",
                            "PSA CRS Outlet Tarlac City, Tarlac",
                            "PSA CRS Outlet Aurora",
                            "PSA CRS Outlet Bulacan"
                    );
                    break;

                case "Region IV-A":
                    addOutlets(
                            "PSA CRS Outlet Lipa City, Batangas",
                            "PSA CRS Outlet Lucena City, Quezon",
                            "PSA CRS Outlet Cavite",
                            "PSA CRS Outlet Antipolo Rizal",
                            "PSA CRS Outlet San Pablo"
                    );
                    break;

                case "MIMAROPA Region":
                    addOutlets(
                            "PSA CRS Outlet Calapan",
                            "PSA CRS Outlet Mamburao",
                            "PSA CRS Outlet Odiongan",
                            "PSA CRS Outlet Boac, Marinduque",
                            "PSA CRS Outlet Puerte Prencesa"
                    );
                    break;

                case "Region V":
                    addOutlets(
                            "PSA CRS Outlet Legaspi City, Albay",
                            "PSA CRS Outlet Naga City",
                            "PSA CRS Outlet Masbate",
                            "PSA CRS Outlet Virac",
                            "PSA CRS Outlet Sorsogon City, Sorsogon",
                            "PSA CRS Outlet Daet"
                    );
                    break;

                case "Region VI":
                    addOutlets(
                            "PSA CRS Iloilo City, Iloilo",
                            "PSA CRS Outlet Kalibo",
                            "PSA CRS Outlet Antique",
                            "PSA CRS Outlet Capiz"
                    );
                    break;

                case "Region VII":
                    addOutlets(
                            "PSA CRS Outlet Cebu",
                            "PSA CRS Outlet Tagbilaran"
                    );
                    break;

                case "Region VIII":
                    addOutlets(
                            "PSA CRS Outlet Tacloban City, Leyte",
                            "PSA CRS Outlet Catbalogan",
                            "PSA CRS Outlet Catarman",
                            "PSA CRS Outlet Borongan",
                            "PSA CRS Outlet Maasin City",
                            "PSA CRS Outlet Nval, Biliran"
                    );
                    break;

                case "Region IX":
                    addOutlets(
                            "PSA CRS Outlet Zamboanga City",
                            "PSA CRS Outlet Dipolog City",
                            "PSA CRS Outlet Pagadian City",
                            "PSA CRS Outlet Ipil",
                            "PSA CRS Outlet Sulu"
                    );
                    break;

                case "Region X":
                    addOutlets(
                            "PSA CRS Outlet Cagayan De Oro City, Misamis Oriental",
                            "PSA CRS Outlet Malaybalay City",
                            "PSA CRS Outlet Iligan City",
                            "PSA CRS Outlet Ozamis",
                            "PSA CRS Outlet Mambajao, Camiguin"
                    );
                    break;

                case "Region XI":
                    addOutlets(
                            "PSA CRS Outlet Davao City",
                            "PSA CRS Outlet Tagum",
                            "PSA CRS Outlet Digos",
                            "PSA CRS Outlet Mati City",
                            "PSA CRS Outlet Malita, Davao Occidental",
                            "PSA CRS Outlet Nabunturan, Davao De Oro"
                    );
                    break;

                case "Region XII":
                    addOutlets(
                            "PSA CRS Outlet General Santos City, South Cotabato",
                            "PSA CRS Outlet Kidapawan city",
                            "PSA CRS Outlet Tacurong City, Sultan Kudarat",
                            "PSA CRS Outlet Koronadal"
                    );
                    break;

                case "Negros Island Region":
                    addOutlets(
                            "PSA CRS Outlet Bacolod City",
                            "PSA CRS Outlet Dumaguete City",
                            "PSA CRS Outlet Kabankalan City Lgu Operated"
                    );
                    break;

                default:
                    break;
            }

            // Show or hide outlet dropdown
            if (jComboBox1.getSelectedIndex() > 0) {
                jComboBox2.setVisible(true);
            } else {
                jComboBox2.setVisible(false);
            }

            // Refresh container
            instructionsPane1.revalidate();
            instructionsPane1.repaint();

        }

    }

// Helper method for adding outlets
    private void addOutlets(String... outlets) {

        for (String outlet : outlets) {
            jComboBox2.addItem(outlet);
        }


    }//GEN-LAST:event_jComboBox1ItemStateChanged

    private void jComboBox2ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jComboBox2ItemStateChanged


    }//GEN-LAST:event_jComboBox2ItemStateChanged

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
            java.util.logging.Logger.getLogger(ChooseRegion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ChooseRegion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ChooseRegion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ChooseRegion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ChooseRegion().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JEditorPane instructionsEditor;
    private javax.swing.JPanel instructionsPane1;
    private javax.swing.JScrollPane instructionsScrollPane;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel2;
    // End of variables declaration//GEN-END:variables
}
