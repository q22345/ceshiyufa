package com.example.ceshi.model;

import java.util.List;

/**
 * 请求对象：用于接收客户端传入的待排序数字列表。
 */
public record SortRequest(List<Integer> numbers) {
}
