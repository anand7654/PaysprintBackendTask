package com.anand.Pangst.Service;

import jakarta.servlet.http.HttpSession;


public interface GstService {

        Object getGstDetails(String pan, HttpSession session);
    }

