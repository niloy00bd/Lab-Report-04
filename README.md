# Lab-Report-04

## 📖 Introduction
This project is a simple Java Swing application that demonstrates **event-driven GUI programming**. The program creates a window with two buttons—**“Draw Circle”** and **“Clear”**—and a drawing panel.  
- Clicking **“Draw Circle”** draws a filled circle at a random position inside the panel.  
- Clicking **“Clear”** removes all drawings, restoring the panel to blank.  

The application showcases the use of **Swing components**, **event handling with ActionListener**, and **custom drawing with paintComponent()**.

---

## 🎯 Objectives
- Learn the basics of Java Swing GUI development.  
- Implement event handling using the `ActionListener` interface.  
- Demonstrate custom drawing with the `Graphics` class.  
- Apply randomization for dynamic placement of shapes.  
- Understand how `repaint()` updates the GUI after state changes.  

---

## ⚙️ Requirements
- **Java Development Kit (JDK)** version 8 or higher.  
- Any Java IDE (e.g., IntelliJ IDEA, Eclipse, NetBeans) or text editor with command-line compilation.  

---

## 🚀 How to Run
1. Save the program as `CircleDraw.java`.  
2. Compile the program:
   ```bash
   javac CircleDraw.java
   ```
3. Run the program:
   ```bash
   java CircleDraw
   ```
4. A window will appear with two buttons and a blank panel.  
   - Click **“Draw Circle”** → A red circle appears at a random position.  
   - Click **“Clear”** → The panel resets to blank.  

---

## 🧩 Theory
- **Swing Framework**: Provides GUI components (`JFrame`, `JPanel`, `JButton`).  
- **Event Handling**: Implemented via `ActionListener` to respond to button clicks.  
- **Custom Drawing**: Achieved by overriding `paintComponent(Graphics g)` in `JPanel`.  
- **Randomization**: `Random` class generates random `(x, y)` coordinates for circle placement.  
- **Repaint Cycle**: `repaint()` triggers `paintComponent()` to refresh the panel.  

---

## 📜 Algorithm
1. Create a `JFrame` window.  
2. Add a `JPanel` for drawing and two `JButton` components.  
3. Attach `ActionListener` to buttons:  
   - **Draw Circle** → Generate random `(x, y)` and call `repaint()`.  
   - **Clear** → Reset flag and call `repaint()`.  
4. Override `paintComponent()` to draw a circle if the flag is true.  
5. Display the window and wait for user interaction.  

---

## 📊 UML Class Diagram
```
+-----------------------+
|   SimpleCircleDrawer  |
+-----------------------+
| - drawButton: JButton |
| - clearButton: JButton|
| - drawingPanel: JPanel|
| - x: int              |
| - y: int              |
| - radius: int         |
| - hasCircle: boolean  |
| - random: Random      |
+-----------------------+
| + SimpleCircleDrawer()|
| + main(String[]): void|
+-----------------------+
```

---

## 🔎 Analysis and Discussion
The program demonstrates the **core principles of event-driven GUI programming** in Java.  
- `ActionListener` captures user interactions.  
- `paintComponent()` enables custom graphics rendering.  
- Randomization ensures dynamic placement of circles.  
- `repaint()` is essential for refreshing the panel after state changes.  

Challenges faced included understanding how event handling connects to GUI updates and how `paintComponent()` interacts with `repaint()`. Through practice, these concepts became clearer, reinforcing the importance of hands-on experimentation in learning GUI programming.

---

## ✅ Conclusion
This project provided valuable experience in building a basic GUI application with Java Swing. It highlighted the importance of separating layout, event handling, and drawing logic. With further practice, this foundation can be extended to support multiple shapes, user-controlled parameters, or more complex interactive applications.
