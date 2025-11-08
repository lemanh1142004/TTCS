package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.Entity.Campaign;
import com.example.demo.Enum.Status;
import com.example.demo.Enum.StatusCP;

public interface CampaignRepository extends JpaRepository<Campaign, Long>{
	List<Campaign> findByBrandUserId(Long brandUserId);
	
	@Query("""
			  select c from Campaign c
			  where
			    lower(c.name)  like concat('%', concat(lower(:keyword), '%'))
			    or lower(coalesce(c.brief, '')) like concat('%', concat(lower(:keyword), '%'))
			    or str(c.budgetCents) like concat('%', :keyword, '%')  
			""")
	List<Campaign> searchByKeyword(@Param("keyword") String keyword);
	List<Campaign> findByStatus(StatusCP status);
	List<Campaign> findTop5ByOrderByIdDesc();

}
