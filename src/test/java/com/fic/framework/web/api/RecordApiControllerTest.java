package com.fic.framework.web.api;

import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.matchesPattern;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.forwardedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit.jupiter.web.SpringJUnitWebConfig;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import com.fic.framework.config.RootConfig;
import com.fic.framework.config.WebConfig;

@SpringJUnitWebConfig({ RootConfig.class, WebConfig.class })
class RecordApiControllerTest {

    @Autowired
    private WebApplicationContext wac;

    private MockMvc mvc;

    @BeforeEach
    void setUp() {
        mvc = MockMvcBuilders.webAppContextSetup(wac).build();
    }

    @Test
    void pageRendersJsp() throws Exception {
        mvc.perform(get("/module1/item1"))
                .andExpect(status().isOk())
                .andExpect(forwardedUrl("/WEB-INF/views/module1/item1.jsp"));
    }

    @Test
    void searchFiltersByStatusAndCategory() throws Exception {
        mvc.perform(post("/api/records/search")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"field07\":\"INACTIVE\",\"field11\":\"A\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*].status", everyItem(is("INACTIVE"))))
                .andExpect(jsonPath("$[*].category", everyItem(is("A"))))
                .andExpect(jsonPath("$[0].createdDate", matchesPattern("\\d{4}-\\d{2}-\\d{2}")));
    }

    @Test
    void createThenUpdate() throws Exception {
        mvc.perform(post("/api/records")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"code\":\"X001\",\"name\":\"新資料\",\"status\":\"ACTIVE\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name", is("新資料")));

        mvc.perform(put("/api/records/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"code\":\"R0001\",\"name\":\"改過\",\"status\":\"ACTIVE\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.name", is("改過")));
    }

    @Test
    void createWithoutNameReturns400() throws Exception {
        mvc.perform(post("/api/records")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"code\":\"X002\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message", is("名稱為必填")));
    }

    @Test
    void unknownIdReturns404() throws Exception {
        mvc.perform(get("/api/records/99999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void optionsByType() throws Exception {
        mvc.perform(get("/api/options/category"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(3)))
                .andExpect(jsonPath("$[0].value", is("A")));
    }
}
