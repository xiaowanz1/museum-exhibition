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

import com.cl.entity.MenpiaoxinxiEntity;
import com.cl.entity.view.MenpiaoxinxiView;

import com.cl.service.MenpiaoxinxiService;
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
 * 门票信息
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-25 11:16:09
 */
@RestController
@RequestMapping("/menpiaoxinxi")
public class MenpiaoxinxiController {
    @Autowired
    private MenpiaoxinxiService menpiaoxinxiService;

    @Autowired
    private StoreupService storeupService;






    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,MenpiaoxinxiEntity menpiaoxinxi,
                                                                                                                    HttpServletRequest request){
                                    QueryWrapper<MenpiaoxinxiEntity> ew = new QueryWrapper<MenpiaoxinxiEntity>();
                                                                                                                                                                                
        //authTable:$authTable
        
        
        PageUtils page = menpiaoxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, menpiaoxinxi), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,MenpiaoxinxiEntity menpiaoxinxi,
		HttpServletRequest request){
        QueryWrapper<MenpiaoxinxiEntity> ew = new QueryWrapper<MenpiaoxinxiEntity>();

		PageUtils page = menpiaoxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, menpiaoxinxi), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( MenpiaoxinxiEntity menpiaoxinxi){
       	QueryWrapper<MenpiaoxinxiEntity> ew = new QueryWrapper<MenpiaoxinxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( menpiaoxinxi, "menpiaoxinxi"));
        return R.ok().put("data", menpiaoxinxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(MenpiaoxinxiEntity menpiaoxinxi){
        QueryWrapper< MenpiaoxinxiEntity> ew = new QueryWrapper< MenpiaoxinxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( menpiaoxinxi, "menpiaoxinxi"));
		MenpiaoxinxiView menpiaoxinxiView =  menpiaoxinxiService.selectView(ew);
		return R.ok("查询门票信息成功").put("data", menpiaoxinxiView);
    }

    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        MenpiaoxinxiEntity menpiaoxinxi = menpiaoxinxiService.getById(id);
		menpiaoxinxi = menpiaoxinxiService.selectView(new QueryWrapper<MenpiaoxinxiEntity>().eq("id", id));
        return R.ok().put("data", menpiaoxinxi);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        MenpiaoxinxiEntity menpiaoxinxi = menpiaoxinxiService.getById(id);
		menpiaoxinxi = menpiaoxinxiService.selectView(new QueryWrapper<MenpiaoxinxiEntity>().eq("id", id));
        return R.ok().put("data", menpiaoxinxi);
    }




    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody MenpiaoxinxiEntity menpiaoxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(menpiaoxinxi);
        menpiaoxinxiService.save(menpiaoxinxi);
        return R.ok().put("data",menpiaoxinxi.getId());
    }

    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody MenpiaoxinxiEntity menpiaoxinxi, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(menpiaoxinxi);
        menpiaoxinxiService.save(menpiaoxinxi);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody MenpiaoxinxiEntity menpiaoxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(menpiaoxinxi);
        menpiaoxinxiService.updateById(menpiaoxinxi);//全部更新
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        menpiaoxinxiService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }











}
