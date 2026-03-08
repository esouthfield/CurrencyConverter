package currencyconvert;
import javax.swing.JOptionPane;

public class currencyconverter extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(currencyconverter.class.getName());

    public currencyconverter() {
        initComponents();
    }
   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        siclabel = new javax.swing.JLabel();
        sictext = new javax.swing.JComboBox<>();
        amountlabel = new javax.swing.JLabel();
        amounttext = new javax.swing.JTextField();
        outputcurrencylabel = new javax.swing.JLabel();
        outputcurrencytext = new javax.swing.JComboBox<>();
        convertbutton = new javax.swing.JButton();
        convertedamountlabel = new javax.swing.JLabel();
        convertedamounttext = new javax.swing.JTextField();
        clearbutton = new javax.swing.JButton();
        exitbutton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        siclabel.setText("Select the input currency:");

        sictext.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "British Pound", "Euro", "US Dollar", "Japanese Yen", "Chinese Yuan" }));

        amountlabel.setText("Enter the amount:");

        outputcurrencylabel.setText("Select the output currency:");

        outputcurrencytext.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "British Pound", "Euro", "US Dollar", "Japanese Yen", "Chinese Yuan" }));

        convertbutton.setText("Convert");
        convertbutton.addActionListener(this::convertbuttonActionPerformed);

        convertedamountlabel.setText("Converted amount:");

        clearbutton.setText("Clear");
        clearbutton.addActionListener(this::clearbuttonActionPerformed);

        exitbutton.setText("Exit");
        exitbutton.addActionListener(this::exitbuttonActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(41, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(siclabel)
                            .addComponent(amountlabel))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(sictext, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(amounttext, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(outputcurrencylabel)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(outputcurrencytext, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(convertedamountlabel)
                        .addGap(36, 36, 36)
                        .addComponent(convertedamounttext, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(86, 86, 86)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(exitbutton)
                            .addComponent(clearbutton))))
                .addGap(32, 32, 32))
            .addGroup(layout.createSequentialGroup()
                .addGap(128, 128, 128)
                .addComponent(convertbutton)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(siclabel)
                    .addComponent(sictext, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(amountlabel)
                    .addComponent(amounttext, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(outputcurrencylabel)
                    .addComponent(outputcurrencytext, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(convertbutton)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(convertedamountlabel)
                    .addComponent(convertedamounttext, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(clearbutton)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(exitbutton)
                .addGap(8, 8, 8))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void exitbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exitbuttonActionPerformed
        System.exit(0);
    }//GEN-LAST:event_exitbuttonActionPerformed

    private void clearbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearbuttonActionPerformed
        sictext.setSelectedIndex(0);       
        outputcurrencytext.setSelectedIndex(0);
        amounttext.setText("");
        convertedamounttext.setText("");
    }//GEN-LAST:event_clearbuttonActionPerformed
 
    private void convertbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_convertbuttonActionPerformed
        
        Double total;
        Double amount = Double.parseDouble(amounttext.getText());
        
        switch (sictext.getSelectedItem().toString()) {                        
            case "British Pound":                
                switch (outputcurrencytext.getSelectedItem().toString()) {                   
                    case "British Pound":
                        total = amount;   
                        String displaypound = String.valueOf(total);
                        convertedamounttext.setText(displaypound);
                        break;                    
                    case "Euro":
                        total = amount * 1.16;   
                        String displayeuro = String.valueOf(total);
                        convertedamounttext.setText(displayeuro);
                        break; 
                    case "US Dollar":
                        total = amount * 1.34;   
                        String displaydollar = String.valueOf(total);
                        convertedamounttext.setText(displaydollar);
                        break;     
                    case "Japanese Yen":
                        total = amount * 211.02;   
                        String displayyen = String.valueOf(total);
                        convertedamounttext.setText(displayyen);
                        break;     
                    case "Chinese Yuan":
                        total = amount * 9.20;   
                        String displayyuan = String.valueOf(total);
                        convertedamounttext.setText(displayyuan);
                        break;    
                }
                
            case "Euro":                
                switch (outputcurrencytext.getSelectedItem().toString()) {                   
                    case "Euro":
                        total = amount;   
                        String displayeuro = String.valueOf(total);
                        convertedamounttext.setText(displayeuro);
                        break;                    
                    case "British Pound":
                        total = amount * 0.87;   
                        String displaypound = String.valueOf(total);
                        convertedamounttext.setText(displaypound);
                        break; 
                    case "US Dollar":
                        total = amount * 1.16;   
                        String displaydollar = String.valueOf(total);
                        convertedamounttext.setText(displaydollar);
                        break;     
                    case "Japanese Yen":
                        total = amount * 182.70;   
                        String displayyen = String.valueOf(total);
                        convertedamounttext.setText(displayyen);
                        break;     
                    case "Chinese Yuan":
                        total = amount * 7.97;   
                        String displayyuan = String.valueOf(total);
                        convertedamounttext.setText(displayyuan);
                        break;
                }
                
            case "US Dollar":                
                switch (outputcurrencytext.getSelectedItem().toString()) {                   
                    case "US Dollar":
                        total = amount;   
                        String displaydollar = String.valueOf(total);
                        convertedamounttext.setText(displaydollar);
                        break;                    
                    case "British Pound":
                        total = amount * 0.75;   
                        String displaypound = String.valueOf(total);
                        convertedamounttext.setText(displaypound);
                        break; 
                    case "Euro":
                        total = amount * 0.87;   
                        String displayeuro = String.valueOf(total);
                        convertedamounttext.setText(displayeuro);
                        break;     
                    case "Japanese Yen":
                        total = amount * 158.05;   
                        String displayyen = String.valueOf(total);
                        convertedamounttext.setText(displayyen);
                        break;     
                    case "Chinese Yuan":
                        total = amount * 6.90;   
                        String displayyuan = String.valueOf(total);
                        convertedamounttext.setText(displayyuan);
                        break; 
                }
                
            case "Japanese Yen":                
                switch (outputcurrencytext.getSelectedItem().toString()) {                   
                    case "Japanese Yen":
                        total = amount;   
                        String displayyen = String.valueOf(total);
                        convertedamounttext.setText(displayyen);
                        break;                    
                    case "British Pound":
                        total = amount * 0.0047;   
                        String displaypound = String.valueOf(total);
                        convertedamounttext.setText(displaypound);
                        break; 
                    case "Euro":
                        total = amount * 0.0055;   
                        String displayeuro = String.valueOf(total);
                        convertedamounttext.setText(displayeuro);
                        break;     
                    case "US Dollar":
                        total = amount * 0.0063;   
                        String displaydollar = String.valueOf(total);
                        convertedamounttext.setText(displaydollar);
                        break;     
                    case "Chinese Yuan":
                        total = amount * 0.044;   
                        String displayyuan = String.valueOf(total);
                        convertedamounttext.setText(displayyuan);
                        break; 
                }    
                
            case "Chinese Yuan":                
                switch (outputcurrencytext.getSelectedItem().toString()) {                   
                    case "Chinese Yuan":
                        total = amount;   
                        String displayyuan = String.valueOf(total);
                        convertedamounttext.setText(displayyuan);
                        break;                    
                    case "British Pound":
                        total = amount * 0.11;   
                        String displaypound = String.valueOf(total);
                        convertedamounttext.setText(displaypound);
                        break; 
                    case "Euro":
                        total = amount * 0.13;   
                        String displayeuro = String.valueOf(total);
                        convertedamounttext.setText(displayeuro);
                        break;     
                    case "US Dollar":
                        total = amount * 0.14;   
                        String displaydollar = String.valueOf(total);
                        convertedamounttext.setText(displaydollar);
                        break;     
                    case "Japanese Yen":
                        total = amount * 22.92;   
                        String displayyen = String.valueOf(total);
                        convertedamounttext.setText(displayyen);
                        break; 
                }    
                break;
        }
    }//GEN-LAST:event_convertbuttonActionPerformed
   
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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new currencyconverter().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel amountlabel;
    private javax.swing.JTextField amounttext;
    private javax.swing.JButton clearbutton;
    private javax.swing.JButton convertbutton;
    private javax.swing.JLabel convertedamountlabel;
    private javax.swing.JTextField convertedamounttext;
    private javax.swing.JButton exitbutton;
    private javax.swing.JLabel outputcurrencylabel;
    private javax.swing.JComboBox<String> outputcurrencytext;
    private javax.swing.JLabel siclabel;
    private javax.swing.JComboBox<String> sictext;
    // End of variables declaration//GEN-END:variables
}
