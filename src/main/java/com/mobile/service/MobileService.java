package com.mobile.service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.globalexceptionhandler.ColorNotFoundException;
import com.globalexceptionhandler.NameNotFoundException;
import com.mobile.dao.MobileDao;
import com.mobile.entity.MobileEntity;

@Service
public class MobileService {

	@Autowired
MobileDao md;
	
	public String postValue(List<MobileEntity> a) {
		
		return md.postValue(a);
	}
	
	public List<MobileEntity> getValue() {
		
		return md.getValue();
	}
	
	public MobileEntity getId(@PathVariable int a) {
		return md.getId(a);
		
	}
	
	public String updateValue(MobileEntity m,Integer a) {
	
		return md.updateValue(m,a);
	}
	
	public String deleteValue(Integer a) {
		
		return md.deleteValue(a);
	}
	
	public String updateBrandValue(Integer a, MobileEntity m) {
		
		return md.updateBrandValue(a,m);
	}
	
	public String deleteAll() {
		
		return md.deleteAll();
	}
	
	public Integer getMax() {
		List<MobileEntity> a=md.getValue();
		
		return a.stream().map(x->x.getPrice()).max(Comparable::compareTo).get();
	}

	public MobileEntity getMaxMob() {
		
		List<MobileEntity> a=md.getValue();
		return a.stream().max(Comparator.comparing(MobileEntity::getPrice)).get();
		
	}
	
public List<MobileEntity> sortBrand() {
		
		List<MobileEntity> a=md.getValue();
		return a.stream().sorted(Comparator.comparing(MobileEntity::getPrice)).collect(Collectors.toList());
		
	}

public Long countColour() {
	List<MobileEntity> a=md.getValue();
	
	return a.stream().map(x->x.getColor()).count();
}

public Integer getMax1() {
	
	return md.getMax1();
}

public List<MobileEntity> getMobiles(){
	
	return md.getMobiles();
}

public MobileEntity getMaxMobileData(){
	
	return md.getMaxMobileData();
}
public List<MobileEntity> getListOfMobiles(){
	
	return md.getListOfMobiles();
}

public MobileEntity getOneBrand() {
	
	return md.getOneBrand();
}

public List<MobileEntity> getBrandName(String  a) {
	
	return md.getBrandName(a);
}

public List<MobileEntity> getMobileWithRange(Integer a,Integer b) {

return md.getMobileWithRange(a,b);
}

public List<MobileEntity> getName1(String a) {
	return md.getName1(a);
}

public List<String> getBrands() {
	return md.getBrands();
}


public List<MobileEntity> getBrandName1(String a) throws NameNotFoundException {
	
	List<MobileEntity> result=md.getBrandName1(a);
	
	if(result.isEmpty()) {
		throw new NameNotFoundException("Not Found");
	}
	else {
		return md.getBrandName1(a);
	}
	
	
}

public MobileEntity getColorName(String a) throws ColorNotFoundException {
	
	MobileEntity result=md.getColorName(a);
	
	if(result.getBrand().isEmpty()) {
		throw new ColorNotFoundException("Color Not Found");
	}
	else {
		return md.getColorName(a);
	}
	
	
}


}
