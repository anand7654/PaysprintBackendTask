package com.anand.Pangst.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "get_detail")
public class GetDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "pan_number", nullable = false, unique = true)
    private String panNumber;

    @Column(name = "gst_number")
    private String gstNumber;

    @Column(name = "status")
    private String status;

    @Column(name = "state")
    private String state;

    public GetDetail(){}

    public GetDetail(Long id, String panNumber, String gstNumber, String status, String state) {
        this.id = id;
        this.panNumber = panNumber;
        this.gstNumber = gstNumber;
        this.status = status;
        this.state = state;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPanNumber() {
        return panNumber;
    }

    public void setPanNumber(String panNumber) {
        this.panNumber = panNumber;
    }

    public String getGstNumber() {
        return gstNumber;
    }

    public void setGstNumber(String gstNumber) {
        this.gstNumber = gstNumber;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }
}
