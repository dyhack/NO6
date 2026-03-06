package com.cl.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


@TableName("tongzhifasong")
public class TongzhifasongEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public TongzhifasongEntity() {
		
	}
	
	public TongzhifasongEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			e.printStackTrace();
		}
	}
	
	@TableId(type = IdType.AUTO)
	private Long id;
	
	private String tongzhibianhao;
	
	private String zhanghao;
	
	private String shouji;
	
	private String tongzhileixing;
	
	private String fasongzhuangtai;
	
	private String shibaiyuanyin;
	
	private Integer chongshicishu;
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date chongshishijian;
	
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
	
	public void setTongzhibianhao(String tongzhibianhao) {
		this.tongzhibianhao = tongzhibianhao;
	}
	
	public String getTongzhibianhao() {
		return tongzhibianhao;
	}
	
	public void setZhanghao(String zhanghao) {
		this.zhanghao = zhanghao;
	}
	
	public String getZhanghao() {
		return zhanghao;
	}
	
	public void setShouji(String shouji) {
		this.shouji = shouji;
	}
	
	public String getShouji() {
		return shouji;
	}
	
	public void setTongzhileixing(String tongzhileixing) {
		this.tongzhileixing = tongzhileixing;
	}
	
	public String getTongzhileixing() {
		return tongzhileixing;
	}
	
	public void setFasongzhuangtai(String fasongzhuangtai) {
		this.fasongzhuangtai = fasongzhuangtai;
	}
	
	public String getFasongzhuangtai() {
		return fasongzhuangtai;
	}
	
	public void setShibaiyuanyin(String shibaiyuanyin) {
		this.shibaiyuanyin = shibaiyuanyin;
	}
	
	public String getShibaiyuanyin() {
		return shibaiyuanyin;
	}
	
	public void setChongshicishu(Integer chongshicishu) {
		this.chongshicishu = chongshicishu;
	}
	
	public Integer getChongshicishu() {
		return chongshicishu;
	}
	
	public void setChongshishijian(Date chongshishijian) {
		this.chongshishijian = chongshishijian;
	}
	
	public Date getChongshishijian() {
		return chongshishijian;
	}

}
