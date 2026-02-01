package com.cl.dao;

import com.cl.entity.MenpiaoxinxiEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.MenpiaoxinxiView;


/**
 * 门票信息
 * 
 * @author 
 * @email 
 * @date 2025-04-25 11:16:09
 */
public interface MenpiaoxinxiDao extends BaseMapper<MenpiaoxinxiEntity> {
	
	List<MenpiaoxinxiView> selectListView(@Param("ew") QueryWrapper<MenpiaoxinxiEntity> wrapper);

	List<MenpiaoxinxiView> selectListView(@Param("page")Page page,@Param("ew") QueryWrapper<MenpiaoxinxiEntity> wrapper);
	
	MenpiaoxinxiView selectView(@Param("ew") QueryWrapper<MenpiaoxinxiEntity> wrapper);


}
