package com.cl.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.ZhanpinxinxiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ZhanpinxinxiView;


/**
 * 展品信息
 *
 * @author 
 * @email 
 * @date 2025-04-25 11:16:09
 */
public interface ZhanpinxinxiService extends IService<ZhanpinxinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ZhanpinxinxiView> selectListView(QueryWrapper<ZhanpinxinxiEntity> wrapper);
   	
   	ZhanpinxinxiView selectView(@Param("ew") QueryWrapper<ZhanpinxinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<ZhanpinxinxiEntity> wrapper);
   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,QueryWrapper<ZhanpinxinxiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,QueryWrapper<ZhanpinxinxiEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,QueryWrapper<ZhanpinxinxiEntity> wrapper);



}

