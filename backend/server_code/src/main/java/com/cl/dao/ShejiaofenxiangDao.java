package com.cl.dao;

import com.cl.entity.ShejiaofenxiangEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ShejiaofenxiangView;


/**
 * 社交分享
 * 
 * @author 
 * @email 
 * @date 2025-04-25 11:16:10
 */
public interface ShejiaofenxiangDao extends BaseMapper<ShejiaofenxiangEntity> {
	
	List<ShejiaofenxiangView> selectListView(@Param("ew") QueryWrapper<ShejiaofenxiangEntity> wrapper);

	List<ShejiaofenxiangView> selectListView(@Param("page")Page page,@Param("ew") QueryWrapper<ShejiaofenxiangEntity> wrapper);
	
	ShejiaofenxiangView selectView(@Param("ew") QueryWrapper<ShejiaofenxiangEntity> wrapper);


}
