package com.fic.framework.web.api;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.fic.framework.dto.RecordDto;
import com.fic.framework.dto.RecordSearchCriteria;
import com.fic.framework.service.RecordService;

@RestController
@RequestMapping("/api/records")
public class RecordApiController {

    private final RecordService recordService;

    public RecordApiController(RecordService recordService) {
        this.recordService = recordService;
    }

    /** btn 1 查詢 */
    @PostMapping("/search")
    public List<RecordDto> search(@RequestBody RecordSearchCriteria criteria) {
        return recordService.search(criteria);
    }

    /** 檢視 / 修改前載入 */
    @GetMapping("/{id}")
    public RecordDto get(@PathVariable Long id) {
        return recordService.findById(id);
    }

    /** btn 2 新增 */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RecordDto create(@RequestBody RecordDto input) {
        return recordService.create(input);
    }

    /** 修改 */
    @PutMapping("/{id}")
    public RecordDto update(@PathVariable Long id, @RequestBody RecordDto input) {
        return recordService.update(id, input);
    }
}
