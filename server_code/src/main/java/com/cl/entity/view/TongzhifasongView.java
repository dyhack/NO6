package com.cl.entity.view;

import com.cl.entity.TongzhifasongEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.cl.utils.EncryptUtil;
 

@TableName("tongzhifasong")
public class TongzhifasongView  extends TongzhifasongEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public TongzhifasongView(){
	}
 
 	public TongzhifasongView(TongzhifasongEntity tongzhifasongEntity){
 	try {
			BeanUtils.copyProperties(this, tongzhifasongEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			e.printStackTrace();
		}
 		
	}



}
