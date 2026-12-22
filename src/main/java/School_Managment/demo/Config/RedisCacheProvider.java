package School_Managment.demo.Config;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RedisCacheProvider {

    private final RedisTemplate<String, Object> redisTemplate;

    public void addData(String cacheName,
                        String key,
                        String value) {

        redisTemplate.opsForHash()
                .put(cacheName, key, value);
    }

    public String getData(String cacheName,
                          String key) {

        Object value =
                redisTemplate.opsForHash()
                        .get(cacheName, key);

        return value != null ? value.toString() : null;
    }
}
