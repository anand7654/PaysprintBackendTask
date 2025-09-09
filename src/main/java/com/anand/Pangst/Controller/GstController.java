package com.anand.Pangst.Controller;


import com.anand.Pangst.Service.GstService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.xml.transform.Result;

@RestController
@RequestMapping("/api/gst")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class GstController {

    @Autowired
    private GstService gstService;

    @GetMapping("/{pan}")
    public ResponseEntity<?> getGstDetails(@PathVariable String pan, HttpSession session){
        Object result=gstService.getGstDetails(pan,session);
        return  ResponseEntity.ok(result);
    }

}
