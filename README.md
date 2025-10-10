<sup>📒 Readme ver 1.0 10.10.2025 16:32<sup/>

<picture>
  <source media="(prefers-color-scheme: dark)" src="https://github.com/user-attachments/assets/b3e0599e-e822-4427-b194-ed75bdf1c77a" />
  <source media="(prefers-color-scheme: light)" src="https://github.com/user-attachments/assets/5e849197-4226-4e82-9b87-9f353681edc3">
  <img alt="Fallback image description" src="https://github.com/user-attachments/assets/472ae8de-da46-47f6-85b0-1a3be4f2dde0" />

</picture>

# `Модульна робота` `№1`

[![ReadMe](https://img.shields.io/badge/ReadMe-018EF5?logo=readme&logoColor=fff)](https://docs.google.com/document/d/19unIe4WaBjPMkZOxbllCGPG0m37LRf8r/edit?usp=drive_link&ouid=110536394177911584125&rtpof=true&sd=true)
[![](https://img.shields.io/badge/-@Soluvent-%23181717?style=round-square&logo=github)](https://github.com/Soluvent)
![IntelliJ IDEA](https://img.shields.io/badge/IntelliJIDEA-000000.svg?logo=intellij-idea&logoColor=white)
![Java](https://img.shields.io/badge/Java-C38330?style=flat&logo=openjdk&logoColor=white)
[![Version: 1.0](https://img.shields.io/badge/Version-1.0-blue.svg)](https://github.com/Soluvent/MethodStrings-Third/edit/main/README.md)

## `📝 Завдання `
- [x] Показати на екран усі восьмизначні числа, цифри у яких не повторюються.
- [x] Ці числа повинні ділитися на 12 345 без залишку.
- [x] Показати загальну кількість знайдених чисел.

## `🛠️ Реалізація коду `

### **Завдання 1: Перевірка закінчення на «ed»**
> [!NOTE]
> Перебираємо всі восьмизначні числа:
> 
> • Мінімальне восьмизначне число: 10 000 000 [^1]
> [^1]: Але оскільки цифри не повинні повторюватися:
> Мінімальне число з унікальними цифрами: 10 234 567
> 
> • Максимальне восьмизначне число: 99 999 999 [^2]
> [^2]: Але оскільки цифри не повинні повторюватися:
> Максимальне число з унікальними цифрами: 98 765 432

<h4 align="wide">

```java
public class UniqueDigitsNumbers {

    public static void main(String[] args) {
        // Лічильник для підрахунку знайдених чисел
        int count = 0;

        // Дільник, на який повинні ділитися числа без залишку
        int divisor = 12345;

        for (int number = 10234567; number <= 98765432; number++) {

            // Перевіряємо дві умови:
            // 1. Число ділиться на 12345 без залишку (number % divisor == 0)
            // 2. Всі цифри в числі унікальні (hasUniqueDigits повертає true)
            if (number % divisor == 0 && hasUniqueDigits(number)) {
                // Виводимо знайдене число на екран
                System.out.println(number);

                // Збільшуємо лічильник знайдених чисел
                count++;
            }
        }

        // Після перевірки всіх чисел виводимо загальну кількість знайдених
        System.out.println("\nВсього знайдено чисел: " + count);
    }

    /**
     * Метод перевірки, що всі цифри в числі унікальні (не повторюються)
     * @param number - число, що перевіряється
     * @return true якщо всі цифри унікальні, false якщо є повтори
     */
    public static boolean hasUniqueDigits(int number) {
        // Створюємо масив з 10 елементів (для цифр 0-9)
        // За замовчуванням всі елементи false
        // digits[i] = true означає, що цифра i вже зустрічалася в числі
        boolean[] digits = new boolean[10];

        // Витягуємо цифри з числа по одній, починаючи з останньої
        while (number > 0) {
            // Отримуємо останню цифру числа за допомогою залишку від ділення на 10
            // Наприклад: 12345 % 10 = 5
            int digit = number % 10;

            // Перевіряємо, чи зустрічалася ця цифра раніше
            if (digits[digit]) {
                // Якщо цифра вже зустрічалася (digits[digit] == true),
                // значить є повтор, повертаємо false
                return false;
            }

            // Відзначаємо, що цифра digit тепер зустрічалася
            digits[digit] = true;

            // Видаляємо останню цифру з числа
            // Наприклад: 12345 / 10 = 1234
            number /= 10;
        }

        // Якщо пройшли всі цифри і не знайшли повторів, повертаємо true
        return true;
    }
}
```

## `🚀 Запуск та приклад виводу  `
```java
...
97142805
97834125
98031645
98142750
98463720

Всего чисел: 137
```
