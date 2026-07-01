package Singleton;



/*
*
* This is Eager Loading approach
*
* when application starts it will be slow
*
* but when it wants its 1st instance it will be Fast because it's already creating it anyway if we want or don't want it will create instance
*
* This is thread safe
*
* */
public class RedisCache {
    private String URL;
    private String UserName;
    private String Password;
    private Integer port;

    private static RedisCache redisCache = new RedisCache("GoKart.com","khandagalepawan3@gmail.com","878829@Pawan",8080);

    private RedisCache(String URL, String UserName, String Password, Integer port) {
    }

    public static RedisCache getInstance(){
        return redisCache;
    }
}
