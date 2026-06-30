package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.YundongshipinEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.YundongshipinVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.YundongshipinView;


/**
 * 运动视频
 *
 * @author 
 * @email 
 * @date 2026-01-06 22:35:12
 */
public interface YundongshipinService extends IService<YundongshipinEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<YundongshipinVO> selectListVO(Wrapper<YundongshipinEntity> wrapper);
   	
   	YundongshipinVO selectVO(@Param("ew") Wrapper<YundongshipinEntity> wrapper);
   	
   	List<YundongshipinView> selectListView(Wrapper<YundongshipinEntity> wrapper);
   	
   	YundongshipinView selectView(@Param("ew") Wrapper<YundongshipinEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<YundongshipinEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<YundongshipinEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<YundongshipinEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<YundongshipinEntity> wrapper);



}

