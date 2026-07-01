package multithreadedSingleton;

public class Client {
    static void main() {
    RedisCache redisCache = RedisCache.getInstance();
        System.out.println(redisCache);
    }
}
