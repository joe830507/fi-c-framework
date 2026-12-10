package com.fic.framework.web.api;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fic.framework.dto.OptionItem;
import com.fic.framework.service.OptionService;

@RestController
@RequestMapping("/api/options")
public class OptionApiController {

    private final OptionService optionService;

    public OptionApiController(OptionService optionService) {
        this.optionService = optionService;
    }

    /** 動態下拉選單：GET /api/options/{type}，type = category | dept | region | owner */
    @GetMapping("/{type}")
    public List<OptionItem> list(@PathVariable String type) {
        return optionService.findByType(type);
    }
}
