package com.example.ceshi.service;

import com.example.ceshi.model.SortResponse;

import java.util.List;

/**
 * 业务层接口：定义排序业务能力。
 */
public interface SortService {

    SortResponse bubbleSort(List<Integer> numbers);
}
