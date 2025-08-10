
import javax.swing.*;
public class MovingEllipse extends ColorEllipse {
//  private MovingEllipseProxy _movingEllipseProxy;
  public MovingEllipse(java.awt.Color c) {
    super(c,c);
  
    this.setSize(50,50);
  }
  public void react() {
 
  }
  public void moveDown() {
	  int newY = this.getY() + 25;
    this.setLocation(this.getX(), newY);
  }
  public void moveUp() {
    int newY = this.getY() - 25;
	  this.setLocation(this.getX(), newY);
 }
 public void moveLeft() {
    int newX = this.getX() - 25;
	  this.setLocation(newX, this.getY());
 }
 public void moveRight() {
	   int newX = this.getX() + 25;
    this.setLocation(newX, this.getY());
 }
} // end of class MovingEllipse

