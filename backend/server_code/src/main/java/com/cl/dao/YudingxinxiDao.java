package com.cl.dao;

import com.cl.entity.YudingxinxiEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YudingxinxiView;


/**
 * 预定信息
 * 
 * @author 
 * @email 
 * @date 2025-04-25 11:16:10
 */
public interface YudingxinxiDao extends BaseMapper<YudingxinxiEntity> {
	
	List<YudingxinxiView> selectListView(@Param("ew") QueryWrapper<YudingxinxiEntity> wrapper);

	List<YudingxinxiView> selectListView(@Param("page")Page page,@Param("ew") QueryWrapper<YudingxinxiEntity> wrapper);
	
	YudingxinxiView selectView(@Param("ew") QueryWrapper<YudingxinxiEntity> wrapper);


}
