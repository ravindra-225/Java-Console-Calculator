Java Console Calculator

Overview

This project is a simple console-based calculator implemented in Java. It performs basic arithmetic operations (addition, subtraction, multiplication, and division) using console input/output. The program uses a loop to allow multiple calculations until the user chooses to exit.

Features

Supports four arithmetic operations: addition, subtraction, multiplication, and division.
Handles user input via the Scanner class.

Includes error handling for division by zero.

Provides a menu-driven interface for operation selection.

Allows continuous calculations until the user exits.

Requirements

Java Development Kit (JDK) 8 or higher IDE (e.g., Spring Tool Suite, VS Code, IntelliJ Community Edition) or any text editor

Terminal/Command Prompt for running the program (optional if using IDE)

How to Run

Ensure JDK is installed on your system.

Open the project in Spring Tool Suite:

Import the project via File > Import > General > Existing Projects into Workspace.

Select the project folder and click Finish.


Run the program:

Right-click Calculator.java in Package Explorer.

Select Run As > Java Application.


Follow the on-screen prompts to select an operation and enter numbers.

Usage


Choose an operation by entering a number (1-5):

1: Addition

2: Subtraction

3: Multiplication

4: Division

5: Exit

Enter two numbers when prompted.

The result will be displayed, and the program will loop back to the menu.

Select option 5 to exit the program.

File Structure

src/com/example/Calculator.java: The main Java source code containing the calculator logic.

README.md: This file, explaining the project and how to use it.

Notes

The program uses double for numbers to support decimal inputs.

Division by zero is handled with an error message.

The scanner is properly closed when the program exits.
