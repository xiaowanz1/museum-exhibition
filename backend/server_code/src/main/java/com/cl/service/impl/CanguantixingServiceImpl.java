package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;


import com.cl.dao.CanguantixingDao;
import com.cl.entity.CanguantixingEntity;
import com.cl.service.CanguantixingService;
import com.cl.entity.view.CanguantixingView;

@Service("canguantixingService")
public class CanguantixingServiceImpl extends ServiceImpl<CanguantixingDao, CanguantixingEntity> implements CanguantixingService {



    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<CanguantixingEntity> page = baseMapper.selectPage(new Query<CanguantixingEntity>(params).getPage(),new QueryWrapper<CanguantixingEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<CanguantixingEntity> wrapper) {
        Page<CanguantixingEntity> page = baseMapper.selectPage(new Query<CanguantixingEntity>(params).getPage(),wrapper);
        Page<CanguantixingView> pageVo = (Page<CanguantixingView>)page.convert(CanguantixingView::new);
	    return new PageUtils(pageVo);
 	}
    
	@Override
	public List<CanguantixingView> selectListView(QueryWrapper<CanguantixingEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public CanguantixingView selectView(QueryWrapper<CanguantixingEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
