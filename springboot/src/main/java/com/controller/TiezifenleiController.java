package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.lang.*;
import java.math.*;
import com.utils.*;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;
import com.annotation.SysLog;

import com.entity.TiezifenleiEntity;
import com.entity.view.TiezifenleiView;

import com.service.TiezifenleiService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 帖子分类
 * 后端接口
 * @author 
 * @email 
 * @date 2026-01-06 22:35:13
 */
@RestController
@RequestMapping("/tiezifenlei")
public class TiezifenleiController {
    @Autowired
    private TiezifenleiService tiezifenleiService;










    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,TiezifenleiEntity tiezifenlei,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<TiezifenleiEntity> ew = new EntityWrapper<TiezifenleiEntity>();


        //查询结果
		PageUtils page = tiezifenleiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, tiezifenlei), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }


    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,TiezifenleiEntity tiezifenlei,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<TiezifenleiEntity> ew = new EntityWrapper<TiezifenleiEntity>();

        //查询结果
		PageUtils page = tiezifenleiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, tiezifenlei), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( TiezifenleiEntity tiezifenlei){
       	EntityWrapper<TiezifenleiEntity> ew = new EntityWrapper<TiezifenleiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( tiezifenlei, "tiezifenlei"));
        return R.ok().put("data", tiezifenleiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(TiezifenleiEntity tiezifenlei){
        EntityWrapper< TiezifenleiEntity> ew = new EntityWrapper< TiezifenleiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( tiezifenlei, "tiezifenlei"));
		TiezifenleiView tiezifenleiView =  tiezifenleiService.selectView(ew);
		return R.ok("查询帖子分类成功").put("data", tiezifenleiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        TiezifenleiEntity tiezifenlei = tiezifenleiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(tiezifenlei,deSens);
        return R.ok().put("data", tiezifenlei);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        TiezifenleiEntity tiezifenlei = tiezifenleiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(tiezifenlei,deSens);
        return R.ok().put("data", tiezifenlei);
    }




    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增帖子分类")
    public R save(@RequestBody TiezifenleiEntity tiezifenlei, HttpServletRequest request){
        //ValidatorUtils.validateEntity(tiezifenlei);
        tiezifenleiService.insert(tiezifenlei);
        return R.ok().put("data",tiezifenlei.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增帖子分类")
    @RequestMapping("/add")
    public R add(@RequestBody TiezifenleiEntity tiezifenlei, HttpServletRequest request){
        //ValidatorUtils.validateEntity(tiezifenlei);
        tiezifenleiService.insert(tiezifenlei);
        return R.ok().put("data",tiezifenlei.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改帖子分类")
    public R update(@RequestBody TiezifenleiEntity tiezifenlei, HttpServletRequest request){
        //ValidatorUtils.validateEntity(tiezifenlei);
        //全部更新
        tiezifenleiService.updateById(tiezifenlei);
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除帖子分类")
    public R delete(@RequestBody Long[] ids){
        tiezifenleiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
