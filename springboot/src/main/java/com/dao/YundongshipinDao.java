package com.dao;

import com.entity.YundongshipinEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.YundongshipinVO;
import com.entity.view.YundongshipinView;


/**
 * 运动视频
 * 
 * @author 
 * @email 
 * @date 2026-01-06 22:35:12
 */
public interface YundongshipinDao extends BaseMapper<YundongshipinEntity> {
	
	List<YundongshipinVO> selectListVO(@Param("ew") Wrapper<YundongshipinEntity> wrapper);
	
	YundongshipinVO selectVO(@Param("ew") Wrapper<YundongshipinEntity> wrapper);
	
	List<YundongshipinView> selectListView(@Param("ew") Wrapper<YundongshipinEntity> wrapper);

	List<YundongshipinView> selectListView(Pagination page,@Param("ew") Wrapper<YundongshipinEntity> wrapper);

	
	YundongshipinView selectView(@Param("ew") Wrapper<YundongshipinEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<YundongshipinEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<YundongshipinEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<YundongshipinEntity> wrapper);



}
