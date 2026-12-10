package com.fic.framework.service;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.fic.framework.dto.Tab2ItemDto;

/**
 * Tab 2 清單資料（mock，存在記憶體）。
 */
@Service
public class Tab2ItemService {

    private final Map<Long, Tab2ItemDto> store = new ConcurrentHashMap<>();
    private final AtomicLong idSeq = new AtomicLong();

    public Tab2ItemService() {
        for (int i = 1; i <= 5; i++) {
            Tab2ItemDto item = new Tab2ItemDto();
            item.setName("項目 " + i);
            item.setDescription("說明 " + i);
            item.setCreatedDate(LocalDate.now().minusDays(i));
            insert(item);
        }
    }

    public List<Tab2ItemDto> findAll() {
        return store.values().stream()
                .sorted(Comparator.comparing(Tab2ItemDto::getId))
                .collect(Collectors.toList());
    }

    public Tab2ItemDto create(Tab2ItemDto input) {
        if (!StringUtils.hasText(input.getName())) {
            throw new IllegalArgumentException("名稱為必填");
        }
        input.setCreatedDate(LocalDate.now());
        return insert(input);
    }

    private Tab2ItemDto insert(Tab2ItemDto item) {
        item.setId(idSeq.incrementAndGet());
        store.put(item.getId(), item);
        return item;
    }
}
