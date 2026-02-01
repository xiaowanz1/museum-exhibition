package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;


import com.cl.dao.MenpiaoxinxiDao;
import com.cl.entity.MenpiaoxinxiEntity;
import com.cl.service.MenpiaoxinxiService;
import com.cl.entity.view.MenpiaoxinxiView;

@Service("menpiaoxinxiService")
public class MenpiaoxinxiServiceImpl extends ServiceImpl<MenpiaoxinxiDao, MenpiaoxinxiEntity> implements MenpiaoxinxiService {



    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<MenpiaoxinxiEntity> page = baseMapper.selectPage(new Query<MenpiaoxinxiEntity>(params).getPage(),new QueryWrapper<MenpiaoxinxiEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<MenpiaoxinxiEntity> wrapper) {
        Page<MenpiaoxinxiEntity> page = baseMapper.selectPage(new Query<MenpiaoxinxiEntity>(params).getPage(),wrapper);
        Page<MenpiaoxinxiView> pageVo = (Page<MenpiaoxinxiView>)page.convert(MenpiaoxinxiView::new);
	    return new PageUtils(pageVo);
 	}
    
	@Override
	public List<MenpiaoxinxiView> selectListView(QueryWrapper<MenpiaoxinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public MenpiaoxinxiView selectView(QueryWrapper<MenpiaoxinxiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
