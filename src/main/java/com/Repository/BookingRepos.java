package com.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Entity.Booking;

@Repository
public interface BookingRepos extends JpaRepository<Booking, Integer> {

    List<Booking> findByEvent_Eventid(Integer eventid);

    List<Booking> findByUser_Id(Integer id);

}