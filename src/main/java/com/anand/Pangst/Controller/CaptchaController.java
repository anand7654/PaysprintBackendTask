package com.anand.Pangst.Controller;

import com.anand.Pangst.Service.CaptchaService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.awt.*;

@RestController
@RequestMapping("/api/pan")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")

public class CaptchaController {

     @Autowired
    private CaptchaService captchaService;

    @PostMapping("/captcha")
    public ResponseEntity<byte[]> getCaptcha(@RequestParam String pan, HttpSession session) throws Exception{
          byte[]image=captchaService.generateCaptcha(pan,session);
          return ResponseEntity.ok()
                  .contentType(MediaType.IMAGE_JPEG)
                  .body(image);
    }
    @PostMapping("/captcha/validate")
    public ResponseEntity<String> validateCaptcha(@RequestParam String captcha, HttpSession session) {
        boolean valid = captchaService.validateCaptcha(captcha, session);
        return valid ? ResponseEntity.ok("✅ Captcha Verified")
                : ResponseEntity.badRequest().body("❌ Invalid Captcha");
    }



}
