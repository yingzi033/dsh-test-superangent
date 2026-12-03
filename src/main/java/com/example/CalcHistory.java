package com.example;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * 保存最近计算记录的内存环形缓冲。
 *
 * <p>最多保留 {@value #CAPACITY} 条记录，超出后覆盖最旧的一条；不依赖数据库。
 * 公开方法均同步，保证并发请求下的线程安全。
 */
@Component
public class CalcHistory {

    /** 最多保留的历史记录条数。 */
    public static final int CAPACITY = 20;

    private final CalcRecord[] records = new CalcRecord[CAPACITY];
    private int start;
    private int size;

    /**
     * 追加一条记录；缓冲已满时覆盖最旧的一条。
     *
     * @param record 待保存的记录
     */
    public synchronized void add(CalcRecord record) {
        if (size < CAPACITY) {
            records[(start + size) % CAPACITY] = record;
            size++;
        } else {
            records[start] = record;
            start = (start + 1) % CAPACITY;
        }
    }

    /**
     * 返回最近的历史记录，最新的在前。
     *
     * @return 不可变的历史记录列表
     */
    public synchronized List<CalcRecord> recent() {
        List<CalcRecord> result = new ArrayList<>(size);
        for (int i = size - 1; i >= 0; i--) {
            result.add(records[(start + i) % CAPACITY]);
        }
        return List.copyOf(result);
    }

    /**
     * 清空全部历史记录。
     */
    public synchronized void clear() {
        for (int i = 0; i < CAPACITY; i++) {
            records[i] = null;
        }
        start = 0;
        size = 0;
    }
}
