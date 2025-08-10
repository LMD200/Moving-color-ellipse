
public class MovingEllipseProxy {
	
	
	private MovingEllipse movingEllipse;
	
	
	public void setMovingEllipse(MovingEllipse movingE) {
		
		this.movingEllipse = movingE;
	
		
	}
	
	
	public void moveDown() {
		movingEllipse.moveDown();
	}

	  public void moveUp() {
		  movingEllipse.moveUp();
		  
	 }
	 public void moveLeft() {
		 movingEllipse.moveLeft();
	 }
	 public void moveRight() {
		 movingEllipse.moveRight();
		 
	 }

}
