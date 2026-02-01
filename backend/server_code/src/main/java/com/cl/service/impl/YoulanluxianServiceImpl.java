package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;


import com.cl.dao.YoulanluxianDao;
import com.cl.entity.YoulanluxianEntity;
import com.cl.service.YoulanluxianService;
import com.cl.entity.view.YoulanluxianView;

@Service("youlanluxianService")
public class YoulanluxianServiceImpl extends ServiceImpl<YoulanluxianDao, YoulanluxianEntity> implements YoulanluxianService {



    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<YoulanluxianEntity> page = baseMapper.selectPage(new Query<YoulanluxianEntity>(params).getPage(),new QueryWrapper<YoulanluxianEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<YoulanluxianEntity> wrapper) {
        Page<YoulanluxianEntity> page = baseMapper.selectPage(new Query<YoulanluxianEntity>(params).getPage(),wrapper);
        Page<YoulanluxianView> pageVo = (Page<YoulanluxianView>)page.convert(YoulanluxianView::new);
	    return new PageUtils(pageVo);
 	}
    
	@Override
	public List<YoulanluxianView> selectListView(QueryWrapper<YoulanluxianEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public YoulanluxianView selectView(QueryWrapper<YoulanluxianEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
