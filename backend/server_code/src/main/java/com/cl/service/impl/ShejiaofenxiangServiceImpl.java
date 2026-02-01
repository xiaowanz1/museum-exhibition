package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;


import com.cl.dao.ShejiaofenxiangDao;
import com.cl.entity.ShejiaofenxiangEntity;
import com.cl.service.ShejiaofenxiangService;
import com.cl.entity.view.ShejiaofenxiangView;

@Service("shejiaofenxiangService")
public class ShejiaofenxiangServiceImpl extends ServiceImpl<ShejiaofenxiangDao, ShejiaofenxiangEntity> implements ShejiaofenxiangService {



    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ShejiaofenxiangEntity> page = baseMapper.selectPage(new Query<ShejiaofenxiangEntity>(params).getPage(),new QueryWrapper<ShejiaofenxiangEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<ShejiaofenxiangEntity> wrapper) {
        Page<ShejiaofenxiangEntity> page = baseMapper.selectPage(new Query<ShejiaofenxiangEntity>(params).getPage(),wrapper);
        Page<ShejiaofenxiangView> pageVo = (Page<ShejiaofenxiangView>)page.convert(ShejiaofenxiangView::new);
	    return new PageUtils(pageVo);
 	}
    
	@Override
	public List<ShejiaofenxiangView> selectListView(QueryWrapper<ShejiaofenxiangEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ShejiaofenxiangView selectView(QueryWrapper<ShejiaofenxiangEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
