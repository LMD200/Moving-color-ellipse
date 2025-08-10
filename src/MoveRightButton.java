public class MoveRightButton extends javax.swing.JButton {
  
    private ShapePanel panel;
    
    private MovingEllipseProxy proxy;
    public MoveRightButton(String name,  MovingEllipseProxy proxy, ShapePanel panel){
        super(name);
     
        this.panel = panel;
        this.proxy = proxy;
        this.addActionListener(new   MoveRightListener());
}
private class MoveRightListener implements   java.awt.event.ActionListener {
        public void actionPerformed(java.awt.event.ActionEvent e) {
        	
        	proxy.moveRight();
        	panel.repaint();
           
        }
    }
}
