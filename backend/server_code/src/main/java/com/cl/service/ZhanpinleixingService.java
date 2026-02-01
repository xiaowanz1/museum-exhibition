package com.cl.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.ZhanpinleixingEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ZhanpinleixingView;


/**
 * 展品类型
 *
 * @author 
 * @email 
 * @date 2025-04-25 11:16:09
 */
public interface ZhanpinleixingService extends IService<ZhanpinleixingEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ZhanpinleixingView> selectListView(QueryWrapper<ZhanpinleixingEntity> wrapper);
   	
   	ZhanpinleixingView selectView(@Param("ew") QueryWrapper<ZhanpinleixingEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<ZhanpinleixingEntity> wrapper);
   	

}

