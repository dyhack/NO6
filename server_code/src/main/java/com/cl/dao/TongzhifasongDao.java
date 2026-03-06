package com.cl.dao;

import com.cl.entity.TongzhifasongEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.TongzhifasongView;


public interface TongzhifasongDao extends BaseMapper<TongzhifasongEntity> {
	
	List<TongzhifasongView> selectListView(@Param("ew") Wrapper<TongzhifasongEntity> wrapper);

	List<TongzhifasongView> selectListView(Pagination page,@Param("ew") Wrapper<TongzhifasongEntity> wrapper);
	
	TongzhifasongView selectView(@Param("ew") Wrapper<TongzhifasongEntity> wrapper);
	

}
