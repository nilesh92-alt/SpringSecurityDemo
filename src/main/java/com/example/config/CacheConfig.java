package com.example.config;

import org.springframework.context.annotation.Configuration;

@Configuration
//@EnableCaching
public class CacheConfig {

//    @Bean
//    public CacheManager cacheManager(RedisConnectionFactory redisConnectionFactory) {
//        RedisSerializer<Object> jsonSerializer = RedisSerializer.json();
//
//
//        RedisCacheConfiguration redisCacheConfiguration = RedisCacheConfiguration
//                .defaultCacheConfig()
//                .prefixCacheNameWith("my-redis")
//                .entryTtl(Duration.ofSeconds(60))
//                .enableTimeToIdle()
//                .serializeKeysWith(RedisSerializationContext.SerializationPair.fromSerializer(new StringRedisSerializer()))
//                .serializeValuesWith(RedisSerializationContext.SerializationPair.fromSerializer(jsonSerializer));
//
//        return RedisCacheManager.builder(redisConnectionFactory).cacheDefaults(redisCacheConfiguration).build();
//
//
//    }


}
