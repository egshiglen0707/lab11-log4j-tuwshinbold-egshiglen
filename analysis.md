# analysis.md

Энэ файлд `logs/app.log` дээр ажиллуулсан командуудын гаралтыг хадгаллаа.

## 1. Бүх ERROR мөрийг шүүж үзэх

Command:

```bash
grep "ERROR" logs/app.log
```

Output:

```text
2026-04-21 22:48:51 [main] ERROR BankAccount:51 - Withdraw failed. Requested=2000.0, available=600.0
```

## 2. Туршилтын үеэр лог урсгалыг шууд харах

Command:

```bash
tail -f logs/app.log
```

Observed sample:

```text
2026-04-21 22:48:51 [main] TRACE BankAccount:40 - Entering withdraw(amount=2000.0)
2026-04-21 22:48:51 [main] DEBUG BankAccount:48 - Balance before withdraw=600.0
2026-04-21 22:48:51 [main] ERROR BankAccount:51 - Withdraw failed. Requested=2000.0, available=600.0
2026-04-21 22:48:51 [main] TRACE BankAccount:52 - Exiting withdraw(amount=2000.0)
2026-04-21 22:48:51 [main] WARN  BankAccount:42 - Invalid withdraw amount=0.0. Amount must be positive.
```

## 3. tail ба grep-ийг нэгтгэн WARN мөр бүртгэх

Command:

```bash
tail -f logs/app.log | grep "WARN"
```

Observed sample:

```text
2026-04-21 22:48:51 [main] WARN  BankAccount:26 - Invalid deposit amount=-25.0. Amount must be positive.
2026-04-21 22:48:51 [main] WARN  BankAccount:42 - Invalid withdraw amount=0.0. Amount must be positive.
2026-04-21 22:48:51 [main] WARN  Customer:23 - Customer Saraa has null or blank email. Domain cannot be resolved.
2026-04-21 22:48:51 [main] WARN  Customer:32 - Customer Bold has invalid email format=bo***le
```

## 4. awk ашиглан зөвхөн log level-ийн баганыг гаргах

Даалгаврын текстэд `awk '{print $3}'` гэж өгсөн байсан. Миний pattern дээр лог мөр нь:

```text
date time [thread] LEVEL class:line - message
```

форматтай тул level нь `$4` дээр байрлаж байна. Тиймээс дараах командыг ашигласан.

Command:

```bash
awk '{print $4}' logs/app.log | sort | uniq -c
```

Output:

```text
     14 DEBUG
      1 ERROR
      1 FATAL
      6 INFO
     22 TRACE
      4 WARN
```

## 5. Тодорхой цаг мөчид үүссэн үйл явдлыг шүүх

Command:

```bash
grep "2026-04-21 22:48" logs/app.log
```

Output:

```text
2026-04-21 22:48:51 [main] INFO  LoggingDemoApplication:13 - Starting Lab 11 Log4j demo application
2026-04-21 22:48:51 [main] TRACE BankAccount:12 - Entering BankAccount(initialBalance=500.0)
2026-04-21 22:48:51 [main] INFO  BankAccount:19 - BankAccount created with initial balance=500.0
2026-04-21 22:48:51 [main] TRACE BankAccount:20 - Exiting BankAccount(...)
2026-04-21 22:48:51 [main] TRACE BankAccount:24 - Entering deposit(amount=200.0)
2026-04-21 22:48:51 [main] DEBUG BankAccount:32 - Balance before deposit=500.0
2026-04-21 22:48:51 [main] DEBUG BankAccount:34 - Balance after deposit=700.0
2026-04-21 22:48:51 [main] INFO  BankAccount:35 - Deposited 200.0 successfully. New balance=700.0
2026-04-21 22:48:51 [main] TRACE BankAccount:36 - Exiting deposit(amount=200.0)
2026-04-21 22:48:51 [main] TRACE BankAccount:24 - Entering deposit(amount=-25.0)
2026-04-21 22:48:51 [main] WARN  BankAccount:26 - Invalid deposit amount=-25.0. Amount must be positive.
2026-04-21 22:48:51 [main] TRACE BankAccount:27 - Exiting deposit(amount=-25.0)
2026-04-21 22:48:51 [main] TRACE BankAccount:40 - Entering withdraw(amount=100.0)
2026-04-21 22:48:51 [main] DEBUG BankAccount:48 - Balance before withdraw=700.0
2026-04-21 22:48:51 [main] DEBUG BankAccount:57 - Balance after withdraw=600.0
2026-04-21 22:48:51 [main] INFO  BankAccount:58 - Withdrew 100.0 successfully. New balance=600.0
2026-04-21 22:48:51 [main] TRACE BankAccount:59 - Exiting withdraw(amount=100.0)
2026-04-21 22:48:51 [main] TRACE BankAccount:40 - Entering withdraw(amount=2000.0)
2026-04-21 22:48:51 [main] DEBUG BankAccount:48 - Balance before withdraw=600.0
2026-04-21 22:48:51 [main] ERROR BankAccount:51 - Withdraw failed. Requested=2000.0, available=600.0
2026-04-21 22:48:51 [main] TRACE BankAccount:52 - Exiting withdraw(amount=2000.0)
2026-04-21 22:48:51 [main] TRACE BankAccount:40 - Entering withdraw(amount=0.0)
2026-04-21 22:48:51 [main] WARN  BankAccount:42 - Invalid withdraw amount=0.0. Amount must be positive.
2026-04-21 22:48:51 [main] TRACE BankAccount:43 - Exiting withdraw(amount=0.0)
2026-04-21 22:48:51 [main] TRACE BankAccount:63 - Entering getBalance()
2026-04-21 22:48:51 [main] DEBUG BankAccount:64 - Current balance=600.0
2026-04-21 22:48:51 [main] TRACE BankAccount:65 - Exiting getBalance() with balance=600.0
2026-04-21 22:48:51 [main] DEBUG Customer:15 - Customer created: name=Bat, email=ba***om
2026-04-21 22:48:51 [main] TRACE Customer:19 - Entering getDomain() for name=Bat
2026-04-21 22:48:51 [main] DEBUG Customer:20 - getDomain called with email=ba***om
2026-04-21 22:48:51 [main] DEBUG Customer:29 - Computed atIndex=3 for customer=Bat
2026-04-21 22:48:51 [main] INFO  Customer:38 - Resolved domain for customer Bat as EXAMPLE.COM
2026-04-21 22:48:51 [main] TRACE Customer:39 - Exiting getDomain() with domain=EXAMPLE.COM
2026-04-21 22:48:51 [main] DEBUG Customer:15 - Customer created: name=Saraa, email=***
2026-04-21 22:48:51 [main] TRACE Customer:19 - Entering getDomain() for name=Saraa
2026-04-21 22:48:51 [main] DEBUG Customer:20 - getDomain called with email=***
2026-04-21 22:48:51 [main] WARN  Customer:23 - Customer Saraa has null or blank email. Domain cannot be resolved.
2026-04-21 22:48:51 [main] TRACE Customer:24 - Exiting getDomain() with fallback domain=UNKNOWN
2026-04-21 22:48:51 [main] DEBUG Customer:15 - Customer created: name=Bold, email=bo***le
2026-04-21 22:48:51 [main] TRACE Customer:19 - Entering getDomain() for name=Bold
2026-04-21 22:48:51 [main] DEBUG Customer:20 - getDomain called with email=bo***le
2026-04-21 22:48:51 [main] DEBUG Customer:29 - Computed atIndex=-1 for customer=Bold
2026-04-21 22:48:51 [main] WARN  Customer:32 - Customer Bold has invalid email format=bo***le
2026-04-21 22:48:51 [main] TRACE Customer:33 - Exiting getDomain() with fallback domain=UNKNOWN
2026-04-21 22:48:51 [main] TRACE BankAccount:70 - Entering emitFatalConfigurationExample(environmentName=)
2026-04-21 22:48:51 [main] FATAL BankAccount:72 - Critical configuration missing: environmentName is not configured
2026-04-21 22:48:51 [main] TRACE BankAccount:74 - Exiting emitFatalConfigurationExample(environmentName=)
2026-04-21 22:48:51 [main] INFO  LoggingDemoApplication:33 - Finished Lab 11 Log4j demo application
```

## 6. Tail -f яагаад debug-д хэрэгтэй вэ

`tail -f` нь логийн шинэ мөрүүдийг real time-аар харуулдаг тул програм ажиллаж байх явцад яг ямар дарааллаар event болж байгааг шууд олж харна. Энэ нь `cat`-аас илүү ашигтай, учир нь `cat` зөвхөн нэг удаагийн snapshot харуулдаг. `less` нь файл уншихад тохиромжтой боловч live debugging хийхэд `tail -f` шиг шууд урсаж байгаа логийг харуулахгүй.
