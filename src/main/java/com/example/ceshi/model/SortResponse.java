package com.example.ceshi.model;

import java.util.List;

/**
 * 响应对象：返回原始数组、排序结果和算法名称。
 */
public record SortResponse(
        String algorithm,
        List<Integer> originalNumbers,
        List<Integer> sortedNumbers
) {
}
