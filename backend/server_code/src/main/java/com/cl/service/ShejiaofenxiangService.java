package com.cl.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.ShejiaofenxiangEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ShejiaofenxiangView;


/**
 * 社交分享
 *
 * @author 
 * @email 
 * @date 2025-04-25 11:16:10
 */
public interface ShejiaofenxiangService extends IService<ShejiaofenxiangEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ShejiaofenxiangView> selectListView(QueryWrapper<ShejiaofenxiangEntity> wrapper);
   	
   	ShejiaofenxiangView selectView(@Param("ew") QueryWrapper<ShejiaofenxiangEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<ShejiaofenxiangEntity> wrapper);
   	

}

