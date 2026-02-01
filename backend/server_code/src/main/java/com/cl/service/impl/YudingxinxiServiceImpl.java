package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;


import com.cl.dao.YudingxinxiDao;
import com.cl.entity.YudingxinxiEntity;
import com.cl.service.YudingxinxiService;
import com.cl.entity.view.YudingxinxiView;

@Service("yudingxinxiService")
public class YudingxinxiServiceImpl extends ServiceImpl<YudingxinxiDao, YudingxinxiEntity> implements YudingxinxiService {



    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<YudingxinxiEntity> page = baseMapper.selectPage(new Query<YudingxinxiEntity>(params).getPage(),new QueryWrapper<YudingxinxiEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<YudingxinxiEntity> wrapper) {
        Page<YudingxinxiEntity> page = baseMapper.selectPage(new Query<YudingxinxiEntity>(params).getPage(),wrapper);
        Page<YudingxinxiView> pageVo = (Page<YudingxinxiView>)page.convert(YudingxinxiView::new);
	    return new PageUtils(pageVo);
 	}
    
	@Override
	public List<YudingxinxiView> selectListView(QueryWrapper<YudingxinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public YudingxinxiView selectView(QueryWrapper<YudingxinxiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
