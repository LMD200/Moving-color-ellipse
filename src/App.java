
import javax.swing.*;
public class App extends JFrame {
  private ShapeMover _shapeMover;
  public App() {
    super("Shape Mover!");
    this.setDefaultCloseOperation(EXIT_ON_CLOSE);

    _shapeMover = new ShapeMover();
    this.add(_shapeMover);
    this.pack();
    this.setVisible(true);
  }
  public static void main( String[] argv ) {
    App app = new App();
  }
} // end of class App