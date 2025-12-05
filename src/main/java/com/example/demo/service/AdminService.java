package com.example.demo.service;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.bean.DataBean;
import com.example.demo.dao.AdminDao;

import jakarta.transaction.Transactional;

@Service
public class AdminService {
	@Autowired
	private  AdminDao dao;
	@Transactional
	public int addData(DataBean db) {
		return dao.addData(db);
	}
	public  ArrayList<DataBean> showData() {
		return dao.showData();
	}
	
}
