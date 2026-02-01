package com.cl.dao;

import com.cl.entity.CanguantixingEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.CanguantixingView;


/**
 * 参观提醒
 * 
 * @author 
 * @email 
 * @date 2025-04-25 11:16:10
 */
public interface CanguantixingDao extends BaseMapper<CanguantixingEntity> {
	
	List<CanguantixingView> selectListView(@Param("ew") QueryWrapper<CanguantixingEntity> wrapper);

	List<CanguantixingView> selectListView(@Param("page")Page page,@Param("ew") QueryWrapper<CanguantixingEntity> wrapper);
	
	CanguantixingView selectView(@Param("ew") QueryWrapper<CanguantixingEntity> wrapper);


}
