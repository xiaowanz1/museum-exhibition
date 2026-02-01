package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;


import com.cl.dao.ZhanpinleixingDao;
import com.cl.entity.ZhanpinleixingEntity;
import com.cl.service.ZhanpinleixingService;
import com.cl.entity.view.ZhanpinleixingView;

@Service("zhanpinleixingService")
public class ZhanpinleixingServiceImpl extends ServiceImpl<ZhanpinleixingDao, ZhanpinleixingEntity> implements ZhanpinleixingService {



    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ZhanpinleixingEntity> page = baseMapper.selectPage(new Query<ZhanpinleixingEntity>(params).getPage(),new QueryWrapper<ZhanpinleixingEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<ZhanpinleixingEntity> wrapper) {
        Page<ZhanpinleixingEntity> page = baseMapper.selectPage(new Query<ZhanpinleixingEntity>(params).getPage(),wrapper);
        Page<ZhanpinleixingView> pageVo = (Page<ZhanpinleixingView>)page.convert(ZhanpinleixingView::new);
	    return new PageUtils(pageVo);
 	}
    
	@Override
	public List<ZhanpinleixingView> selectListView(QueryWrapper<ZhanpinleixingEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ZhanpinleixingView selectView(QueryWrapper<ZhanpinleixingEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
