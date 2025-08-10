public class MoveLeftButton extends javax.swing.JButton {
    private MovingEllipseProxy proxy;
    private ShapePanel panel;
    public MoveLeftButton(String name,  MovingEllipseProxy proxy, ShapePanel panel){
        super(name);
        this.proxy = proxy;
        this.panel = panel;
        this.addActionListener(new   MoveLeftListener());
}
private class MoveLeftListener implements   java.awt.event.ActionListener {
        public void actionPerformed(java.awt.event.ActionEvent e) {
            proxy.moveLeft();
            panel.repaint();
        }
    }
}
