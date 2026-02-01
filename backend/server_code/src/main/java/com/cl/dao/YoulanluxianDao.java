package com.cl.dao;

import com.cl.entity.YoulanluxianEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YoulanluxianView;


/**
 * 游览路线
 * 
 * @author 
 * @email 
 * @date 2025-04-25 11:16:09
 */
public interface YoulanluxianDao extends BaseMapper<YoulanluxianEntity> {
	
	List<YoulanluxianView> selectListView(@Param("ew") QueryWrapper<YoulanluxianEntity> wrapper);

	List<YoulanluxianView> selectListView(@Param("page")Page page,@Param("ew") QueryWrapper<YoulanluxianEntity> wrapper);
	
	YoulanluxianView selectView(@Param("ew") QueryWrapper<YoulanluxianEntity> wrapper);


}
