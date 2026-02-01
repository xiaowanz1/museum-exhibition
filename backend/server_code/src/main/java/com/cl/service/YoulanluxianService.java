package com.cl.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.YoulanluxianEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YoulanluxianView;


/**
 * 游览路线
 *
 * @author 
 * @email 
 * @date 2025-04-25 11:16:09
 */
public interface YoulanluxianService extends IService<YoulanluxianEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<YoulanluxianView> selectListView(QueryWrapper<YoulanluxianEntity> wrapper);
   	
   	YoulanluxianView selectView(@Param("ew") QueryWrapper<YoulanluxianEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<YoulanluxianEntity> wrapper);
   	

}

