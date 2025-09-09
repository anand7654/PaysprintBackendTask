package com.anand.Pangst.Service;

import jakarta.servlet.http.HttpSession;

public interface CaptchaService {

        byte[] generateCaptcha(String pan, HttpSession session) throws Exception;
        boolean validateCaptcha(String captcha, HttpSession session);

}
