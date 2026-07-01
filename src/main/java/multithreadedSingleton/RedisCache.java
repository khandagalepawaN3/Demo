package multithreadedSingleton;


/*
* This is a Lazy loading approach which is thread safe if double-checked locking
*
* when application starts its faster
*
* but when it needs it's first thread then it will be slower because check conditions are there while creating an instance
*
* and this is not thread safe for single check
*
* need to do double check for making it thread safe.
*
*
*    1st approach ->  single check
*    2nd approach ->  double check
*
* */
public class RedisCache {
    private String URL;
    private String UserName;
    private String Password;
    private Integer port;

    private static RedisCache redisCache;

    private RedisCache(String URL, String UserName, String Password, Integer port) {

    }


    /*
    *  Single check approach ->
    * ----->>>>> this is just done by single check which is not thread safe
    *
    *  */

//    public static RedisCache getInstance(){
//         if(redisCache == null){
//             redisCache = new RedisCache(null, null, null, null);
//         }
//         return redisCache;
//    }


/*
* Double Lock check approach ->
*
* ---->>>> done by double checking if instance is null to make it thread safe
*
* */
    public static RedisCache getInstance(){
         if(redisCache == null){
             synchronized (RedisCache.class){
                 if(redisCache==null){
                 redisCache = new RedisCache(null, null, null, null);
                 }
             }
         }
         return redisCache;
    }

}
