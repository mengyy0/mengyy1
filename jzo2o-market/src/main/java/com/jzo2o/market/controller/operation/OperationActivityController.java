package com.jzo2o.market.controller.operation;

import com.jzo2o.common.model.PageResult;
import com.jzo2o.market.model.dto.request.ActivityQueryForPageReqDTO;
import com.jzo2o.market.model.dto.request.ActivitySaveReqDTO;
import com.jzo2o.market.model.dto.response.ActivityInfoResDTO;
import com.jzo2o.market.service.IActivityService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * 运营端-优惠券活动相关接口
 *
 * @author itcast
 */
@Validated
@RestController("operationActivityController")
@RequestMapping("/operation/activity")
@Api(tags = "运营端-优惠券活动相关接口")
public class OperationActivityController {

    @Resource
    private IActivityService activityService;

    @PostMapping("/save")
    @ApiOperation("保存优惠券活动，新增或修改")
    public void save(@Validated @RequestBody ActivitySaveReqDTO reqDTO) {
        activityService.save(reqDTO);
    }

    @GetMapping("/page")
    @ApiOperation("分页查询优惠券活动")
    public PageResult<ActivityInfoResDTO> queryForPage(ActivityQueryForPageReqDTO reqDTO) {
        return activityService.queryForPage(reqDTO);
    }

    @GetMapping("/{id}")
    @ApiOperation("查询优惠券活动详情")
    @ApiImplicitParam(name = "id", value = "活动id", required = true, dataTypeClass = Long.class)
    public ActivityInfoResDTO queryById(@PathVariable("id") Long id) {
        return activityService.queryById(id);
    }

    @PostMapping("/revoke/{id}")
    @ApiOperation("撤销活动")
    @ApiImplicitParam(name = "id", value = "活动id", required = true, dataTypeClass = Long.class)
    public void revoke(@PathVariable("id") Long id) {
        activityService.revoke(id);
    }

}
