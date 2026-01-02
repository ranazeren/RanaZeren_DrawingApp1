# 🎨 Drawing Application (Java Swing)

## Overview
This project is a Java Swing–based drawing application developed to practice **Object-Oriented Programming (OOP)** and **event-driven GUI design**.  
Users can draw basic shapes interactively using the mouse and manage drawings with additional tools.

---

## Features
- Draw **Line, Rectangle, and Oval** using mouse actions  
- **Color chooser** support  
- **Persistent drawing** after repaint  
- **Undo** and **Clear** operations  
- **Filled / Outline** drawing mode  
- **Save drawing as PNG**  
- **Status bar** showing mouse coordinates and active tool  

---

## OOP Design
- **MyShape** is an abstract base class defining common properties and the `draw(Graphics g)` method  
- **MyLine**, **MyRectangle**, and **MyOval** extend `MyShape`  
- **DrawingPanel** handles mouse events and stores shapes in `ArrayList<MyShape>`  
- **DrawingFrame** manages the main application window and GUI controls  

This design applies **abstraction, inheritance, and polymorphism**.

---

## Drawing Logic
- **Mouse pressed:** starting point is recorded  
- **Mouse dragged:** preview shape is updated  
- **Mouse released:** shape is added to the list  

All shapes are redrawn in `paintComponent(Graphics g)` to maintain drawing persistence.

---

## GUI Components
- **Control Panel:** shape selector, color chooser, fill toggle, undo, clear, save  
- **Drawing Panel:** main drawing canvas  
- **Status Bar:** mouse coordinates and active tool  

---

## Bonus Features
- Undo last shape  
- Filled / outline toggle  
- Save drawing as PNG  
- Real-time status bar  

---

## ScreenShot
<img width="1101" height="737" alt="image" src="https://github.com/user-attachments/assets/b3c43ad2-c77e-4534-8bd2-b500a011484b" />
<img width="1103" height="750" alt="image" src="https://github.com/user-attachments/assets/a0dbb950-f301-4902-bc3b-c40421d44575" />




