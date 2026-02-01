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

import com.cl.entity.YoulanluxianEntity;
import com.cl.entity.view.YoulanluxianView;

import com.cl.service.YoulanluxianService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;
import java.io.IOException;
import com.cl.service.StoreupService;
import com.cl.entity.StoreupEntity;

/**
 * 游览路线
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-25 11:16:09
 */
@RestController
@RequestMapping("/youlanluxian")
public class YoulanluxianController {
    @Autowired
    private YoulanluxianService youlanluxianService;

    @Autowired
    private StoreupService storeupService;






    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,YoulanluxianEntity youlanluxian,
                                                                                                                                        HttpServletRequest request){
                                    QueryWrapper<YoulanluxianEntity> ew = new QueryWrapper<YoulanluxianEntity>();
                                                                                                                                                                                                            
        //authTable:$authTable
        
        
        PageUtils page = youlanluxianService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, youlanluxian), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,YoulanluxianEntity youlanluxian,
		HttpServletRequest request){
        QueryWrapper<YoulanluxianEntity> ew = new QueryWrapper<YoulanluxianEntity>();

		PageUtils page = youlanluxianService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, youlanluxian), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( YoulanluxianEntity youlanluxian){
       	QueryWrapper<YoulanluxianEntity> ew = new QueryWrapper<YoulanluxianEntity>();
      	ew.allEq(MPUtil.allEQMapPre( youlanluxian, "youlanluxian"));
        return R.ok().put("data", youlanluxianService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(YoulanluxianEntity youlanluxian){
        QueryWrapper< YoulanluxianEntity> ew = new QueryWrapper< YoulanluxianEntity>();
 		ew.allEq(MPUtil.allEQMapPre( youlanluxian, "youlanluxian"));
		YoulanluxianView youlanluxianView =  youlanluxianService.selectView(ew);
		return R.ok("查询游览路线成功").put("data", youlanluxianView);
    }

    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        YoulanluxianEntity youlanluxian = youlanluxianService.getById(id);
		youlanluxian = youlanluxianService.selectView(new QueryWrapper<YoulanluxianEntity>().eq("id", id));
        return R.ok().put("data", youlanluxian);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        YoulanluxianEntity youlanluxian = youlanluxianService.getById(id);
		youlanluxian = youlanluxianService.selectView(new QueryWrapper<YoulanluxianEntity>().eq("id", id));
        return R.ok().put("data", youlanluxian);
    }




    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody YoulanluxianEntity youlanluxian, HttpServletRequest request){
        //ValidatorUtils.validateEntity(youlanluxian);
        youlanluxianService.save(youlanluxian);
        return R.ok().put("data",youlanluxian.getId());
    }

    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody YoulanluxianEntity youlanluxian, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(youlanluxian);
        youlanluxianService.save(youlanluxian);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody YoulanluxianEntity youlanluxian, HttpServletRequest request){
        //ValidatorUtils.validateEntity(youlanluxian);
        youlanluxianService.updateById(youlanluxian);//全部更新
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        youlanluxianService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }











}
