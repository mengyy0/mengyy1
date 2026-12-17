package com.jzo2o.market.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jzo2o.market.model.domain.Activity;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author itcast
 * @since 2023-09-16
 */
public interface ActivityMapper extends BaseMapper<Activity> {

    /**
     * 扣减活动库存，使用乐观锁防止超卖
     *
     * @param id  活动id
     * @param num 扣减数量
     * @return 影响行数，0表示库存不足
     */
    @Update("update activity set stock_num = stock_num - #{num} where id = #{id} and stock_num >= #{num}")
    int updateStockNum(@Param("id") Long id, @Param("num") Integer num);

}
