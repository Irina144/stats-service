package ru.netology.stats;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StatsServiceTest {

    private final long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
    private final StatsService service = new StatsService();

    @Test
    void shouldCalculateSum() {
        assertEquals(180, service.sum(sales));
    }

    @Test
    void shouldCalculateAverage() {
        assertEquals(15, service.average(sales));
    }

    @Test
    void shouldFindMonthOfMax_LastOccurrence() {
        assertEquals(8, service.monthOfMax(sales)); // 20 в 6 и 8 -> берём 8
    }

    @Test
    void shouldFindMonthOfMin_LastOccurrence() {
        assertEquals(9, service.monthOfMin(sales)); // минимум 7 -> 9-й
    }

    @Test
    void shouldCountBelowAverage() {
        assertEquals(5, service.countBelowAverage(sales));
    }

    @Test
    void shouldCountAboveAverage() {
        assertEquals(5, service.countAboveAverage(sales));
    }
}