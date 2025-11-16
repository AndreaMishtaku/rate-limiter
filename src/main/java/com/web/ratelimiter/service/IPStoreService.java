package com.web.ratelimiter.service;


import com.web.ratelimiter.model.IPStore;
import com.web.ratelimiter.repository.IPStoreRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class IPStoreService {

    private static final int MAX_NUMBER_OF_REQUEST=10;
    private static final long INTERVAL= 1000*60;
    private final IPStoreRepository ipStoreRepository;


    public boolean processRequest(String ip, String uri, LocalDateTime timestamp){

        Optional<IPStore> ipStoreOptional = ipStoreRepository.findByIp(ip);

        if(!ipStoreOptional.isPresent()){
            IPStore newIpStore = new IPStore(ip,uri,1,timestamp);
            ipStoreRepository.save(newIpStore);
            return true;
        }else{
            IPStore ipStore =ipStoreOptional.get();

            long diff = ChronoUnit.MILLIS.between(ipStore.getFirstRequestTime(), timestamp);
            if(diff>INTERVAL){
                ipStore.setCount(1);
                ipStore.setFirstRequestTime(timestamp);
                ipStoreRepository.save(ipStore);
                return true;
            }else if(ipStore.getCount()<MAX_NUMBER_OF_REQUEST){
                ipStore.setCount(ipStore.getCount()+1);
                ipStoreRepository.save(ipStore);
                return true;
            }else{
                return false;
            }
        }
    }
}
