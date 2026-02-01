package com.cl.dao;

import com.cl.entity.ZhanpinleixingEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ZhanpinleixingView;


/**
 * 展品类型
 * 
 * @author 
 * @email 
 * @date 2025-04-25 11:16:09
 */
public interface ZhanpinleixingDao extends BaseMapper<ZhanpinleixingEntity> {
	
	List<ZhanpinleixingView> selectListView(@Param("ew") QueryWrapper<ZhanpinleixingEntity> wrapper);

	List<ZhanpinleixingView> selectListView(@Param("page")Page page,@Param("ew") QueryWrapper<ZhanpinleixingEntity> wrapper);
	
	ZhanpinleixingView selectView(@Param("ew") QueryWrapper<ZhanpinleixingEntity> wrapper);


}
