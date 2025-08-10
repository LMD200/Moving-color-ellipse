

public class MoveUpButton extends javax.swing.JButton {
    private MovingEllipseProxy proxy;
    private ShapePanel panel;
    public MoveUpButton(String name, MovingEllipseProxy proxy, ShapePanel panel){
        super(name);
        this.proxy = proxy;
        this.panel = panel;
        this.addActionListener(new MoveUpListener());
}
private class MoveUpListener implements   java.awt.event.ActionListener {
        public void actionPerformed(java.awt.event.ActionEvent e) {
        	proxy.moveUp();
            panel.repaint();
        }
    }
}
