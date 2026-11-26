# 👛 Expense Tracker

![Java](https://img.shields.io/badge/Language-Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/GUI-Java%20Swing-5382A1?style=flat-square)

A simple personal expense tracker (the app is called **Wallet**) with a desktop GUI built in **Java Swing**. Add deposits, log your spending by category and always know how much cash you have left. 💸

Building it was my hands-on practice with Swing frames, panels, buttons and event listeners.

---

## ✨ Features

- 💰 **Deposit** money and see your total deposit
- 🧾 **Add costs** under 5 categories: Transportation, Smoking, Meal, Utility and Other
- 📊 **Live totals**: Total Deposit, Total Cost and In Cash update instantly
- 🔍 **Cost Details** popup with a category-by-category breakdown
- 🧹 **Clear** button to reset everything
- 💾 Data is saved in `costDetails.txt`, so it's still there next time you open the app

## 🚀 Run it

Make sure you run it from the `Wallet` folder, because the app reads `costDetails.txt` from the working directory.

```bash
cd Wallet
javac -d out src/Wallet.java
java -cp out Wallet
```

Or open the `Wallet` folder in **IntelliJ IDEA** and run `Wallet.java`.

## 🛠️ Built with

- ☕ Java
- 🖼️ Java Swing (`JFrame`, `JPanel`, `JComboBox`, `JOptionPane`)
- 📄 Plain text file storage

---

Made by **Abdullah Al Jubayer** · [GitHub](https://github.com/abdullahaljubayer-101) · [Portfolio](https://abdullahaljubayer.com)
