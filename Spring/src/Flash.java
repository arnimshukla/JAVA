
import java.awt.Color;

public class Flash extends javax.swing.JFrame implements Runnable {

    public Flash() {
        initComponents();
        
        Thread thread=new Thread(this);
        thread.start();
        jProgressBar1.setForeground(new Color(13,111,148,255));
    }

    @Override
    public void run() 
    {
     try
     {
         for(int i=jProgressBar1.getMinimum();i<=jProgressBar1.getMaximum();i++)
         {
             jProgressBar1.setValue(i);
            Thread.sleep(20);
         } 
         
         new login().setVisible(true);
         dispose();
        }
     catch(Exception ex)
     {
         ex.printStackTrace();
     }
    }
    
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel3 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jProgressBar1 = new javax.swing.JProgressBar();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setCursor(new java.awt.Cursor(java.awt.Cursor.SE_RESIZE_CURSOR));
        setUndecorated(true);
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setFont(new java.awt.Font("Segoe UI Emoji", 1, 18)); // NOI18N
        jLabel3.setText("version 1.0");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 180, 120, 50));

        jLabel2.setFont(new java.awt.Font("Segoe UI Emoji", 1, 60)); // NOI18N
        jLabel2.setText("placify");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 120, 230, 90));

        jProgressBar1.setBackground(new java.awt.Color(51, 51, 51));
        jProgressBar1.setForeground(new java.awt.Color(255, 255, 255));
        getContentPane().add(jProgressBar1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 750, 10));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/HD-wallpaper-abstract-blue-lines.jpg"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -50, 750, 370));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents
    public static void main(String args[]) {
       

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Flash().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JProgressBar jProgressBar1;
    // End of variables declaration//GEN-END:variables
}
