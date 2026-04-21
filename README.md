# Lab 11 - Log4j ашиглан debug хийх

## Төслийн товч тайлбар

Энэ төсөл нь Java + Maven + Log4j 2 ашиглан лог хөтлөх, логийн түвшнүүдийг зөв ашиглах, алдааг логийн тусламжтай олох, мөн `app.log` файлыг терминалаас шинжлэх зорилготой.

## BankAccount ангийн товч тайлбар

`BankAccount` ангид дараах методуудыг хэрэгжүүлсэн.

- `deposit(double amount)`
- `withdraw(double amount)`
- `getBalance()`

Лог түвшнүүдийг дараах байдлаар ашигласан.

- `TRACE` — method руу орох, гарах үеийг логлосон
- `DEBUG` — balance-ийн өмнөх ба дараах утгыг логлосон
- `INFO` — амжилттай deposit/withdraw үйлдлийг логлосон
- `WARN` — сөрөг, 0, эсвэл буруу input оруулсан үед логлосон
- `ERROR` — үлдэгдлээс их мөнгө авах оролдлого дээр логлосон
- `FATAL` — critical configuration missing гэсэн demo нөхцөл дээр логлосон

## Customer ангийн товч тайлбар

`Customer` ангийн `getDomain()` method нь эх хувилбар дээрээ `email.substring(...)`-ийг шууд дууддаг байсан тул `email == null` үед `NullPointerException` үүсэх эрсдэлтэй байсан.

Миний зассан хувилбар:

- `TRACE`, `DEBUG`, `WARN`, `INFO` лог нэмсэн
- `email == null || email.isBlank()` нөхцөлийг урьдчилж шалгасан
- `@` тэмдэг байхгүй эсвэл буруу email format үед fallback утга (`UNKNOWN`) буцаадаг болгосон
- email-ийг шууд логлохгүй, `mask()` функцээр маскалж логлосон

## log4j2.xml хэрхэн тохируулсан тухай

`src/main/resources/log4j2.xml` файлд:

- `Console` appender нэмсэн
- `RollingFile` appender нэмсэн
- лог файлыг `logs/app.log` руу бичдэг болгосон
- PatternLayout-д `%d`, `%t`, `%c`, `%L`, `%msg` ашигласан
- `TimeBasedTriggeringPolicy` болон `SizeBasedTriggeringPolicy size="1 MB"` тохируулсан

Root logger-ийн level нь `DEBUG`.

Мөн `lab11.logging` package-д `TRACE` level тусад нь өгсөн. Учир нь даалгаварт root logger-ийг `DEBUG` байлгах шаардлагатай байсан ч лабораторийн жишээн дээр `TRACE` мессежүүдийг бас харах хэрэгтэй байсан.

## Алхам 2.1-ийн хариу

`main()` дотор доорх жишээнүүдийг ажиллуулсан.

- хэвийн `deposit(200.0)`
- сөрөг `deposit(-25.0)`
- хэвийн `withdraw(100.0)`
- хэт их `withdraw(2000.0)`
- буруу `withdraw(0.0)`
- null email-тэй `Customer`
- malformed email-тэй `Customer`
- `FATAL` demo

Үүний үр дүнд `app.log` дээр бүх 6 түвшний бичлэг гарсан:

- `TRACE`
- `DEBUG`
- `INFO`
- `WARN`
- `ERROR`
- `FATAL`

## Алхам 4.1-ийн хариу

`tail -f` нь логийг real time-аар урсаж байгаагаар нь харах боломж олгодог тул debug хийх үед хамгийн хэрэгтэй. Харин `cat` нь тухайн мөчийн агуулгыг нэг удаа хэвлээд дуусна, `less` нь файл уншихад тохиромжтой боловч шинэ мөрүүдийг `tail -f` шиг шууд урсгалаар харуулахгүй.

## Алдааг логоор хэрхэн олсон, хэрхэн зассан тухай

`Customer#getDomain()` method дээр `email` параметрийн утгыг логлоход null утга орж ирж байгааг олж харж болно. Хэрэв substring хийхээс өмнө шалгахгүй бол `NullPointerException` үүснэ.

Алдааг засахдаа:

- method эхэнд `TRACE` лог нэмсэн
- `logger.debug("getDomain called with email={}", mask(email));` гэж параметр логлосон
- null, blank, malformed email нөхцлүүдийг тусад нь шалгасан
- exception гаргахын оронд аюулгүй fallback утга буцаадаг болгосон

Ингэснээр алдаа үүсэхгүй болсон бөгөөд логийн мөрүүдээр асуудлын шалтгааныг тайлбарлах боломжтой болсон.

## analysis.md

Лог файлыг `grep`, `tail`, `awk` ашиглан шинжилсэн командуудын гаралтыг `analysis.md` файлд оруулсан.
# lab11-log4j-tuwshinbold-egshiglen
