package com.cl.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import jakarta.servlet.http.HttpServletRequest;

import com.cl.utils.ValidatorUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cl.annotation.IgnoreAuth;

import com.cl.entity.ZhanpinleixingEntity;
import com.cl.entity.view.ZhanpinleixingView;

import com.cl.service.ZhanpinleixingService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 展品类型
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-25 11:16:09
 */
@RestController
@RequestMapping("/zhanpinleixing")
public class ZhanpinleixingController {
    @Autowired
    private ZhanpinleixingService zhanpinleixingService;







    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ZhanpinleixingEntity zhanpinleixing,
                                            HttpServletRequest request){
                                    QueryWrapper<ZhanpinleixingEntity> ew = new QueryWrapper<ZhanpinleixingEntity>();
                                                        
        //authTable:$authTable
        
        
        PageUtils page = zhanpinleixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zhanpinleixing), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,ZhanpinleixingEntity zhanpinleixing,
		HttpServletRequest request){
        QueryWrapper<ZhanpinleixingEntity> ew = new QueryWrapper<ZhanpinleixingEntity>();

		PageUtils page = zhanpinleixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zhanpinleixing), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ZhanpinleixingEntity zhanpinleixing){
       	QueryWrapper<ZhanpinleixingEntity> ew = new QueryWrapper<ZhanpinleixingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( zhanpinleixing, "zhanpinleixing"));
        return R.ok().put("data", zhanpinleixingService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ZhanpinleixingEntity zhanpinleixing){
        QueryWrapper< ZhanpinleixingEntity> ew = new QueryWrapper< ZhanpinleixingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( zhanpinleixing, "zhanpinleixing"));
		ZhanpinleixingView zhanpinleixingView =  zhanpinleixingService.selectView(ew);
		return R.ok("查询展品类型成功").put("data", zhanpinleixingView);
    }

    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ZhanpinleixingEntity zhanpinleixing = zhanpinleixingService.getById(id);
		zhanpinleixing = zhanpinleixingService.selectView(new QueryWrapper<ZhanpinleixingEntity>().eq("id", id));
        return R.ok().put("data", zhanpinleixing);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ZhanpinleixingEntity zhanpinleixing = zhanpinleixingService.getById(id);
		zhanpinleixing = zhanpinleixingService.selectView(new QueryWrapper<ZhanpinleixingEntity>().eq("id", id));
        return R.ok().put("data", zhanpinleixing);
    }




    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ZhanpinleixingEntity zhanpinleixing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zhanpinleixing);
        zhanpinleixingService.save(zhanpinleixing);
        return R.ok().put("data",zhanpinleixing.getId());
    }

    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ZhanpinleixingEntity zhanpinleixing, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(zhanpinleixing);
        zhanpinleixingService.save(zhanpinleixing);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ZhanpinleixingEntity zhanpinleixing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zhanpinleixing);
        zhanpinleixingService.updateById(zhanpinleixing);//全部更新
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        zhanpinleixingService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }











}
