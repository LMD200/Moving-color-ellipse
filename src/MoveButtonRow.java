import javax.swing.JPanel;

public class MoveButtonRow extends JPanel {
	
	
	public MoveButtonRow(MovingEllipseProxy proxy, ShapePanel panel) {
		
		super();
		this.add(new MoveDownButton("MoveDown",proxy, panel)); 
		this.add(new MoveUpButton("MoveUp",proxy, panel));
		this.add(new MoveLeftButton("MoveLeft",proxy, panel));
		this.add(new MoveRightButton("MoveRight",proxy, panel));
		
		
		
	}

}
