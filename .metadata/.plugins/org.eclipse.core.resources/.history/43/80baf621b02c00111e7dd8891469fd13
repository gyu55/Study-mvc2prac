package com.app.dao;

import java.util.List;

import org.apache.ibatis.session.SqlSession;

import com.app.dto.OrderDTO;
import com.app.mybatis.config.MyBatisConfig;
import com.app.vo.OrderVO;

public class OrderDAO {
	private SqlSession sqlSession;
	
	public OrderDAO() {
		sqlSession = MyBatisConfig.getSqlSessionFactory().openSession(true);
	}
	
	public Long save(OrderVO orderVO) {
		sqlSession.insert("order.insert", orderVO);
		return orderVO.getId();
	}
	
	public List<OrderDTO> findAll() {
		return sqlSession.selectList("order.selectAll");
	}
	
	public void update(Long id) {
		sqlSession.update("order.update", id);
	}
}
