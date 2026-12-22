package School_Managment.demo.Config;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.data.redis.core.RedisTemplate;

import java.util.Optional;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
@Slf4j
public class CacheService {

    private final RedisCacheProvider redisCacheProvider;
   // private final RedisConfig redisConfig;
    private final RedisTemplate<String, Object> redisTemplate;
    private final ObjectMapper objectMapper;

    @Value("${redis.cache.expire.minutes}")
    private long cacheTTL;

    /**
     * Get data from Redis Cache.
     */
    public <T> Optional<T> getCache(String cacheName,
                                    String key,
                                    Class<T> responseType) {

        try {

            String data = redisCacheProvider.getData(cacheName, key);

            if (data != null) {

                log.info("Cache Hit : {}", key);

                return Optional.of(
                        objectMapper.readValue(data, responseType));
            }

        } catch (Exception ex) {

            log.error("Error while reading cache : {}", ex.getMessage());

        }

        return Optional.empty();
    }

    /**
     * Store data into Redis Cache.
     */
    public <T> void saveCache(String cacheName,
                              String key,
                              T data) {

        try {

            String json = objectMapper.writeValueAsString(data);

            redisCacheProvider.addData(cacheName, key, json);

            redisTemplate.expire(cacheName, cacheTTL, TimeUnit.MINUTES);

            log.info("Cache Saved : {}", key);

        } catch (Exception ex) {

            log.error("Error while saving cache : {}", ex.getMessage());

        }

    }

    /**
     * Remove particular cache key.
     */
    public void clearCache(String cacheName,
                           String key) {

        redisTemplate.opsForHash().delete(cacheName, key);

        log.info("Cache Removed : {}", key);

    }
}