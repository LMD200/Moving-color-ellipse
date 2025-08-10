
public class MoveDownButton extends javax.swing.JButton {
	private MovingEllipseProxy proxy;
    private ShapePanel panel;
    public MoveDownButton(String name,MovingEllipseProxy proxy, ShapePanel panel){
        super(name);
     
        this.panel = panel;
        
        this.proxy = proxy;
        this.addActionListener(new MoveDownListener());
}
private class MoveDownListener implements   java.awt.event.ActionListener {
        public void actionPerformed(java.awt.event.ActionEvent e) {
        	
        	proxy.moveDown();
        	panel.repaint();
           
        }
    }
}
