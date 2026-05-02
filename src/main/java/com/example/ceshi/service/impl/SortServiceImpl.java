package com.example.ceshi.service.impl;

import com.example.ceshi.model.SortResponse;
import com.example.ceshi.repository.SortRepository;
import com.example.ceshi.service.SortService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 业务层实现：编写具体的冒泡排序算法。
 */
@Service
public class SortServiceImpl implements SortService {

    private final SortRepository sortRepository;

    public SortServiceImpl(SortRepository sortRepository) {
        this.sortRepository = sortRepository;
    }

    /**
     * 冒泡排序：
     * 每一轮比较相邻两个数字，如果前一个比后一个大，就交换位置。
     * 一轮结束后，当前未排序区间里最大的数字会“冒泡”到末尾。
     */
    @Override
    public SortResponse bubbleSort(List<Integer> numbers) {
        List<Integer> originalNumbers = sortRepository.copyNumbers(numbers);
        List<Integer> sortedNumbers = sortRepository.copyNumbers(numbers);

        for (int i = 0; i < sortedNumbers.size() - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < sortedNumbers.size() - 1 - i; j++) {
                if (sortedNumbers.get(j) > sortedNumbers.get(j + 1)) {
                    int temp = sortedNumbers.get(j);
                    sortedNumbers.set(j, sortedNumbers.get(j + 1));
                    sortedNumbers.set(j + 1, temp);
                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }

        return new SortResponse("Bubble Sort", originalNumbers, sortedNumbers);
    }
}
