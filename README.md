# Лаб 16 — Эцсийн нэгтгэсэн даалгавар
B232270105 - Б.Хан-Эрдэнэ
<hr>

F.CSA313 Программ хангамжийн чанарын баталгаа ба тест (2026 намар)

[results/versions.txt](results/versions.txt)-ийн гаралт:

```text
java version "23.0.2" 2025-01-21
Java(TM) SE Runtime Environment (build 23.0.2+7-58)
Java HotSpot(TM) 64-Bit Server VM (build 23.0.2+7-58, mixed mode, sharing)
Apache Maven 3.9.9 (8e8579a9e76f7d015ee5ec7bfcdc97d260186937)
Maven home: C:\Program Files\apache-maven-3.9.9
Java version: 23.0.2, vendor: Oracle Corporation, runtime: C:\Program Files\Java\jdk-23
Default locale: en_US, platform encoding: UTF-8
OS name: "windows 11", version: "10.0", arch: "amd64", family: "windows"
```

CI нь Ubuntu дээр Temurin JDK 17-оор ажиллана ([ci.yml](.github/workflows/ci.yml)).

## Төслийн тухай

Кино театрын тасалбарын үнийн логик (`TicketPricing`). Спецификаци нь классын Javadoc-д байгаа.
Эхлэлийн код спецификациас гурван газар зөрж байсныг EP/BVA тестээр илрүүлж зассан.

## Урсгал

1. **Тест дизайн:** [test-design.md](test-design.md)-д EP/BVA хүснэгт, 34 тестийн төлөвлөгөө (T1–T34)
2. **Репо ба CI:** хамгаалагдсан `main`, гурв3. **[PR #1](https://github.com/khanerdene/lab16-sqat/pull/1):** спецификацийн тестүүд (улаан), дараа нь кодын засвар (ногоон)
4. **PR #2:** PIT-ээр mutation score хэмжиж, үр дүнг тайлбарлах
5. **Review:** [review-checklist.md](review-checklist.md)-ийн 6 чиглэлээр

`main` руу шууд push хийхэд татгалзсан гаралт:
[results/direct-push-rejected.txt](results/direct-push-rejected.txt)

## Олдсон алдаанууд

[TicketPricingSpecTest](src/test/java/mn/edu/must/sqat/TicketPricingSpecTest.java)-ийн 34 тестийг
нэмэхэд нийт 42 тестээс 9 нь унасан ([results/mvn-test-red.txt](results/mvn-test-red.txt)).
Тэдгээрийн шалтгаан нь кодын гурван өөр байрлал дахь алдаа байв. Мөрийн дугаар нь
[TicketPricing.java](src/main/java/mn/edu/must/sqat/TicketPricing.java)-гийнх.

| Алдаа № | Мөр/код | Спецификаци юу гэдэг | Тест яаж барив | Төрөл | Засвар |
|---|---|---|---|---|---|
| 1 | 36: `if (age <= 6)` | 0-5 нас үнэгүй, 6-17 нас 5000 | `basePriceAtBoundaries` T6: `basePrice(6) ==> expected: <5000> but was: <0>` | Зааг | `age <= 5` |
| 2 | 42: `if (age > 65)` | 65-120 нас 4000 | `basePriceAtBoundaries` T14: `basePrice(65) ==> expected: <4000> but was: <10000>` | Зааг | `age >= 65` |
| 3 | 55: `price + price / 20` | Амралтын өдөр 20% нэмэгдэл (код 5% нэмж байсан) | `weekendPriceByAgeAndGroup` T26–T32, жишээ нь T27: `finalPrice(30, true, 1) ==> expected: <12000> but was: <10500>` | Тогтмол | `price * 20 / 100` |

3-р алдаа дангаараа 7 тестийг (T26–T32) унагасан.

## Үр дүн

| Үе шат | Тест | Унасан | Нотолгоо |
|---|---|---|---|
| Эхлэл | 8 | 0 | [mvn-verify-start.txt](results/mvn-verify-start.txt) |
| Спецификацийн тест нэмсний дараа | 42 | 9 | [mvn-test-red.txt](results/mvn-test-red.txt) |
| Алдаануудыг зассаны дараа | 42 | 0 | [mvn-verify-fixed.txt](results/mvn-verify-fixed.txt) |

Эхлэлийн 8 тест мөрийн хамралтыг 100% (18/18, [jacoco-start.csv](results/jacoco-start.csv)) хангаж
байсан ч PIT 31 мутантаас 23-ыг л (74%) алсан ([pit-start.txt](results/pit-start.txt)).

## Mutation testing (PIT)

| Хэмжилт | Код | Тест | Generated | Killed | Score | Нотолгоо |
|---|---|---|---|---|---|---|
| Эхлэл | Алдаатай | 8 | 31 | 23 | 74% | [pit-start.txt](results/pit-start.txt) |
| Зассан код, зөвхөн эхлэлийн тест | Зассан | 8 | 32 | 23 | 72% | [pit-fixed-starter-tests.txt](results/pit-fixed-starter-tests.txt) |
| PR #2-ын өмнө | Зассан | 42 | 32 | 32 | 100% | [pit-before.txt](results/pit-before.txt) |
| PR #2-ын дараа | Зассан | 42 | 32 | 32 | 100% | [pit-after.txt](results/pit-after.txt) |

Мутантын тоо 31-ээс 32 болсон нь 3-р алдааны засварт (`price * 20 / 100`) үржүүлэх үйлдэл нэмэгдсэнтэй
холбоотой.

### Яагаад PR #2-т шинэ тест нэмээгүй вэ

PR #1-ийн EP/BVA тестүүд бүх мутантыг алсан тул PR #2-ыг эхлэхэд амьд мутант үлдээгүй. Иймд өмнөх ба
дараах score ижил. PR #1-ийн тестүүдийн нөлөөг харахын тулд зассан код дээр зөвхөн эхлэлийн 8 тестийг
ажиллуулахад дараах 9 мутант амьд үлдсэн. PR #1-ийн тестүүд бүгдийг нь алсан:

| Мөр | Мутант | 8 тест яагаад алдсан | Алдаг тест |
|---|---|---|---|
| 33 | `age < 0` → `age <= 0` | 0 насыг шалгаагүй | T2 |
| 33 | `age > 120` → `age >= 120` | 120 насыг шалгаагүй | T17 |
| 33 | `age > 120` → үргэлж худал | 120-оос дээш насыг шалгаагүй | T18, T34 |
| 36 | `age <= 5` → `age < 5` | 5 насыг шалгаагүй | T5 |
| 39 | `age <= 17` → `age < 17` | 17 насыг шалгаагүй | T9 |
| 42 | `age >= 65` → `age > 65` | 65 насыг шалгаагүй | T14 |
| 55 | `/ 100` → `* 100` | Үнэ өссөн эсэхийг л шалгасан | T26–T32 |
| 55 | `* 20` → `/ 20` | Үнэ өссөн эсэхийг л шалгасан | T26–T32 |
| 57 | `groupSize >= 10` → үргэлж үнэн | Жижиг бүлгийн яг үнийг шалгаагүй | T20–T22 |

## Дүгнэлт

Зааг утгын шинжилгээ (BVA) 1 ба 2-р алдааг барьсан: 6 ба 65 нас яг зааг дээр байрладаг тул ангийн дундах
утгаар эдгээр нь харагдахгүй. Амралтын өдрийн ангийг (EP) яг тоон утгаар шалгаснаар 3-р алдаа буюу 20%-ийн
оронд 5% нэмж байсан нь илэрсэн. Эхлэлийн 8 тест насыг зөвхөн ангийн дундаас (3, 12, 30, 70) авсан,
амралтын өдрийн тест нь үнэ өссөн эсэхийг л шалгасан учраас алдаатай код дээр бүгд ногоон байв. Тэр 8 тест
мөрийн хамралтыг 100% хангасан ч mutation score нь 74% байсан. Хамралт нь мөр ажилласан эсэхийг хэмждэг бол
mutation score нь тухайн мөр өөрчлөгдвөл тест мэдрэх эсэхийг хэмждэг.

Спецификациас гаргасан 34 тест нэмсний
дараа хамралт 100% хэвээр, харин score 100% болж өссөн нь энэ ялгааг харуулсан. Гэхдээ 100% score нь код
алдаагүй гэсэн баталгаа биш, учир нь PIT зөвхөн бичигдсэн кодыг өөрчилдөг бөгөөд спецификацийг мэдэхгүй.
Бодит ажилд би шаардлагаас EP/BVA хүснэгт гаргаж, унах тестийг эхэлж бичээд, дараа нь кодыг засна. Үүнийг
хамгаалагдсан `main`, PR review, автомат CI-тай хослуулж, үнэ тооцоо шиг чухал логик дээр PIT-ийг нэмж
ажиллуулна.

## Командууд

```bash
mvn -B clean verify    # 3 хаалга: Checkstyle, тест, мөрийн хамралт (80%)
mvn -B test-compile org.pitest:pitest-maven:mutationCoverage    # тайлан: target/pit-reports/index.html
```
