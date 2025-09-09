package com.anand.Pangst.Repository;

import com.anand.Pangst.Entity.GetDetail;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface GstRepository extends JpaRepository<GetDetail,Long> {
    Optional<GetDetail> findByPanNumber(String panNumber);
}
