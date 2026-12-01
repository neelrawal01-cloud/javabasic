package com.rays.custom.list;

import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.DoubleSummaryStatistics;
import java.util.IntSummaryStatistics;

public class TestStatisticalOperatios {
	public static void main(String[] args) {
		List<Integer> marks = Arrays.asList(80, 90, 75, 50, 45, 95, 75);
		IntSummaryStatistics mStats = marks.stream().mapToInt(x -> x).summaryStatistics();
		System.out.println(" Marks satistics");
		System.out.println("Max Marks " + mStats.getMax());
		System.out.println("Min Mrks " + mStats.getMin());
		System.out.println("Average marks " + mStats.getAverage());
		System.out.println("Sum: " + mStats.getSum());
		System.out.println();

		List<Double> accountBalance = Arrays.asList(10000.89, 20000.77, 5000.66, 5500.55, 7000.88, 50000.00);
		DoubleSummaryStatistics aStats = accountBalance.stream().mapToDouble(x -> x).summaryStatistics();
		System.out.println("balance statics");
		System.out.println("max balance " + aStats.getMax());
        System.out.println("Min Balance " + aStats.getMin());
		System.out.println("average balance " + aStats.getAverage());
		System.out.println("sum " + aStats.getSum());

	}

}
