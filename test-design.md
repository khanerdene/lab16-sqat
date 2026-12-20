# Лаб 16 — Тест дизайны хүснэгт (Хэсэг 1)

Спецификаци — `TicketPricing.java`-гийн Javadoc. Хүлээгдэх үр дүн бүрийг кодын зан
төлөвөөс биш, зөвхөн спецификациас тооцсон.

## 1. Equivalence partitioning — ангиуд

`basePrice(age)`-ийн оролтын ангиуд:

| № | Анги | Муж | Хүлээгдэх үр дүн |
|---|------|-----|------------------|
| E1 | Хүчингүй доод | age < 0 | IllegalArgumentException |
| E2 | Багачууд | 0 <= age <= 5 | 0 |
| E3 | Хүүхэд | 6 <= age <= 17 | 5000 |
| E4 | Том хүн | 18 <= age <= 64 | 10000 |
| E5 | Ахмад | 65 <= age <= 120 | 4000 |
| E6 | Хүчингүй дээд | age > 120 | IllegalArgumentException |

`finalPrice(age, weekend, groupSize)`-ийн ангиуд:

| № | Анги | Муж/утга | Хүлээгдэх нөлөө |
|---|------|----------|-----------------|
| F1 | Энгийн өдөр | weekend = false | Нэмэгдэлгүй, суурь үнэ хэвээр |
| F2 | Амралтын өдөр | weekend = true | Суурь үнэ дээр 20% нэмэгдэнэ |
| F3 | Хүчингүй бүлэг | groupSize < 1 | IllegalArgumentException |
| F4 | Хөнгөлөлтгүй бүлэг | 1 <= groupSize <= 9 | Хөнгөлөлтгүй |
| F5 | Хөнгөлөлттэй бүлэг | groupSize >= 10 | Нэмэгдлийн дараах үнээс 15% хасна |

## 2. Boundary value analysis — зааг утгууд

| Зааг | Тестлэх утгууд | Яагаад |
|------|----------------|--------|
| age -1 / 0 | -1, 0, 1 | E1/E2: хүчингүй ба багачуудын зааг |
| age 5 / 6 | 4, 5, 6, 7 | E2/E3: үнэгүй үе дуусаж 5000 эхэлнэ |
| age 17 / 18 | 16, 17, 18, 19 | E3/E4: 5000-аас 10000 руу шилжинэ |
| age 64 / 65 | 63, 64, 65, 66 | E4/E5: 10000-аас 4000 руу шилжинэ |
| age 120 / 121 | 119, 120, 121 | E5/E6: ахмад ба хүчингүй дээдийн зааг |
| groupSize 0 / 1 | 0, 1, 2 | F3/F4: хүчинтэй хамгийн бага бүлэг |
| groupSize 9 / 10 | 9, 10, 11 | F4/F5: 15% хөнгөлөлт эхэлнэ |
| weekend true / false | true, false | F2: Амралтын өдөр бол үнэ 20% өснө |


## 3. Тестийн төлөвлөгөө

Мөр бүр нэг JUnit тест (эсвэл `@ParameterizedTest`-ийн нэг мөр) болно.

### basePrice

| ID | Дуудлага | Хүлээгдэх үр дүн | EP/BVA эх |
|----|----------|------------------|-----------|
| T1 | basePrice(-1) | IllegalArgumentException | E1, -1/0 зааг |
| T2 | basePrice(0) | 0 | E2, -1/0 зааг |
| T3 | basePrice(1) | 0 | E2, -1/0 зааг |
| T4 | basePrice(4) | 0 | E2, 5/6 зааг |
| T5 | basePrice(5) | 0 | E2, 5/6 зааг |
| T6 | basePrice(6) | 5000 | E3, 5/6 зааг |
| T7 | basePrice(7) | 5000 | E3, 5/6 зааг |
| T8 | basePrice(16) | 5000 | E3, 17/18 зааг |
| T9 | basePrice(17) | 5000 | E3, 17/18 зааг |
| T10 | basePrice(18) | 10000 | E4, 17/18 зааг |
| T11 | basePrice(19) | 10000 | E4, 17/18 зааг |
| T12 | basePrice(63) | 10000 | E4, 64/65 зааг |
| T13 | basePrice(64) | 10000 | E4, 64/65 зааг |
| T14 | basePrice(65) | 4000 | E5, 64/65 зааг |
| T15 | basePrice(66) | 4000 | E5, 64/65 зааг |
| T16 | basePrice(119) | 4000 | E5, 120/121 зааг |
| T17 | basePrice(120) | 4000 | E5, 120/121 зааг |
| T18 | basePrice(121) | IllegalArgumentException | E6, 120/121 зааг |

### finalPrice

| ID | Дуудлага | Хүлээгдэх үр дүн | EP/BVA эх |
|----|----------|------------------|-----------|
| T19 | finalPrice(30, false, 0) | IllegalArgumentException | F3, 0/1 зааг |
| T20 | finalPrice(30, false, 1) | 10000 | F1+F4, 0/1 зааг |
| T21 | finalPrice(30, false, 2) | 10000 | F1+F4, 0/1 зааг |
| T22 | finalPrice(30, false, 9) | 10000 | F1+F4, 9/10 зааг |
| T23 | finalPrice(30, false, 10) | 10000 × 0.85 = 8500 | F1+F5, 9/10 зааг |
| T24 | finalPrice(30, false, 11) | 10000 × 0.85 = 8500 | F1+F5, 9/10 зааг |
| T25 | finalPrice(3, true, 1) | 0 × 1.20 = 0 | E2+F2+F4 |
| T26 | finalPrice(12, true, 1) | 5000 × 1.20 = 6000 | E3+F2+F4 |
| T27 | finalPrice(30, true, 1) | 10000 × 1.20 = 12000 | E4+F2+F4 |
| T28 | finalPrice(70, true, 1) | 4000 × 1.20 = 4800 | E5+F2+F4 |
| T29 | finalPrice(30, true, 9) | 10000 × 1.20 = 12000 | F2+F4, 9/10 зааг |
| T30 | finalPrice(30, true, 10) | 12000 × 0.85 = 10200 | F2+F5, 9/10 зааг |
| T31 | finalPrice(12, true, 10) | 6000 × 0.85 = 5100 | E3+F2+F5 |
| T32 | finalPrice(70, true, 10) | 4800 × 0.85 = 4080 | E5+F2+F5 |
| T33 | finalPrice(-1, false, 1) | IllegalArgumentException | E1 (basePrice-аар дамжина) |
| T34 | finalPrice(121, false, 1) | IllegalArgumentException | E6 (basePrice-аар дамжина) |

T1, T19, T23 нь эхлэлийн `negativeAgeThrows`, `zeroGroupThrows`, `groupDiscountWeekday` тестүүдтэй давхцана.
