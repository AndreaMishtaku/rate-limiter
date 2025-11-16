package com.web.ratelimiter.repository;

import com.web.ratelimiter.model.IPStore;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IPStoreRepository extends CrudRepository<IPStore,Long> {

    Optional<IPStore> findByIp(String ip);
}
