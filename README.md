# Moving-color-ellipse

Moving-color-ellipse is a Java Swing application that showcases interactive shape manipulation and clean object-oriented design. The project enables users to move colored ellipses around a panel using directional buttons, select shapes with mouse clicks, and exit the application via a dedicated button.

## Features

- **Interactive Shape Movement**: Move the selected ellipse up, down, left, or right with intuitive buttons.
- **Multiple Selectable Shapes**: Click to select which ellipse you want to control.
- **Smart Shape Architecture**: Shapes are implemented using containment and delegation, encapsulating color, size, and movement logic.
- **Object-Oriented Structure**: Implements proxies, listeners, and abstract classes to clearly separate concerns.
- **Graphical User Interface**: Built using standard Java Swing components.

## Architecture

- **App**: The main JFrame that initializes the UI for Moving-color-ellipse.
- **ShapeMover**: The central JPanel that hosts control buttons and the drawing area.
- **ShapePanel**: Handles drawing ellipses and mouse events for selection.
- **MovingEllipse & MovingEllipseProxy**: Encapsulate ellipse movement logic and proxy-based selection.
- **ColorShape & ColorEllipse**: Abstract and concrete classes for colored, drawable shapes.
- **MoveButtonRow & Directional Buttons**: UI components for moving shapes, each with its own event listener.
- **QuitButton**: Safely exits the application.

## Example Usage

When you run Moving-color-ellipse, you'll see two colored ellipses (circles). Use the direction buttons to move the currently selected ellipse by 25 pixels in the chosen direction. Click on either ellipse to select it. Press "Quit" to exit.

## How It Works

- **Selection**: Mouse clicks determine which ellipse is controlled via a proxy.
- **Movement**: Directional buttons trigger movement logic in the proxy, updating the ellipse’s position.
- **Drawing**: Ellipses are rendered with customizable colors, borders, and fill.
- **Extensibility**: The modular design allows easy addition of new shapes or controls.

## Getting Started

1. Ensure you have Java and Swing libraries installed. (The required dependencies are included in the `lib` folder of this repository.)
2. Compile and run `App.java`.
3. Interact with the GUI using the features described above.
