package com.web.ratelimiter.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "ips")
@NoArgsConstructor
@Getter
@Setter
public class IPStore {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String ip;
    private String uri;

    private int count;

    private LocalDateTime firstRequestTime;

    public IPStore(String ip,String uri,int count,LocalDateTime actualTime){
        this.ip=ip;
        this.uri=uri;
        this.count=count;
        this.firstRequestTime=actualTime;
    }
}
