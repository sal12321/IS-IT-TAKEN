package com.BloomSearch.Search.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import redis.clients.jedis.UnifiedJedis;

@Configuration
public class RedisConfig {


    @Value("${redis.url}")
    private String redisUrl;

    @Bean(destroyMethod = "close")
    public UnifiedJedis unifiedJedis() {
        return new UnifiedJedis(redisUrl);
    }


}
