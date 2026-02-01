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
 * 展品信息
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2025-04-25 11:16:09
 */
@TableName("zhanpinxinxi")
public class ZhanpinxinxiEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public ZhanpinxinxiEntity() {
		
	}
	
	public ZhanpinxinxiEntity(T t) {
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
	 * 展品编号
	 */
					
	private String zhanpinbianhao;
	
	/**
	 * 展品类型
	 */
					
	private String zhanpinleixing;
	
	/**
	 * 展品图片
	 */
					
	private String zhanpintupian;
	
	/**
	 * 展品名称
	 */
					
	private String zhanpinmingcheng;
	
	/**
	 * 年代
	 */
					
	private String niandai;
	
	/**
	 * 出土时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
	@DateTimeFormat 		
	private Date chutushijian;
	
	/**
	 * 展品详情
	 */
					
	private String zhanpinxiangqing;
	
	/**
	 * 收藏数
	 */
					
	private Integer storeupNumber;
	
	/**
	 * 最近点击时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date clicktime;
	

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
	 * 设置：展品编号
	 */
	public void setZhanpinbianhao(String zhanpinbianhao) {
		this.zhanpinbianhao = zhanpinbianhao;
	}
	/**
	 * 获取：展品编号
	 */
	public String getZhanpinbianhao() {
		return zhanpinbianhao;
	}
	/**
	 * 设置：展品类型
	 */
	public void setZhanpinleixing(String zhanpinleixing) {
		this.zhanpinleixing = zhanpinleixing;
	}
	/**
	 * 获取：展品类型
	 */
	public String getZhanpinleixing() {
		return zhanpinleixing;
	}
	/**
	 * 设置：展品图片
	 */
	public void setZhanpintupian(String zhanpintupian) {
		this.zhanpintupian = zhanpintupian;
	}
	/**
	 * 获取：展品图片
	 */
	public String getZhanpintupian() {
		return zhanpintupian;
	}
	/**
	 * 设置：展品名称
	 */
	public void setZhanpinmingcheng(String zhanpinmingcheng) {
		this.zhanpinmingcheng = zhanpinmingcheng;
	}
	/**
	 * 获取：展品名称
	 */
	public String getZhanpinmingcheng() {
		return zhanpinmingcheng;
	}
	/**
	 * 设置：年代
	 */
	public void setNiandai(String niandai) {
		this.niandai = niandai;
	}
	/**
	 * 获取：年代
	 */
	public String getNiandai() {
		return niandai;
	}
	/**
	 * 设置：出土时间
	 */
	public void setChutushijian(Date chutushijian) {
		this.chutushijian = chutushijian;
	}
	/**
	 * 获取：出土时间
	 */
	public Date getChutushijian() {
		return chutushijian;
	}
	/**
	 * 设置：展品详情
	 */
	public void setZhanpinxiangqing(String zhanpinxiangqing) {
		this.zhanpinxiangqing = zhanpinxiangqing;
	}
	/**
	 * 获取：展品详情
	 */
	public String getZhanpinxiangqing() {
		return zhanpinxiangqing;
	}
	/**
	 * 设置：收藏数
	 */
	public void setStoreupNumber(Integer storeupNumber) {
		this.storeupNumber = storeupNumber;
	}
	/**
	 * 获取：收藏数
	 */
	public Integer getStoreupNumber() {
		return storeupNumber;
	}
	/**
	 * 设置：最近点击时间
	 */
	public void setClicktime(Date clicktime) {
		this.clicktime = clicktime;
	}
	/**
	 * 获取：最近点击时间
	 */
	public Date getClicktime() {
		return clicktime;
	}

}
