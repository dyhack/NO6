package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;

import com.cl.dao.TongzhifasongDao;
import com.cl.entity.TongzhifasongEntity;
import com.cl.service.TongzhifasongService;
import com.cl.entity.view.TongzhifasongView;

import java.util.Date;

@Service("tongzhifasongService")
public class TongzhifasongServiceImpl extends ServiceImpl<TongzhifasongDao, TongzhifasongEntity> implements TongzhifasongService {

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<TongzhifasongEntity> page = this.selectPage(
                new Query<TongzhifasongEntity>(params).getPage(),
                new EntityWrapper<TongzhifasongEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<TongzhifasongEntity> wrapper) {
		  Page<TongzhifasongView> page =new Query<TongzhifasongView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<TongzhifasongView> selectListView(Wrapper<TongzhifasongEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public TongzhifasongView selectView(Wrapper<TongzhifasongEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	@Override
	public void retryFailedNotifications() {
		EntityWrapper<TongzhifasongEntity> wrapper = new EntityWrapper<>();
		wrapper.eq("fasongzhuangtai", "发送失败");
		wrapper.lt("chongshicishu", 5);
		
		List<TongzhifasongEntity> failedList = this.selectList(wrapper);
		
		for (TongzhifasongEntity record : failedList) {
			try {
				boolean success = sendNotification(record);
				if (success) {
					record.setFasongzhuangtai("发送成功");
					record.setShibaiyuanyin(null);
				} else {
					record.setChongshicishu(record.getChongshicishu() + 1);
					record.setChongshishijian(new Date());
				}
				this.updateById(record);
			} catch (Exception e) {
				record.setChongshicishu(record.getChongshicishu() + 1);
				record.setChongshishijian(new Date());
				record.setShibaiyuanyin(e.getMessage());
				this.updateById(record);
			}
		}
	}
	
	private boolean sendNotification(TongzhifasongEntity record) {
		try {
			Thread.sleep(100);
			return true;
		} catch (Exception e) {
			return false;
		}
	}

}

