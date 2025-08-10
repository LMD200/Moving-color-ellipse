
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ShapePanel extends JPanel {
  private MovingEllipse  _one, _two;
  private MovingEllipseProxy _proxy;
  public ShapePanel(MovingEllipseProxy proxy) {
    super(null, true);
    this.setBackground(java.awt.Color.blue);
    this.setSize(new Dimension(250,250));
    this.setPreferredSize(new Dimension(700,500));
    _one = new MovingEllipse(java.awt.Color.yellow);
    _one.setLocation(50, 50);
    _two = new MovingEllipse(java.awt.Color.green);
    _two.setLocation(150, 50);
    // put a default shape in the proxy
    
    
    this._proxy =proxy;
    proxy.setMovingEllipse(_one);
  
    this.addMouseListener(new ClickListener()); 
   }
    public void paintComponent(Graphics g) {
       super.paintComponent(g);
       Graphics2D brush = (Graphics2D) g;
       
       _one.draw(brush);
       _one.fill(brush);
       
        _two.draw(brush);
       _two.fill(brush);
    }
    private class ClickListener implements MouseListener{
    	
        
     //find out which shape mouse clicked on
     //note: this listener uses the event record
    public void mouseClicked(MouseEvent e){
    	
    	if (_one.contains(e.getPoint()))
    		
    		_proxy.setMovingEllipse(_one);
    	else if (_two.contains(e.getPoint()))
    		
    		_proxy.setMovingEllipse(_two);
    		
    		
    	
    //when you click on the Ellipse either one or two you will set it as the current ellipse in the proxy
    	
    	
    }//leave these empty
   public void mousePressed(MouseEvent e){}
   public void mouseReleased(MouseEvent e){}
   public void mouseEntered(MouseEvent e){}
   public void mouseExited(MouseEvent e){}
}//end of ClickListener inner class

}