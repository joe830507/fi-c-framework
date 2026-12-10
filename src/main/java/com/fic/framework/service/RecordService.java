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

import com.fic.framework.dto.RecordDto;
import com.fic.framework.dto.RecordSearchCriteria;

/**
 * Section 4 資料（mock，存在記憶體，重啟即重置）。之後改成 DAO / Mapper。
 */
@Service
public class RecordService {

    private static final String[] CATEGORIES = { "A", "B", "C" };

    private final Map<Long, RecordDto> store = new ConcurrentHashMap<>();
    private final AtomicLong idSeq = new AtomicLong();

    public RecordService() {
        for (int i = 1; i <= 35; i++) {
            RecordDto r = new RecordDto();
            r.setCode(String.format("R%04d", i));
            r.setName("測試資料 " + i);
            r.setCategory(CATEGORIES[i % CATEGORIES.length]);
            r.setStatus(i % 4 == 0 ? "INACTIVE" : "ACTIVE");
            r.setRemark("備註 " + i);
            r.setCreatedDate(LocalDate.now().minusDays(i));
            insert(r);
        }
    }

    public List<RecordDto> search(RecordSearchCriteria c) {
        return store.values().stream()
                .filter(r -> !StringUtils.hasText(c.getField01()) || r.getName().contains(c.getField01().trim()))
                .filter(r -> !StringUtils.hasText(c.getField02()) || r.getCode().contains(c.getField02().trim()))
                .filter(r -> !StringUtils.hasText(c.getField07()) || r.getStatus().equals(c.getField07()))
                .filter(r -> !StringUtils.hasText(c.getField11()) || r.getCategory().equals(c.getField11()))
                .sorted(Comparator.comparing(RecordDto::getId))
                .collect(Collectors.toList());
    }

    public RecordDto findById(Long id) {
        RecordDto r = store.get(id);
        if (r == null) {
            throw new NotFoundException("找不到資料，id=" + id);
        }
        return r;
    }

    public RecordDto create(RecordDto input) {
        validate(input);
        input.setCreatedDate(LocalDate.now());
        return insert(input);
    }

    public RecordDto update(Long id, RecordDto input) {
        validate(input);
        RecordDto existing = findById(id);
        input.setId(existing.getId());
        input.setCreatedDate(existing.getCreatedDate());
        store.put(id, input);
        return input;
    }

    private RecordDto insert(RecordDto r) {
        r.setId(idSeq.incrementAndGet());
        store.put(r.getId(), r);
        return r;
    }

    private void validate(RecordDto r) {
        if (!StringUtils.hasText(r.getCode())) {
            throw new IllegalArgumentException("編號為必填");
        }
        if (!StringUtils.hasText(r.getName())) {
            throw new IllegalArgumentException("名稱為必填");
        }
    }
}
