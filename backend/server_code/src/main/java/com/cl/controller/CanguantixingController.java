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

import com.cl.entity.CanguantixingEntity;
import com.cl.entity.view.CanguantixingView;

import com.cl.service.CanguantixingService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;
import java.io.IOException;

/**
 * 参观提醒
 * 后端接口
 * @author 
 * @email 
 * @date 2025-04-25 11:16:10
 */
@RestController
@RequestMapping("/canguantixing")
public class CanguantixingController {
    @Autowired
    private CanguantixingService canguantixingService;







    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,CanguantixingEntity canguantixing,
                                                                                HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                                                if(tableName.equals("yonghu")) {
                    canguantixing.setZhanghao((String)request.getSession().getAttribute("username"));
                                    }
                                                                QueryWrapper<CanguantixingEntity> ew = new QueryWrapper<CanguantixingEntity>();
                                                                                                                    
        //authTable:是
        
        
        PageUtils page = canguantixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, canguantixing), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,CanguantixingEntity canguantixing,
		HttpServletRequest request){
        QueryWrapper<CanguantixingEntity> ew = new QueryWrapper<CanguantixingEntity>();

		PageUtils page = canguantixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, canguantixing), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( CanguantixingEntity canguantixing){
       	QueryWrapper<CanguantixingEntity> ew = new QueryWrapper<CanguantixingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( canguantixing, "canguantixing"));
        return R.ok().put("data", canguantixingService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(CanguantixingEntity canguantixing){
        QueryWrapper< CanguantixingEntity> ew = new QueryWrapper< CanguantixingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( canguantixing, "canguantixing"));
		CanguantixingView canguantixingView =  canguantixingService.selectView(ew);
		return R.ok("查询参观提醒成功").put("data", canguantixingView);
    }

    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        CanguantixingEntity canguantixing = canguantixingService.getById(id);
		canguantixing = canguantixingService.selectView(new QueryWrapper<CanguantixingEntity>().eq("id", id));
        return R.ok().put("data", canguantixing);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        CanguantixingEntity canguantixing = canguantixingService.getById(id);
		canguantixing = canguantixingService.selectView(new QueryWrapper<CanguantixingEntity>().eq("id", id));
        return R.ok().put("data", canguantixing);
    }




    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody CanguantixingEntity canguantixing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(canguantixing);
        canguantixingService.save(canguantixing);
        return R.ok().put("data",canguantixing.getId());
    }

    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody CanguantixingEntity canguantixing, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(canguantixing);
        canguantixingService.save(canguantixing);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody CanguantixingEntity canguantixing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(canguantixing);
        canguantixingService.updateById(canguantixing);//全部更新
        return R.ok();
    }





    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        canguantixingService.removeBatchByIds(Arrays.asList(ids));
        return R.ok();
    }











}
