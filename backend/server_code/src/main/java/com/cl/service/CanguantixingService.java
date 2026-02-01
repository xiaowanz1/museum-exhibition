package com.cl.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.CanguantixingEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.CanguantixingView;


/**
 * 参观提醒
 *
 * @author 
 * @email 
 * @date 2025-04-25 11:16:10
 */
public interface CanguantixingService extends IService<CanguantixingEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<CanguantixingView> selectListView(QueryWrapper<CanguantixingEntity> wrapper);
   	
   	CanguantixingView selectView(@Param("ew") QueryWrapper<CanguantixingEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<CanguantixingEntity> wrapper);
   	

}

