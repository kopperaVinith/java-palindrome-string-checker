# 🔄 Palindrome String Checker – Java

## 📌 Project Overview

The **Palindrome String Checker** is a simple Java program that checks whether a given string is a palindrome.

A palindrome is a word or string that reads the same forward and backward.

This project demonstrates fundamental Java programming concepts such as string manipulation, loops, conditional statements, and user input handling.

## 🚀 Features

- Accepts user input using the `Scanner` class.
- Reverses the input string using a `for` loop.
- Compares the original string with the reversed string.
- Displays whether the given string is a palindrome.

## 🛠️ Technologies Used

- **Programming Language:** Java
- **Input Handling:** Scanner Class
- **Concepts:** Strings, Loops, Conditional Statements

## 📂 Project Structure

```text
PalindromeString/
│
└── Strings/
    └── PalindromeString.java
```

## 💻 Source Code

```java
package Strings;

import java.util.Scanner;
import static java.lang.System.out;

public class PalindromeString {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);

        out.print("Enter a input string: ");
        String inputString = scanner.nextLine();

        String reversedString = "";

        for(int i = inputString.length() - 1; i >= 0; i--) {
            reversedString += inputString.charAt(i);
        }

        if(inputString.equals(reversedString)) {
            out.println("Given string is a palindrome.");
        } else {
            out.println("Given string is not a palindrome.");
        }
    }
}
```

## ▶️ How to Run

**Step 1:** Make sure Java JDK is installed on your system.

**Step 2:** Compile the program:

```bash
javac -d . PalindromeString.java
```

**Step 3:** Run the program:

```bash
java Strings.PalindromeString
```

## 🧪 Sample Output

**Example 1: Palindrome String**

```text
Enter a input string: madam
Given string is a palindrome.
```

**Example 2: Non-Palindrome String**

```text
Enter a input string: hello
Given string is not a palindrome.
```

## 📚 What I Learned

- How to manipulate strings in Java.
- How to reverse a string using a `for` loop.
- How to use the `equals()` method for string comparison.
- How to accept user input using the `Scanner` class.
- How to implement conditional logic.

## 🔮 Future Improvements

- Make the comparison case-insensitive.
- Ignore spaces and special characters.
- Optimize string reversal using `StringBuilder`.
- Handle empty strings and different input formats.

## 👨‍💻 Author

Developed as part of my Java programming practice to strengthen my problem-solving and coding skills.

⭐ If you find this project useful, consider giving the repository a star!
