Christmas Present App

A simple final project for a school Java course. The app opens a GUI window (Java Swing) where you can add Christmas presents, see who each one is for, and track how much money you've spent in total. A running total is shown at the bottom of the window.

The interface is in Finnish.

Requirements
Java JDK 8 or newer. Check your version with java -version and javac -version.
Visual Studio Code (optional) with the Extension Pack for Java from Microsoft.
Project files
File	Description
Front.java	Main class. Builds and opens the GUI window.
Lahja.java	The present (gift) class: product, recipient and price.
FileHelper.java	Loads and saves the present list in lahjalista.txt.
lahjalista.txt	Saved list of presents.
tempCodeRunnerFile.java	Leftover temporary file from the VS Code Code Runner extension. It is not part of the app and does not compile (see below).
How to run

First, clone the repository:

bash
git clone https://github.com/ctSleeping/Christmas-Present-App.git
cd Christmas-Present-App

Important: tempCodeRunnerFile.java contains a stray line of code and will cause a compile error. Delete it before running, or compile only the three app files as shown below.

Option 1: Visual Studio Code
Open the Christmas-Present-App folder in VS Code (File → Open Folder…). Open the folder itself, not a parent folder. The app saves lahjalista.txt in the folder it is run from.
Install the Extension Pack for Java if VS Code asks for it.
Delete tempCodeRunnerFile.java.
Open Front.java.
Click Run above the main method, or press F5.
The present tracker window ("Lahjalista-app") opens.
Option 2: Command line

From inside the Christmas-Present-App folder:

bash
javac -encoding UTF-8 Front.java Lahja.java FileHelper.java
java Front

-encoding UTF-8 makes sure the Finnish letters (ä, ö) show correctly, especially on Windows.

How to use

The window has three fields at the top:

Field	Meaning
Tuotteen nimi	Name of the present
Saaja	Recipient
Hinta	Price in euros
Fill in all three fields.
Click Lisää lahja (Add present).
The present appears in the list (Lahjalista), and the total at the bottom (Kokonaisrahamäärä) updates.
The list is saved to lahjalista.txt automatically. If the file doesn't exist yet, it is created when you add your first present.
Error messages
"Puuttelliset tiedot!" – one or more fields are empty.
"Hinta täytyy olla numero!" – the price isn't a valid number.
Tips
Use a dot for decimals in the price, for example 12.50. A comma (12,50) is rejected.
Don't use commas in the present name or recipient. The save file is comma-separated, so a comma there breaks loading the list next time.
To start a new list, delete lahjalista.txt or move it somewhere else.
You can't edit or remove presents in the app. To do that, edit lahjalista.txt directly while the app is closed. Each line has the format present,recipient,price.
