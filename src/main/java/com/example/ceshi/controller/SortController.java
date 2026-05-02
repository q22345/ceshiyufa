package com.example.ceshi.controller;

import com.example.ceshi.model.SortRequest;
import com.example.ceshi.model.SortResponse;
import com.example.ceshi.service.SortService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 控制层：接收 HTTP 请求，并把排序任务交给 Service 层处理。
 */
@RestController
@RequestMapping("/api/sort")
public class SortController {

    private final SortService sortService;

    public SortController(SortService sortService) {
        this.sortService = sortService;
    }

    /**
     * GET 示例：
     * http://localhost:8080/api/sort/bubble?numbers=8,3,5,1,9,2
     */
    @GetMapping("/bubble")
    public SortResponse bubbleSort(@RequestParam List<Integer> numbers) {
        return sortService.bubbleSort(numbers);
    }

    /**
     * POST 示例：
     * {"numbers":[8,3,5,1,9,2]}
     */
    @PostMapping("/bubble")
    public SortResponse bubbleSort(@RequestBody SortRequest request) {
        return sortService.bubbleSort(request.numbers());
    }
}
