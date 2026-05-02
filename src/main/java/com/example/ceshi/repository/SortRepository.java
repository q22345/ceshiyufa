package com.example.ceshi.repository;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

/**
 * 数据访问层：这里没有连接数据库，只负责隔离数据复制逻辑。
 *
 * <p>真实项目中，本层通常用于访问 MySQL、Redis 或其他外部数据源。</p>
 */
@Repository
public class SortRepository {

    public List<Integer> copyNumbers(List<Integer> numbers) {
        if (numbers == null) {
            return new ArrayList<>();
        }
        return new ArrayList<>(numbers);
    }
}
