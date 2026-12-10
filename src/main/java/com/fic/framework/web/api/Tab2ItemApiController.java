package com.fic.framework.web.api;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.fic.framework.dto.Tab2ItemDto;
import com.fic.framework.service.Tab2ItemService;

@RestController
@RequestMapping("/api/tab2-items")
public class Tab2ItemApiController {

    private final Tab2ItemService tab2ItemService;

    public Tab2ItemApiController(Tab2ItemService tab2ItemService) {
        this.tab2ItemService = tab2ItemService;
    }

    @GetMapping
    public List<Tab2ItemDto> list() {
        return tab2ItemService.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Tab2ItemDto create(@RequestBody Tab2ItemDto input) {
        return tab2ItemService.create(input);
    }
}
