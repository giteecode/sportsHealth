package com.dao;

import com.entity.JiankangyinshiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.JiankangyinshiVO;
import com.entity.view.JiankangyinshiView;


/**
 * 健康饮食
 * 
 * @author 
 * @email 
 * @date 2026-01-06 22:35:12
 */
public interface JiankangyinshiDao extends BaseMapper<JiankangyinshiEntity> {
	
	List<JiankangyinshiVO> selectListVO(@Param("ew") Wrapper<JiankangyinshiEntity> wrapper);
	
	JiankangyinshiVO selectVO(@Param("ew") Wrapper<JiankangyinshiEntity> wrapper);
	
	List<JiankangyinshiView> selectListView(@Param("ew") Wrapper<JiankangyinshiEntity> wrapper);

	List<JiankangyinshiView> selectListView(Pagination page,@Param("ew") Wrapper<JiankangyinshiEntity> wrapper);

	
	JiankangyinshiView selectView(@Param("ew") Wrapper<JiankangyinshiEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<JiankangyinshiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<JiankangyinshiEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<JiankangyinshiEntity> wrapper);



}
