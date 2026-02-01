package com.cl.entity.view;

import com.cl.entity.ZhanpinxinxiEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.cl.utils.EncryptUtil;
 

/**
 * 展品信息
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-04-25 11:16:09
 */
@TableName("zhanpinxinxi")
public class ZhanpinxinxiView  extends ZhanpinxinxiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public ZhanpinxinxiView(){
	}
 
 	public ZhanpinxinxiView(ZhanpinxinxiEntity zhanpinxinxiEntity){
 	try {
			BeanUtils.copyProperties(this, zhanpinxinxiEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}



}
