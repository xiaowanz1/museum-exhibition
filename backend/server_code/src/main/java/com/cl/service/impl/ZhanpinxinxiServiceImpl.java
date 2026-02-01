package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;


import com.cl.dao.ZhanpinxinxiDao;
import com.cl.entity.ZhanpinxinxiEntity;
import com.cl.service.ZhanpinxinxiService;
import com.cl.entity.view.ZhanpinxinxiView;

@Service("zhanpinxinxiService")
public class ZhanpinxinxiServiceImpl extends ServiceImpl<ZhanpinxinxiDao, ZhanpinxinxiEntity> implements ZhanpinxinxiService {



    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ZhanpinxinxiEntity> page = baseMapper.selectPage(new Query<ZhanpinxinxiEntity>(params).getPage(),new QueryWrapper<ZhanpinxinxiEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<ZhanpinxinxiEntity> wrapper) {
        Page<ZhanpinxinxiEntity> page = baseMapper.selectPage(new Query<ZhanpinxinxiEntity>(params).getPage(),wrapper);
        Page<ZhanpinxinxiView> pageVo = (Page<ZhanpinxinxiView>)page.convert(ZhanpinxinxiView::new);
	    return new PageUtils(pageVo);
 	}
    
	@Override
	public List<ZhanpinxinxiView> selectListView(QueryWrapper<ZhanpinxinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ZhanpinxinxiView selectView(QueryWrapper<ZhanpinxinxiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, QueryWrapper<ZhanpinxinxiEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, QueryWrapper<ZhanpinxinxiEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, QueryWrapper<ZhanpinxinxiEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
