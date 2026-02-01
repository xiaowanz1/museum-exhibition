package com.cl.entity.view;

import com.cl.entity.ZhanpinleixingEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.cl.utils.EncryptUtil;
 

/**
 * 展品类型
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-04-25 11:16:09
 */
@TableName("zhanpinleixing")
public class ZhanpinleixingView  extends ZhanpinleixingEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public ZhanpinleixingView(){
	}
 
 	public ZhanpinleixingView(ZhanpinleixingEntity zhanpinleixingEntity){
 	try {
			BeanUtils.copyProperties(this, zhanpinleixingEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}



}
