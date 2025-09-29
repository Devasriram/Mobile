package com.mobile.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;

import com.mobile.entity.MobileEntity;
import com.mobile.repository.MobileRepository;

@Repository
public class MobileDao {
@Autowired
	MobileRepository mr;
public String postValue(List<MobileEntity> a) {
	
	mr.saveAll(a);
	return "Saved Successfully";
}
	
public List<MobileEntity> getValue() {
	
	return mr.findAll();
}

public MobileEntity getId(@PathVariable int a) {
	
	return mr.findById(a).orElse(null);
}

public String updateValue(MobileEntity m,Integer a) {

	MobileEntity x=mr.findById(a).get();
	
	x.setBrand(m.getBrand());
	x.setColor(m.getColor());
	x.setPrice(m.getPrice());
	x.setSize(m.getSize());
	mr.save(x);
	return "Updated Successfully";
}

public String deleteValue(Integer a) {
	mr.deleteById(a);
	return "Removed successfully";
	
}

public String updateBrandValue(Integer a,MobileEntity m) {

	MobileEntity x=mr.findById(a).get();
	x.setBrand(m.getBrand());
	mr.save(x);
	return "Brand Updated Successfully";
}

public String deleteAll() {
	mr.deleteAll();
	return "Deleted Successfully";
}

public Integer getMax1() {
	
	return mr.getMax1();
}

public List<MobileEntity> getMobiles(){
	
	return mr.getMobiles();
}

public MobileEntity getMaxMobileData(){
	
	return mr.getMaxMobileData();
}

public List<MobileEntity> getListOfMobiles(){
	
	return mr.getListOfMobiles();
}

public MobileEntity getOneBrand() {
	
	return mr.getOneBrand();
}
public List<MobileEntity> getBrandName(String a) {
	
	return mr.getBrandName(a);
}


public List<MobileEntity> getMobileWithRange(Integer a,Integer b) {

return mr.getMobileWithRange(a,b);
}

public List<MobileEntity> getName1(String a) {
	return mr.getName1(a);
}

public List<String> getBrands() {
	return mr.getBrands();
}


public List<MobileEntity> getBrandName1(String a){
	
	return mr.getBrandName1(a);
}

public MobileEntity getColorName(String a){
	
	return mr.getColorName(a);
}


}