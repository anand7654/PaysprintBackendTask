package com.anand.Pangst.Service;

import com.google.code.kaptcha.impl.DefaultKaptcha;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;

@Service
public class CaptchaServiceImpl  implements CaptchaService{

    @Autowired
    private DefaultKaptcha captchaProducer;

    @Override
    public byte[] generateCaptcha(String pan, HttpSession session) throws Exception {
        session.setAttribute("PAN_NUMBER", pan);

        String captchaText = captchaProducer.createText();
        session.setAttribute("CAPTCHA", captchaText);
        System.out.print(captchaText);

        BufferedImage image = captchaProducer.createImage(captchaText);
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(image, "jpg", baos);

        return baos.toByteArray();
    }

    @Override
    public boolean validateCaptcha(String captcha, HttpSession session) {
        String expected = (String) session.getAttribute("CAPTCHA");
        return (expected != null && expected.equalsIgnoreCase(captcha));
    }
}
