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

import com.entity.TiezixinxiEntity;
import com.entity.view.TiezixinxiView;

import com.service.TiezixinxiService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;
import com.service.StoreupService;
import com.entity.StoreupEntity;

/**
 * 帖子信息
 * 后端接口
 * @author 
 * @email 
 * @date 2026-01-06 22:35:13
 */
@RestController
@RequestMapping("/tiezixinxi")
public class TiezixinxiController {
    @Autowired
    private TiezixinxiService tiezixinxiService;

    @Autowired
    private StoreupService storeupService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,TiezixinxiEntity tiezixinxi,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			tiezixinxi.setZhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<TiezixinxiEntity> ew = new EntityWrapper<TiezixinxiEntity>();


        //查询结果
		PageUtils page = tiezixinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, tiezixinxi), params), params));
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
    public R list(@RequestParam Map<String, Object> params,TiezixinxiEntity tiezixinxi,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date fabushijianstart,
                @RequestParam(required = false) @DateTimeFormat(pattern="yyyy-MM-dd") Date fabushijianend,
                @RequestParam(required = false) Double thumbsupnumstart,
                @RequestParam(required = false) Double thumbsupnumend,
                @RequestParam(required = false) Double crazilynumstart,
                @RequestParam(required = false) Double crazilynumend,
                @RequestParam(required = false) Double discussnumstart,
                @RequestParam(required = false) Double discussnumend,
                @RequestParam(required = false) Double storeupnumstart,
                @RequestParam(required = false) Double storeupnumend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<TiezixinxiEntity> ew = new EntityWrapper<TiezixinxiEntity>();
        if(fabushijianstart!=null) ew.ge("fabushijian", fabushijianstart);
        if(fabushijianend!=null) ew.le("fabushijian", fabushijianend);
        if(thumbsupnumstart!=null) ew.ge("thumbsupnum", thumbsupnumstart);
        if(thumbsupnumend!=null) ew.le("thumbsupnum", thumbsupnumend);
        if(crazilynumstart!=null) ew.ge("crazilynum", crazilynumstart);
        if(crazilynumend!=null) ew.le("crazilynum", crazilynumend);
        if(discussnumstart!=null) ew.ge("discussnum", discussnumstart);
        if(discussnumend!=null) ew.le("discussnum", discussnumend);
        if(storeupnumstart!=null) ew.ge("storeupnum", storeupnumstart);
        if(storeupnumend!=null) ew.le("storeupnum", storeupnumend);

        //查询结果
		PageUtils page = tiezixinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, tiezixinxi), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }




	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( TiezixinxiEntity tiezixinxi){
       	EntityWrapper<TiezixinxiEntity> ew = new EntityWrapper<TiezixinxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( tiezixinxi, "tiezixinxi"));
        return R.ok().put("data", tiezixinxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(TiezixinxiEntity tiezixinxi){
        EntityWrapper< TiezixinxiEntity> ew = new EntityWrapper< TiezixinxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( tiezixinxi, "tiezixinxi"));
		TiezixinxiView tiezixinxiView =  tiezixinxiService.selectView(ew);
		return R.ok("查询帖子信息成功").put("data", tiezixinxiView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        TiezixinxiEntity tiezixinxi = tiezixinxiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(tiezixinxi,deSens);
        return R.ok().put("data", tiezixinxi);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        TiezixinxiEntity tiezixinxi = tiezixinxiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(tiezixinxi,deSens);
        return R.ok().put("data", tiezixinxi);
    }



    /**
     * 赞或踩
     */
    @RequestMapping("/thumbsup/{id}")
    public R vote(@PathVariable("id") String id,String type){
        TiezixinxiEntity tiezixinxi = tiezixinxiService.selectById(id);
        if(type.equals("1")) {
        	tiezixinxi.setThumbsupnum(tiezixinxi.getThumbsupnum()+1);
        } else {
        	tiezixinxi.setCrazilynum(tiezixinxi.getCrazilynum()+1);
        }
        tiezixinxiService.updateById(tiezixinxi);
        return R.ok("投票成功");
    }

    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @SysLog("新增帖子信息")
    public R save(@RequestBody TiezixinxiEntity tiezixinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(tiezixinxi);
        tiezixinxiService.insert(tiezixinxi);
        return R.ok().put("data",tiezixinxi.getId());
    }

    /**
     * 前台保存
     */
    @SysLog("新增帖子信息")
    @RequestMapping("/add")
    public R add(@RequestBody TiezixinxiEntity tiezixinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(tiezixinxi);
        tiezixinxiService.insert(tiezixinxi);
        return R.ok().put("data",tiezixinxi.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改帖子信息")
    public R update(@RequestBody TiezixinxiEntity tiezixinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(tiezixinxi);
        //全部更新
        tiezixinxiService.updateById(tiezixinxi);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    @SysLog("审核帖子信息")
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<TiezixinxiEntity> list = new ArrayList<TiezixinxiEntity>();
        for(Long id : ids) {
            TiezixinxiEntity tiezixinxi = tiezixinxiService.selectById(id);
            tiezixinxi.setSfsh(sfsh);
            tiezixinxi.setShhf(shhf);
            list.add(tiezixinxi);
        }
        tiezixinxiService.updateBatchById(list);
        return R.ok();
    }




    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除帖子信息")
    public R delete(@RequestBody Long[] ids){
        tiezixinxiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }










}
