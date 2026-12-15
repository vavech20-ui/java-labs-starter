# Лабораторная 2. Классы и инкапсуляция

Вариант: программная инженерия (ProjectTask).

## Инварианты BankAccount
- balance >= 0 всегда.
- deposit(amount): amount > 0.
- withdraw(amount): amount > 0 и amount <= balance.
- Баланс изменяется только методами deposit/withdraw, setter отсутствует.

## Инварианты ProjectTask
- id и title: не null, не пустые, не только пробелы.
- status: не null; изменяется только методом changeStatus.
- estimatedHours > 0; изменяется только методом increaseEstimate
  (увеличение на строго положительное число часов).

## Правило проектирования
Конструктор либо создаёт корректный объект, либо бросает
IllegalArgumentException. Некорректных объектов не существует.