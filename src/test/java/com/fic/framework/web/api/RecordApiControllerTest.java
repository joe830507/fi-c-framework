package com.fic.framework.web.api;

import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.matchesPattern;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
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
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.annotation.DirtiesContext.ClassMode;
import org.springframework.test.context.junit.jupiter.web.SpringJUnitWebConfig;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import com.fic.framework.config.RootConfig;
import com.fic.framework.config.WebConfig;

/** mock service 資料存在記憶體，每個測試後重建 context，避免測試互相影響。 */
@SpringJUnitWebConfig({ RootConfig.class, WebConfig.class })
@DirtiesContext(classMode = ClassMode.AFTER_EACH_TEST_METHOD)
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
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message", is("找不到資料，id=99999")));
    }

    @Test
    void searchToleratesRecordsWithoutStatusOrCategory() throws Exception {
        mvc.perform(post("/api/records")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"code\":\"X003\",\"name\":\"沒有狀態與類別\"}"))
                .andExpect(status().isCreated());

        mvc.perform(post("/api/records/search")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"field07\":\"ACTIVE\",\"field11\":\"B\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*].status", everyItem(is("ACTIVE"))))
                .andExpect(jsonPath("$[*].category", everyItem(is("B"))));
    }

    @Test
    void malformedJsonReturns400WithMessage() throws Exception {
        mvc.perform(post("/api/records")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{not json"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message", is("請求格式錯誤")));
    }

    @Test
    void invalidIdTypeReturns400WithMessage() throws Exception {
        mvc.perform(get("/api/records/abc"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message", is("請求格式錯誤")));
    }

    @Test
    void unsupportedMediaTypeReturns415WithMessage() throws Exception {
        mvc.perform(post("/api/records")
                        .contentType(MediaType.TEXT_PLAIN)
                        .content("code=X"))
                .andExpect(status().isUnsupportedMediaType())
                .andExpect(jsonPath("$.message", is("不支援的內容格式")));
    }

    /** 405 在找到 Controller 前發生，不經過 ApiExceptionHandler，只確認狀態碼。 */
    @Test
    void unsupportedMethodReturns405() throws Exception {
        mvc.perform(delete("/api/records/1"))
                .andExpect(status().isMethodNotAllowed());
    }

    @Test
    void optionsByType() throws Exception {
        mvc.perform(get("/api/options/category"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(3)))
                .andExpect(jsonPath("$[0].value", is("A")));
    }
}
