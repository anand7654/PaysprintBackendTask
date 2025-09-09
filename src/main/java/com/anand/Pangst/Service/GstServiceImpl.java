package com.anand.Pangst.Service;

import com.anand.Pangst.Repository.GstRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GstServiceImpl implements GstService {

    @Autowired
    private GstRepository gstRepository;

    @Override
    public Object getGstDetails(String pan, HttpSession session) {
        String verifiedPan = (String) session.getAttribute("PAN_NUMBER");
        if (verifiedPan == null || !verifiedPan.equalsIgnoreCase(pan)) {
            return "❌ Captcha not verified!";
        }

        return gstRepository.findByPanNumber(pan)
                .orElseThrow(() -> new RuntimeException("❌ No GST registered for this PAN"));
    }

}
