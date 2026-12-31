//package com.bidsphere.bidsphere_backend.controller;
//
//import com.zaxxer.hikari.HikariDataSource;
//import com.zaxxer.hikari.HikariPoolMXBean;
//import org.springframework.web.bind.annotation.*;
//
//import javax.sql.DataSource;
//import java.sql.SQLException;
//import java.util.Map;
//
//@RestController
//@RequestMapping("/api/pool")
//public class ConnectionPoolController {
//
//    private final HikariDataSource dataSource;
//
//    public ConnectionPoolController(DataSource dataSource)
//            throws SQLException {
//
//        this.dataSource =
//                dataSource.unwrap(HikariDataSource.class);
//    }
//
//    @GetMapping("/stats")
//    public Map<String, Integer> getPoolStats() {
//
//        HikariPoolMXBean pool =
//                dataSource.getHikariPoolMXBean();
//
//        return Map.of(
//                "totalConnections", pool.getTotalConnections(),
//                "activeConnections", pool.getActiveConnections(),
//                "idleConnections", pool.getIdleConnections(),
//                "waitingThreads", pool.getThreadsAwaitingConnection()
//        );
//    }
//}
