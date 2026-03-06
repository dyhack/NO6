package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.TongzhifasongEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.TongzhifasongView;


public interface TongzhifasongService extends IService<TongzhifasongEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<TongzhifasongView> selectListView(Wrapper<TongzhifasongEntity> wrapper);
   	
   	TongzhifasongView selectView(@Param("ew") Wrapper<TongzhifasongEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<TongzhifasongEntity> wrapper);
   	
   	void retryFailedNotifications();
   	
}

