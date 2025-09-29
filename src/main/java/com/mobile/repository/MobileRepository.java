package com.mobile.repository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mobile.entity.MobileEntity;

public interface MobileRepository extends JpaRepository<MobileEntity, Integer> {

	
	@Query(value="SELECT max(price) FROM mobiletable", nativeQuery=true)
	public Integer getMax1();
	
	@Query(value="SELECT * FROM mobiletable WHERE brand LIKE 'R%'", nativeQuery = true)
		public List<MobileEntity> getMobiles();
	
	@Query(value="SELECT * FROM mobiletable WHERE price=(SELECT max(price) FROM mobiletable)", nativeQuery = true)
	public MobileEntity getMaxMobileData();

	@Query(value="SELECT * FROM mobiletable WHERE price BETWEEN 40000 and 90000", nativeQuery = true)
	public List<MobileEntity> getListOfMobiles();
	
	@Query(value="SELECT * FROM mobiletable WHERE brand='Samsung'",nativeQuery=true)
	public MobileEntity getOneBrand();
	
	@Query(value="SELECT * FROM mobiletable WHERE brand=?1",nativeQuery=true)
	public List<MobileEntity> getBrandName(String a);
	
	@Query(value="SELECT * FROM mobiletable WHERE price BETWEEN ?1 and ?2", nativeQuery=true)
	public List<MobileEntity> getMobileWithRange(Integer a,Integer b);
	
	@Query(value="SELECT e FROM MobileEntity e Where e.brand=?1")
	public List<MobileEntity> getName1(String a);
	
	@Query(value="SELECT e.brand FROM MobileEntity e")
	public List<String> getBrands();
	
	@Query(value="Select * from mobiletable where brand=?1", nativeQuery=true)
	public List<MobileEntity> getBrandName1(String a);
	
	@Query(value="Select * from mobiletable where brand=?1", nativeQuery=true)
	public MobileEntity getColorName(String a);
	
	@Query(value="Select e from MobileEntity e where e.price=?1")
	public List<MobileEntity> getPriceStartsWith(Integer a);
	
}
