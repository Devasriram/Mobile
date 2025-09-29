package com.mobile.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.globalexceptionhandler.ColorNotFoundException;
import com.globalexceptionhandler.NameNotFoundException;
import com.mobile.entity.MobileEntity;
import com.mobile.service.MobileService;

@RestController
@RequestMapping(value="/mob/api")
public class MobileController {
@Autowired
	MobileService ms;

@PostMapping(value="/postAll")
public String postValue(@RequestBody List<MobileEntity> a) {
	return ms.postValue(a);
}

@GetMapping(value="/getAll")
public List<MobileEntity> getVale(){
	return ms.getValue();
}

@GetMapping(value="/getId/{a}")
public MobileEntity getId(@PathVariable int a) {

return ms.getId(a);
}


@PutMapping(value="/update/{a}")
public String updateValue(@RequestBody MobileEntity m, @PathVariable int a) {
	
	return ms.updateValue(m, a);
}

@DeleteMapping(value="/delete/{a}")
public String deleteValue(@PathVariable Integer a) {
	
	return ms.deleteValue(a);
}

@PatchMapping(value="/updateBrand/{a}")
public String updaBrandteValue(@PathVariable int a, @RequestBody MobileEntity m) {
	
	return ms.updateBrandValue(a, m);
}


@DeleteMapping(value="/deleteAll")
public String deleteAll() {
	
	return ms.deleteAll();
}

@GetMapping(value="/getMaxInteger")
public Integer GetMax() {
	return ms.getMax();
}

@GetMapping(value="/getMaxMobile")
public MobileEntity getMaxMob() {
	return ms.getMaxMob();
}

@GetMapping(value="/sortBrand")
public List<MobileEntity> sortBrand() {
	
	return ms.sortBrand();
}
@GetMapping(value="/colourcount")
public Long countColour() {
	return ms.countColour();
}

@GetMapping(value="/getMaxfromQuery")
public Integer getMax1() {
	return ms.getMax1();
}
@GetMapping(value="/getMobileStartsWithR")
public List<MobileEntity> getMobiles(){
	
	return ms.getMobiles();
}
@GetMapping(value="/getMaxMobileData")
public MobileEntity getMaxMobileData(){
	
	return ms.getMaxMobileData();
}
@GetMapping(value="/getListOfMobiles")
public List<MobileEntity> getListOfMobiles(){
	
	return ms.getListOfMobiles();
}
@GetMapping(value="/getSamsungDetails")
public MobileEntity getOneBrand() {
	
	return ms.getOneBrand();
}

@GetMapping(value="/getName/{a}")
public List<MobileEntity> getBrandName(@PathVariable String a) {
	
	return ms.getBrandName(a);
}
@GetMapping(value="/getMobileWithRange/{a}/{b}")
public List<MobileEntity> getMobileWithRange(@PathVariable Integer a, @PathVariable Integer b) {

return ms.getMobileWithRange(a,b);
}

@GetMapping(value="/getName1/{a}")
public List<MobileEntity> getName1(@PathVariable String a) {
	return ms.getName1(a);
	
	
}

@GetMapping(value="/getBrands")
public List<String> getBrands() {
	return ms.getBrands();
}

@GetMapping(value="/getBrandName1/{a}")
public List<MobileEntity> getBrandName1(@PathVariable String a) throws NameNotFoundException {
	return ms.getBrandName1(a);
}

@GetMapping(value="/getColorName/{a}")
public MobileEntity getColorName(@PathVariable String a) throws ColorNotFoundException {
	return ms.getColorName(a);
}

}
