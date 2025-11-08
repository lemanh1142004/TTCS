package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Campaign;
import com.example.demo.Enum.StatusCP;
import com.example.demo.Repository.CampaignRepository;

@Controller
public class AdminAPI {
	private final CampaignRepository campaignRepository;
	@Autowired
	public AdminAPI(CampaignRepository campaignRepository) {
		this.campaignRepository = campaignRepository;
	}
	
	@PostMapping("/campaigns/{id}/status")
	@ResponseBody
	public void updateStatus(@PathVariable Long id, @RequestParam StatusCP status) {
	    Campaign c = campaignRepository.findById(id)
	        .orElseThrow(() -> new IllegalArgumentException("Invalid id"));
	    c.setStatus(status);
	    campaignRepository.save(c);
	}

	
	

}
