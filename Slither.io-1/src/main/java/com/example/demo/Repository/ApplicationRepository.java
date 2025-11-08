package com.example.demo.Repository;

import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.Entity.Application;
import com.example.demo.Entity.Campaign;



@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {
	  interface CampaignCount {   // KHÔNG public
	        Long getCampaignId();
	        Long getCnt();
	    }
	  @Query(value = """
			    SELECT a.campaign_id AS campaignId,
			           COUNT(a.id)   AS cnt
			    FROM applications a
			    JOIN campaigns c ON c.id = a.campaign_id
			    WHERE c.brand_user_id = :brandId
			    GROUP BY a.campaign_id
			    ORDER BY cnt DESC
			""", nativeQuery = true)
			List<CampaignCount> countByCampaign(@Param("brandId") Long brandId);
	  	List<Application> findByCampaignId(Long campaign_id);

}
