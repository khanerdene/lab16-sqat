package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Спецификациас гаргасан EP/BVA тестүүд.
 *
 * <p>T1-T34 дугаар нь test-design.md-ийн тестийн төлөвлөгөөтэй таарна.</p>
 */
class TicketPricingSpecTest {

    private final TicketPricing tp = new TicketPricing();

    @ParameterizedTest(name = "{0}: basePrice({1}) = {2}")
    @DisplayName("basePrice: насны зааг утгууд")
    @CsvSource({
        "T2,  0,   0",
        "T3,  1,   0",
        "T4,  4,   0",
        "T5,  5,   0",
        "T6,  6,   5000",
        "T7,  7,   5000",
        "T8,  16,  5000",
        "T9,  17,  5000",
        "T10, 18,  10000",
        "T11, 19,  10000",
        "T12, 63,  10000",
        "T13, 64,  10000",
        "T14, 65,  4000",
        "T15, 66,  4000",
        "T16, 119, 4000",
        "T17, 120, 4000"
    })
    void basePriceAtBoundaries(String id, int age, int expected) {
        assertEquals(expected, tp.basePrice(age), id + ": basePrice(" + age + ")");
    }

    @ParameterizedTest(name = "basePrice({0}) exception")
    @DisplayName("basePrice: хүчингүй нас (T1, T18)")
    @ValueSource(ints = {-1, 121})
    void basePriceRejectsInvalidAge(int age) {
        assertThrows(IllegalArgumentException.class, () -> tp.basePrice(age));
    }

    @ParameterizedTest(name = "{0}: finalPrice(30, false, {1}) = {2}")
    @DisplayName("finalPrice: энгийн өдөр, бүлгийн зааг утгууд")
    @CsvSource({
        "T20, 1,  10000",
        "T21, 2,  10000",
        "T22, 9,  10000",
        "T23, 10, 8500",
        "T24, 11, 8500"
    })
    void weekdayPriceAtGroupBoundaries(String id, int groupSize, int expected) {
        assertEquals(expected, tp.finalPrice(30, false, groupSize),
            id + ": finalPrice(30, false, " + groupSize + ")");
    }

    @ParameterizedTest(name = "{0}: finalPrice({1}, true, {2}) = {3}")
    @DisplayName("finalPrice: амралтын өдрийн 20% нэмэгдэл, дараа нь 15% хөнгөлөлт")
    @CsvSource({
        "T25, 3,  1,  0",
        "T26, 12, 1,  6000",
        "T27, 30, 1,  12000",
        "T28, 70, 1,  4800",
        "T29, 30, 9,  12000",
        "T30, 30, 10, 10200",
        "T31, 12, 10, 5100",
        "T32, 70, 10, 4080"
    })
    void weekendPriceByAgeAndGroup(String id, int age, int groupSize, int expected) {
        assertEquals(expected, tp.finalPrice(age, true, groupSize),
            id + ": finalPrice(" + age + ", true, " + groupSize + ")");
    }

    @ParameterizedTest(name = "finalPrice({0}, false, {1}) exception")
    @DisplayName("finalPrice: хүчингүй бүлэг (T19) ба хүчингүй нас (T33, T34)")
    @CsvSource({
        "30,  0",
        "-1,  1",
        "121, 1"
    })
    void finalPriceRejectsInvalidInput(int age, int groupSize) {
        assertThrows(IllegalArgumentException.class, () -> tp.finalPrice(age, false, groupSize));
    }
}
