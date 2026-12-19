package com.arun.fraud.service;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import java.time.Duration;
/**
 * Counts how many transactions a user made in the last hour, using Redis.
 * Redis is fast in-memory storage, perfect for counters like this.
 * If Redis is down we return 0 instead of blocking payments (fail-open for velocity only).
 */
@Service
public class VelocityService {
  private final StringRedisTemplate redis;
  public VelocityService(StringRedisTemplate redis){this.redis=redis;}
  public int recordAndCount(String userEmail){
    try{
      String key="velocity:"+userEmail;
      Long count=redis.opsForValue().increment(key);
      if(count!=null && count==1) redis.expire(key,Duration.ofHours(1));
      return count==null?0:count.intValue();
    }catch(Exception e){ return 0; }
  }
}
