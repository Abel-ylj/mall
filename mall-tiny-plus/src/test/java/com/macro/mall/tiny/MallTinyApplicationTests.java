package com.macro.mall.tiny;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.macro.mall.tiny.modules.pms.mapper.PmsBrandMapper;
import com.macro.mall.tiny.modules.pms.model.PmsBrand;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;
import java.util.List;

@SpringBootTest
public class MallTinyApplicationTests {

    @Resource
    private PmsBrandMapper pmsBrandMapper;

    /**
     * 批量条件更新
     * @return
     */
    @Test
    public void batchUpdate() {
        // wrapper中直接放上查询条件eq，or
        LambdaUpdateWrapper<PmsBrand> wrapper = new LambdaUpdateWrapper<>();
        wrapper.setSql("product_count = IFNULL(product_count,0) + 1")
                .eq(PmsBrand::getFactoryStatus, 0)
                .or(wr -> wr.in(PmsBrand::getName,  new String[]{"三星", "华为"}));
        int r = pmsBrandMapper.update(null, wrapper);
        System.out.println(r);
    }

    /**
     * 批量条件更新
     * @return
     */
    @Test
    public void batchUpdateV2() {
        // wrapper中直接放上查询条件eq，or
        PmsBrand pmsBrand = new PmsBrand();
        pmsBrand.setName("三星_修改");

        LambdaUpdateWrapper<PmsBrand> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(PmsBrand::getName, "三星");
        int r = pmsBrandMapper.update(pmsBrand, updateWrapper);
        System.out.println(r);
    }

    @Test
    public void contextLoads() {
    }

}
