package com.cl.entity;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.baomidou.mybatisplus.annotation.*;
import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;


/**
 * 社交分享
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2025-04-25 11:16:10
 */
@TableName("shejiaofenxiang")
public class ShejiaofenxiangEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public ShejiaofenxiangEntity() {
		
	}
	
	public ShejiaofenxiangEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	/**
	 * 主键id
	 */
	@TableId(type = IdType.AUTO)
	private Long id;
	/**
	 * 分享名称
	 */
					
	private String fenxiangmingcheng;
	
	/**
	 * 分享内容
	 */
					
	private String fenxiangneirong;
	
	/**
	 * 分享时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date fenxiangshijian;
	
	/**
	 * 账号
	 */
					
	private String zhanghao;
	

	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

	public Date getAddtime() {
		return addtime;
	}
	public void setAddtime(Date addtime) {
		this.addtime = addtime;
	}
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	/**
	 * 设置：分享名称
	 */
	public void setFenxiangmingcheng(String fenxiangmingcheng) {
		this.fenxiangmingcheng = fenxiangmingcheng;
	}
	/**
	 * 获取：分享名称
	 */
	public String getFenxiangmingcheng() {
		return fenxiangmingcheng;
	}
	/**
	 * 设置：分享内容
	 */
	public void setFenxiangneirong(String fenxiangneirong) {
		this.fenxiangneirong = fenxiangneirong;
	}
	/**
	 * 获取：分享内容
	 */
	public String getFenxiangneirong() {
		return fenxiangneirong;
	}
	/**
	 * 设置：分享时间
	 */
	public void setFenxiangshijian(Date fenxiangshijian) {
		this.fenxiangshijian = fenxiangshijian;
	}
	/**
	 * 获取：分享时间
	 */
	public Date getFenxiangshijian() {
		return fenxiangshijian;
	}
	/**
	 * 设置：账号
	 */
	public void setZhanghao(String zhanghao) {
		this.zhanghao = zhanghao;
	}
	/**
	 * 获取：账号
	 */
	public String getZhanghao() {
		return zhanghao;
	}

}
