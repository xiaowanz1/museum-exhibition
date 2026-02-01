package com.cl.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.YudingxinxiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YudingxinxiView;


/**
 * 预定信息
 *
 * @author 
 * @email 
 * @date 2025-04-25 11:16:10
 */
public interface YudingxinxiService extends IService<YudingxinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<YudingxinxiView> selectListView(QueryWrapper<YudingxinxiEntity> wrapper);
   	
   	YudingxinxiView selectView(@Param("ew") QueryWrapper<YudingxinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<YudingxinxiEntity> wrapper);
   	

}

