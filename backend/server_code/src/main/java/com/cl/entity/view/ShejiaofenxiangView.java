package com.cl.entity.view;

import com.cl.entity.ShejiaofenxiangEntity;

import com.baomidou.mybatisplus.annotation.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.cl.utils.EncryptUtil;
 

/**
 * 社交分享
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-04-25 11:16:10
 */
@TableName("shejiaofenxiang")
public class ShejiaofenxiangView  extends ShejiaofenxiangEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public ShejiaofenxiangView(){
	}
 
 	public ShejiaofenxiangView(ShejiaofenxiangEntity shejiaofenxiangEntity){
 	try {
			BeanUtils.copyProperties(this, shejiaofenxiangEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}



}
