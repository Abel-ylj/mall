package com.macro.mall.tiny;

import com.macro.mall.tiny.domain.AdminRoleDto;
import com.macro.mall.tiny.service.UmsAdminService;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;

@SpringBootTest
public class MallTinyApplicationTests {

    private static final Logger LOGGER = LoggerFactory.getLogger(MallTinyApplicationTests.class);


    @Resource
    UmsAdminService umsAdminService;

    @Test
    public void contextLoads() {
    }

    @Test
    public void testSelectUserResourceWithCate() {
        AdminRoleDto dto = umsAdminService.selectWithRoleList(3L);
        LOGGER.info("testOneToOne category={}",dto);

    }
}
