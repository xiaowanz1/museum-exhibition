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

import com.cl.entity.ShejiaofenxiangEntity;
import com.cl.entity.view.ShejiaofenxiangView;

import com.cl.service.ShejiaofenxiangService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 社交分享
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-25 11:16:10
 */
@RestController
@RequestMapping("/shejiaofenxiang")
public class ShejiaofenxiangController {
    @Autowired
    private ShejiaofenxiangService shejiaofenxiangService;







    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ShejiaofenxiangEntity shejiaofenxiang,
                                                                                HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                                                if(tableName.equals("yonghu")) {
                    shejiaofenxiang.setZhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                QueryWrapper<ShejiaofenxiangEntity> ew = new QueryWrapper<ShejiaofenxiangEntity>();
                                                                                                                    
        //authTable:是
        
        
        PageUtils page = shejiaofenxiangService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shejiaofenxiang), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,ShejiaofenxiangEntity shejiaofenxiang,
		HttpServletRequest request){
        QueryWrapper<ShejiaofenxiangEntity> ew = new QueryWrapper<ShejiaofenxiangEntity>();

		PageUtils page = shejiaofenxiangService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shejiaofenxiang), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ShejiaofenxiangEntity shejiaofenxiang){
       	QueryWrapper<ShejiaofenxiangEntity> ew = new QueryWrapper<ShejiaofenxiangEntity>();
      	ew.allEq(MPUtil.allEQMapPre( shejiaofenxiang, "shejiaofenxiang"));
        return R.ok().put("data", shejiaofenxiangService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ShejiaofenxiangEntity shejiaofenxiang){
        QueryWrapper< ShejiaofenxiangEntity> ew = new QueryWrapper< ShejiaofenxiangEntity>();
 		ew.allEq(MPUtil.allEQMapPre( shejiaofenxiang, "shejiaofenxiang"));
		ShejiaofenxiangView shejiaofenxiangView =  shejiaofenxiangService.selectView(ew);
		return R.ok("查询社交分享成功").put("data", shejiaofenxiangView);
    }

    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ShejiaofenxiangEntity shejiaofenxiang = shejiaofenxiangService.getById(id);
		shejiaofenxiang = shejiaofenxiangService.selectView(new QueryWrapper<ShejiaofenxiangEntity>().eq("id", id));
        return R.ok().put("data", shejiaofenxiang);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ShejiaofenxiangEntity shejiaofenxiang = shejiaofenxiangService.getById(id);
		shejiaofenxiang = shejiaofenxiangService.selectView(new QueryWrapper<ShejiaofenxiangEntity>().eq("id", id));
        return R.ok().put("data", shejiaofenxiang);
    }




    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ShejiaofenxiangEntity shejiaofenxiang, HttpServletRequest request){
        //ValidatorUtils.validateEntity(shejiaofenxiang);
        shejiaofenxiangService.save(shejiaofenxiang);
        return R.ok().put("data",shejiaofenxiang.getId());
    }

    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ShejiaofenxiangEntity shejiaofenxiang, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(shejiaofenxiang);
        shejiaofenxiangService.save(shejiaofenxiang);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ShejiaofenxiangEntity shejiaofenxiang, HttpServletRequest request){
        //ValidatorUtils.validateEntity(shejiaofenxiang);
        shejiaofenxiangService.updateById(shejiaofenxiang);//全部更新
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        shejiaofenxiangService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }











}
