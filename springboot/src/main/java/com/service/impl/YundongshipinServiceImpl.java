package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.YundongshipinDao;
import com.entity.YundongshipinEntity;
import com.service.YundongshipinService;
import com.entity.vo.YundongshipinVO;
import com.entity.view.YundongshipinView;

@Service("yundongshipinService")
public class YundongshipinServiceImpl extends ServiceImpl<YundongshipinDao, YundongshipinEntity> implements YundongshipinService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<YundongshipinEntity> page = this.selectPage(
                new Query<YundongshipinEntity>(params).getPage(),
                new EntityWrapper<YundongshipinEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<YundongshipinEntity> wrapper) {
		  Page<YundongshipinView> page =new Query<YundongshipinView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<YundongshipinVO> selectListVO(Wrapper<YundongshipinEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public YundongshipinVO selectVO(Wrapper<YundongshipinEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<YundongshipinView> selectListView(Wrapper<YundongshipinEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public YundongshipinView selectView(Wrapper<YundongshipinEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<YundongshipinEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<YundongshipinEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<YundongshipinEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
