package com.example.demo.vnpay;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.servlet.view.RedirectView;



import jakarta.servlet.http.HttpSession;
import jakarta.transaction.Transactional;

import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.*;

@RestController
@Transactional
@RequestMapping("/vnpay")
public class AjaxServlet {


    @GetMapping("/pay")
    public RedirectView getPay(HttpSession session,RedirectAttributes redirectAttributes ) throws UnsupportedEncodingException {
    	BigDecimal moneyObj = (BigDecimal) session.getAttribute("total");
    	if (moneyObj == null) {
    	    throw new IllegalStateException("Không có 'total' trong session");
    	}

    	// VNPay yêu cầu nhân 100
    		BigDecimal amount = moneyObj.multiply(BigDecimal.valueOf(100));

    	    String vnp_Version = "2.1.0";
    	    String vnp_Command = "pay";
    	    String orderType   = "other";
    	    String bankCode    = "NCB";
    	    String vnp_TxnRef  = Config.getRandomNumber(8);
    	    String vnp_IpAddr  = "127.0.0.1";
    	    String vnp_TmnCode = Config.vnp_TmnCode;
//Các tham số cần thiết để giao dịch
        Map<String, String> vnp_Params = new HashMap<>();
        vnp_Params.put("vnp_Version", vnp_Version);//phiên bản chuẩn giao dịch
        vnp_Params.put("vnp_Command", vnp_Command);//Lệnh thanh toán thực thi
        vnp_Params.put("vnp_TmnCode", vnp_TmnCode);//thời gian thực thi
        vnp_Params.put("vnp_Amount", String.valueOf(amount));//số lượng tiền giao dịch
        vnp_Params.put("vnp_CurrCode", "VND");
        vnp_Params.put("vnp_BankCode", bankCode);// ngân hàng nào
        vnp_Params.put("vnp_TxnRef", vnp_TxnRef);//mã giao dịch
        vnp_Params.put("vnp_OrderInfo", "Thanh toan don hang:" + vnp_TxnRef);//mô tả giao dịch 
        vnp_Params.put("vnp_OrderType", orderType);//loại hàng hóa
        vnp_Params.put("vnp_Locale", "vn");//ngôn ngữ
        vnp_Params.put("vnp_ReturnUrl", Config.vnp_ReturnUrl);// URL nhận kết quả sau khi thanh toán
        vnp_Params.put("vnp_IpAddr", vnp_IpAddr);//địa chỉ của client

        
        //Thời gian giao dịch
        Calendar cld = Calendar.getInstance(TimeZone.getTimeZone("Etc/GMT+7"));
        SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmss");
        String vnp_CreateDate = formatter.format(cld.getTime());
        vnp_Params.put("vnp_CreateDate", vnp_CreateDate);
//thời gian kết thúc giao dịch
        cld.add(Calendar.MINUTE, 15);
        String vnp_ExpireDate = formatter.format(cld.getTime());
        vnp_Params.put("vnp_ExpireDate", vnp_ExpireDate);
//tạo chuỗi query , chuỗi dữ liệu ký 
        List<String> fieldNames = new ArrayList<>(vnp_Params.keySet());
        Collections.sort(fieldNames);
        StringBuilder hashData = new StringBuilder();
        StringBuilder query = new StringBuilder();
        for (int i = 0; i < fieldNames.size(); i++) {
            String fieldName = fieldNames.get(i);
            String fieldValue = vnp_Params.get(fieldName);
            if (fieldValue != null && fieldValue.length() > 0) {
                hashData.append(fieldName).append('=').append(URLEncoder.encode(fieldValue, StandardCharsets.US_ASCII.toString()));
                query.append(URLEncoder.encode(fieldName, StandardCharsets.US_ASCII.toString()))
                     .append('=')
                     .append(URLEncoder.encode(fieldValue, StandardCharsets.US_ASCII.toString()));
                if (i != fieldNames.size() - 1) {
                    hashData.append('&');
                    query.append('&');
                }
            }
        }
//tạo chữ ký bảo mật 
        String vnp_SecureHash = Config.hmacSHA512(Config.secretKey, hashData.toString());
        query.append("&vnp_SecureHash=").append(vnp_SecureHash);
//url thanh toán cuối cùng
        String paymentUrl = Config.vnp_PayUrl + "?" + query;

        // DÙNG REDIRECT: tự động chuyển hướng đến VNPAY
        return new RedirectView(paymentUrl);
    }
}
