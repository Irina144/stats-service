package ru.netology.stats;

public class StatsService {

    public long sum(long[] sales) {
        long total = 0;
        for (long s : sales) total += s;
        return total;
    }

    public long average(long[] sales) {
        if (sales.length == 0) return 0;
        return sum(sales) / sales.length;
    }

    public int monthOfMax(long[] sales) {
        int maxMonth = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= sales[maxMonth]) maxMonth = i;
        }
        return maxMonth + 1;
    }

    public int monthOfMin(long[] sales) {
        int minMonth = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] <= sales[minMonth]) minMonth = i;
        }
        return minMonth + 1;
    }

    public int countBelowAverage(long[] sales) {
        long avg = average(sales);
        int count = 0;
        for (long s : sales) if (s < avg) count++;
        return count;
    }

    public int countAboveAverage(long[] sales) {
        long avg = average(sales);
        int count = 0;
        for (long s : sales) if (s > avg) count++;
        return count;
    }
}