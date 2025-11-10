

import com.mycompany.productsalesreport.ProductSales;

public class ProductSalesReport {
    public static void main(String[] args) {
        ProductSales ps = new ProductSales();

        // Test data
        int[][] sales = {
            {300, 150, 700},  // Year 1
            {250, 200, 600}   // Year 2
        };

        // Expected values
        int expectedTotal = 300 + 150 + 700 + 250 + 200 + 600; // 2200
        double expectedAverage = expectedTotal / 6.0;          // 366.666...
        int expectedMax = 700;
        int expectedMin = 150;

        // Actual values from ProductSales methods
        int actualTotal = ps.TotalSales(sales);
        double actualAverage = ps.AverageSales(sales);
        int actualMax = ps.MaxSale(sales);
        int actualMin = ps.MinSale(sales);

        // Manual test outputs
        System.out.println("---- ProductSales Manual Test ----");

        if (actualTotal == expectedTotal) System.out.println("PASS: TotalSales = " + actualTotal);
        else System.out.println("FAIL: TotalSales expected " + expectedTotal + " but got " + actualTotal);

        if (Math.round(actualAverage) == Math.round(expectedAverage)) System.out.println("PASS: AverageSales = " + actualAverage);
        else System.out.println("FAIL: AverageSales expected " + expectedAverage + " but got " + actualAverage);

        if (actualMax == expectedMax) System.out.println("PASS: MaxSale = " + actualMax);
        else System.out.println("FAIL: MaxSale expected " + expectedMax + " but got " + actualMax);

        if (actualMin == expectedMin) System.out.println("PASS: MinSale = " + actualMin);
        else System.out.println("FAIL: MinSale expected " + expectedMin + " but got " + actualMin);

        System.out.println("---- Test Completed ----");
    }
}
