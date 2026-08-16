<div align="center">

# ➕ Range Step Sum

### Sum Numbers with a Step Through a Range

<p>
  <img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java">
  <img src="https://img.shields.io/badge/Console-Application-222222?style=for-the-badge" alt="Console Application">
</p>

</div>

---

## 📌 About

**Range Step Sum** is a simple Java console program that receives a starting number and an ending number, then calculates a sum by moving through the range with a step of `2`.

---

## ⚙️ How It Works

The program asks for two numbers:

```text
Enter first number: 1
Enter last number: 10
```

It then adds the values while advancing through the range:

```text
1 + 3 + 5 + 7 + 9 = 25
```

Output:

```text
Sum: 25
```

---

## 🧠 Logic

The calculation is performed with a `for` loop:

```java
for (int i = first; i <= last; i++)
    sum += i++;
```

The `i++` inside the loop body advances the value once, while the `i++` in the `for` statement advances it again.

This results in processing every second number in the range.

---

## 🛠️ Concepts

* ☕ Java
* `Scanner`
* `while` loop
* `for` loop
* Increment operator `++`
* Variables
* Arithmetic operations
* Console input/output

---

## 📂 Project Structure

```text
Range-Step-Sum-Java
│
├── src/
│   └── Main.java
│
├── .gitignore
└── ControlFlowP3.iml
```

---

## ▶️ Run

Compile:

```bash
javac src/Main.java
```

Run:

```bash
java -cp src Main
```

---

<div align="center">

### ➕ Move through the range. Add every second number.

</div>
