 
# 📚 Smart Library Manager: A Tiny Java Console App 🤖

## 🧐 Project Overview
This project is a **minimalist, purely console-based application** built in Core Java. Its primary goal is to simulate the basic operations of a small, local library—specifically managing a collection of books.

It was designed as a hands-on exercise to cement fundamental **Object-Oriented Programming (OOP)** concepts, demonstrating how real-world entities (like a Book) map to **classes** and **objects**, and how they interact within a **package** structure.

---

## ✨ Features (The Cool Stuff)
* **Book Catalogs:** Easily add new book entries, giving them a unique ID.
* **Checkout Logic:** Implement robust logic to **Issue books** based on their ID, ensuring a book isn't double-issued.
* **Check-In Process:** Mark issued books as **Returned**.
* **Inventory View:** A simple command to **Display all books** and their current status (Issued/Available).
* **Minimalist CLI:** A straightforward, no-frills **command-line interface** that gets the job done without any fancy UI dependencies.

---

## 💻 Tech Stack & Developer Toolkit
| Technology | Role | Notes |
| :--- | :--- | :--- |
| **Java (Core)** | Primary language | JDK 17+ is recommended, focusing strictly on basic language features. |
| **Java Collections** | Data Storage | We're leveraging `ArrayList` (via the `List` interface) to manage the book inventory. Simple and effective! |
| **VS Code / IntelliJ** | IDE of Choice | Developed primarily in IntelliJ, but VS Code users should have no issue. |
| **Git & GitHub** | Version Control | Used for tracking changes (obviously 😉). |

---

## ▶ Setup & Getting Started

1.  **Get the Code:**
    ```bash
    git clone [https://github.com/your-username/smart-library-manager.git](https://github.com/your-username/smart-library-manager.git)
    ```
    *(Assuming you replace `your-username/smart-library-manager` with the actual path)*
2.  **Open in IDE:** Load the project into your preferred Java IDE (IntelliJ is great for handling Java package structures automatically).
3.  **Locate Main Entry:** The executable file is located at:
    ```
    src/com/library/Main.java
    ```
4.  **Run:** Execute the `main` method from your IDE. It should launch the interactive command line menu immediately.

---

## 🔬 Testing & Walkthrough Instructions

To properly test the flow and error handling, follow these steps:

1.  **Populate the Library:** Use **Option 1 (Add Book)** several times. Use IDs like `101`, `102`, `103`.
2.  **View Inventory:** Use **Option 4 (Show Books)** to confirm all books are present and marked as `Available`.
3.  **Issue Success:** Use **Option 2 (Issue Book)** with a valid ID (e.g., `102`). Check the output.
4.  **Test Failure (Human Touch):**
    * Attempt to **issue the same book (`102`) again** using Option 2. The system should correctly report that the book is **already issued**.
    * Attempt to issue a book with a **non-existent ID**.
5.  **Return:** Use **Option 3 (Return Book)** with the ID you issued (e.g., `102`).
6.  **Final Check:** Use **Option 4 (Show Books)** one last time. Book `102` should now be marked as `Available` again.

## 📸 Screenshots (Optional)

--- Main Menu ---
1. Add a New Book to Inventory
2. Issue/Checkout a Book
3. Return a Book
4. View All Books
5. Exit Application
Please enter your choice (1-5): 3
Enter Book ID to return: 543
No book found with ID 543 to process the return.

![alt text](<Screenshot 2025-11-24 223249.png>)