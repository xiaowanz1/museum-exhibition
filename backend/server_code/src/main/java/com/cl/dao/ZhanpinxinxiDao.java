package com.cl.dao;

import com.cl.entity.ZhanpinxinxiEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ZhanpinxinxiView;


/**
 * 展品信息
 * 
 * @author 
 * @email 
 * @date 2025-04-25 11:16:09
 */
public interface ZhanpinxinxiDao extends BaseMapper<ZhanpinxinxiEntity> {
	
	List<ZhanpinxinxiView> selectListView(@Param("ew") QueryWrapper<ZhanpinxinxiEntity> wrapper);

	List<ZhanpinxinxiView> selectListView(@Param("page")Page page,@Param("ew") QueryWrapper<ZhanpinxinxiEntity> wrapper);
	
	ZhanpinxinxiView selectView(@Param("ew") QueryWrapper<ZhanpinxinxiEntity> wrapper);


    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<ZhanpinxinxiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<ZhanpinxinxiEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") QueryWrapper<ZhanpinxinxiEntity> wrapper);



}
