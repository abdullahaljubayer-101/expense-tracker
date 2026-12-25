# 👛 Expense Tracker

<p>
  <img alt="Java 17+" src="https://img.shields.io/badge/Java-17+-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white">
  <img alt="Java Swing" src="https://img.shields.io/badge/desktop_app-Java_Swing-2B5CA8?style=for-the-badge">
  <img alt="License: MIT" src="https://img.shields.io/badge/license-MIT-3FB950?style=for-the-badge">
</p>

A small desktop app that works like a wallet. Add the money you get, add what you spend, and always see how much is left.

I built the first version in Java in 2022 to practice making windows and buttons, and later gave it a cleaner design.

### 🔗 [Try the live demo](https://abdullahaljubayer-101.github.io/expense-tracker/)

It runs in your browser, nothing to install. It works best on a computer, and the first load can take up to a minute.

## 📸 Screenshot

![Wallet window with deposits, costs and a list of categories](screenshots/wallet.png)

## ✨ What it does

- 💰 Add a deposit
- 🧾 Add a cost under Transportation, Shopping, Meal, Utility or Other
- 📊 See your total deposit, total cost and cash update right away
- 🔍 See how much of your spending went to each category
- 🧹 Set everything back to 0 with one button
- 💾 Your amounts are saved, so they are still there next time

## 🚀 Run it on your computer

You need [Java 17 or newer](https://adoptium.net).

```bash
git clone https://github.com/abdullahaljubayer-101/expense-tracker.git
cd expense-tracker
javac -d out -sourcepath src src/Main.java
java -cp out Main
```

Your amounts are saved in `data/wallet.txt` on your own computer.

## 📂 What's inside

```text
expense-tracker/
├── src/
│   ├── Main.java   # starts the app
│   ├── ui/         # the window and its design
│   ├── store/      # reads and writes the file
│   └── model/      # the wallet and the categories
├── web/            # puts the same app on a web page
└── screenshots/
```

## 🧠 What I practiced

- Building a window with Java Swing
- Reacting to buttons and the Enter key
- Saving and loading data from a text file

The live demo is built with [CheerpJ](https://cheerpj.com), which runs Java in the browser.

## 📄 License

[MIT](LICENSE). You are free to use, change and share this code.

---

Made by **Abdullah Al Jubayer** · [GitHub](https://github.com/abdullahaljubayer-101) · [Portfolio](https://abdullahaljubayer.com)
