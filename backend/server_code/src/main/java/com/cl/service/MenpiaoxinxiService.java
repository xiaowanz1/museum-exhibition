package com.cl.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.MenpiaoxinxiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.MenpiaoxinxiView;


/**
 * 门票信息
 *
 * @author 
 * @email 
 * @date 2025-04-25 11:16:09
 */
public interface MenpiaoxinxiService extends IService<MenpiaoxinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<MenpiaoxinxiView> selectListView(QueryWrapper<MenpiaoxinxiEntity> wrapper);
   	
   	MenpiaoxinxiView selectView(@Param("ew") QueryWrapper<MenpiaoxinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<MenpiaoxinxiEntity> wrapper);
   	

}

