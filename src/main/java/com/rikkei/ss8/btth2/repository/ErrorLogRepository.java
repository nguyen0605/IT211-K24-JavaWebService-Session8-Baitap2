package com.rikkei.ss8.btth2.repository;

import com.rikkei.ss8.btth2.entity.ErrorLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ErrorLogRepository extends JpaRepository<ErrorLog, Long> {
}

