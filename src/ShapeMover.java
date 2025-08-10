import javax.swing.*;
import java.awt.*;
import java.lang.reflect.Proxy;

public class ShapeMover extends JPanel {
  private MovingEllipseProxy proxy;
  private ShapePanel shapePanel;
 

  public ShapeMover() {
    super(new BorderLayout());
    
    
    
    
    proxy = new MovingEllipseProxy();
    shapePanel = new ShapePanel(proxy);
    this.add(shapePanel, BorderLayout.CENTER);
    JPanel controls = new JPanel(new GridLayout(0,1));
    
    MoveButtonRow row= new MoveButtonRow(proxy, shapePanel);
    
    controls.add(row);
    
    controls.add(new QuitButton());
    this.add(controls,BorderLayout.SOUTH);
  }

} // end of class ShapeMover
