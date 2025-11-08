package com.example.demo.Controller;

import java.math.BigDecimal;
import java.security.Principal;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticatedPrincipal;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTO.CampaignDTO;
import com.example.demo.Entity.Campaign;
import com.example.demo.Entity.User;
import com.example.demo.Enum.State;
import com.example.demo.Enum.StatusCP;
import com.example.demo.Repository.CampaignRepository;
import com.example.demo.Repository.UserRepository;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.ui.Model;


@RequestMapping("/brandAPI")
@RestController
public class BrandAPI {

    private final CampaignRepository campaignRepository;
    private final UserRepository userRepository;

    BrandAPI(CampaignRepository campaignRepository,UserRepository userRepository) {
        this.campaignRepository = campaignRepository;
        this.userRepository = userRepository;
    }
    @PostMapping("/campaign")
    @Transactional
    public ResponseEntity<?> createCampaign(
            @Valid @RequestBody CampaignDTO req,
            @AuthenticationPrincipal org.springframework.security.core.userdetails.User principal) {

        // 1) Lấy user
        User u = userRepository.findByEmail(principal.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException("Không tìm thấy user"));

        // 2) Chuẩn bị số dư & ngân sách (chú ý đơn vị)
        BigDecimal vi = u.getVi(); // ví hiện có (BigDecimal)
        // Nếu budget_cents là Long số tiền (không phải "cents" thực sự), dùng trực tiếp:
        BigDecimal budget = BigDecimal.valueOf(req.getBudget_cents());

        // Nếu đúng là "cents" (đơn vị nhỏ hơn), hãy convert sang đồng:
        // BigDecimal budget = BigDecimal.valueOf(req.getBudget_cents()).divide(BigDecimal.valueOf(100));

        // 3) Kiểm tra số dư
        if (vi == null) vi = BigDecimal.ZERO;
        if (budget == null || budget.compareTo(BigDecimal.ZERO) <= 0) {
            return ResponseEntity.badRequest().body(Map.of("error", "Ngân sách không hợp lệ"));
        }
        if (vi.compareTo(budget) < 0) {
            return ResponseEntity.badRequest().body(Map.of("error", "❌ Số dư không đủ để tạo chiến dịch"));
        }

        // 4) Trừ tiền và lưu user
        u.setVi(vi.subtract(budget));
        userRepository.save(u);

        // 5) Tạo campaign và lưu
        Campaign campaign = new Campaign();
        campaign.setName(req.getName());
        campaign.setBudgetCents(req.getBudget_cents()); // lưu đúng theo đơn vị bạn đang dùng
        campaign.setCurrency(req.getCurrency());
        campaign.setStartDate(req.getStart_date());
        campaign.setEndDate(req.getEnd_date());
        campaign.setBrief(req.getBrief());
        campaign.setBrandUser(u);
        campaign.setStatus(StatusCP.pending);
        campaign.setState(State.published);
        campaign.setYeucau(req.getYeucau());
        campaign.setDeposit(budget);

        Campaign saved = campaignRepository.save(campaign);

        // 6) Trả về JSON 200 OK
        return ResponseEntity.ok(saved);
    }
	@GetMapping("/SelectCampaign")
	public String SelectCampaign(Model model) {
		model.addAttribute("campaign", campaignRepository.findAll());
		return "Admin/home";
	}


	
}
