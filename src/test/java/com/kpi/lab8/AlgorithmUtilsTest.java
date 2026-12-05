 package com.kpi.lab8;

import org.junit.Assert;
import org.junit.Test;

public class AlgorithmUtilsTest {

    @Test
    public void findMinPositive_validArray_p() {
        int[] testArray = {15, 4, 23, 8, 42};
        Assert.assertEquals(4, AlgorithmUtils.findMinPositive(testArray));
    }

    @Test
    public void findMinPositive_containsNegative_n() {
        int[] testArray = {10, -3, 7};
        Assert.assertEquals(-1, AlgorithmUtils.findMinPositive(testArray));
    }

    @Test
    public void findMinPositive_nullArray_n() {
        Assert.assertEquals(-1, AlgorithmUtils.findMinPositive(null));
    }

    @Test
    public void sumNegativeArray_validArray_p() {
        int[] testArray = {-4, -10, -6};
        Assert.assertEquals(-20, AlgorithmUtils.sumNegativeArray(testArray));
    }

    @Test
    public void sumNegativeArray_containsPositive_n() {
        int[] testArray = {-4, 5, -6};
        Assert.assertEquals(0, AlgorithmUtils.sumNegativeArray(testArray));
    }

    @Test
    public void sumNegativeArray_nullArray_n() {
        Assert.assertEquals(0, AlgorithmUtils.sumNegativeArray(null));
    }

    @Test
    public void fibonacci_validIndex_p() {
        Assert.assertEquals(8L, AlgorithmUtils.fibonacci(6));
        Assert.assertEquals(0L, AlgorithmUtils.fibonacci(0));
    }

    @Test
    public void fibonacci_negativeIndex_n() {
        Assert.assertEquals(-1L, AlgorithmUtils.fibonacci(-5));
    }

    @Test
    public void calculateCurrent_validValues_p() {
        Assert.assertEquals(3.0, AlgorithmUtils.calculateCurrent(12.0, 4.0), 0.0001);
    }

    @Test
    public void calculateCurrent_zeroOrNegativeResistance_n() {
        Assert.assertEquals(-1.0, AlgorithmUtils.calculateCurrent(12.0, 0.0), 0.0001);
    }
}