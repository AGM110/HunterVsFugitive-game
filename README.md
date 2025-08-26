# 🎯 Hunting Game – Fugitive vs Hunters

## 📌 Overview
**Hunting Game** is a two-player, turn-based strategy game implemented in Java.  
The game is played on an **n × n board** where:
- The **Fugitive** starts at the center of the board.  
- The **Hunters** start at each corner of the board.  

Players take turns moving their pieces **one step at a time**.  
- The **Fugitive’s goal**: escape and avoid being trapped.  
- The **Hunters’ goal**: surround and capture the fugitive within **4n moves**.  

If the fugitive is trapped → **Hunters win**.  
If the fugitive survives beyond the move limit → **Draw**.  

---

## ✨ Features
- 🔢 **Board size selection** → Choose from 3×3, 5×5, or 7×7 boards.  
- 🎮 **Turn-based movement** → Fugitive vs Hunter (4 hunter pieces).  
- ⛔ **Collision rules** → Pieces cannot move onto each other’s squares.  
- 🏆 **Automatic win detection** → Declares the winner via a message box.  
- 🔄 **Auto-restart** → A new game begins automatically after one finishes.  
- 🖥️ **Built in IntelliJ IDEA** → Fully runnable with one click.  

---

## 🚀 Running the Project in IntelliJ IDEA
1. Open **IntelliJ IDEA**.  
2. Select **File → Open** and choose the project folder.  
3. Mark the `src/` folder as a **Source Root**:  
   *(Right-click → Mark Directory as → Sources Root)*  
4. Open `Main.java` (contains the `public static void main` method).  
5. Click **Run ▶** to start the game.  

---

## 🛠️ Tech Stack
- **Language**: Java  
- **IDE**: IntelliJ IDEA  
- **UI**: Swing / AWT (for message boxes)  
