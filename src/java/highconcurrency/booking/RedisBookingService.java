/*
package highconcurrency.booking;

import org.redisson.api.RScript;
import org.redisson.api.RedissonClient;
import org.redisson.client.codec.StringCodec;
import java.util.Collections;
import java.util.List;

*/
/**
 * 使用 Redis Lua 脚本处理高并发约课的核心服务。
 * 设计目标：支撑 10,000+ TPS。
 *//*

public class RedisBookingService {

    private final RedissonClient redissonClient;

    // Lua 脚本确保原子性：检查可用性，如果可用则设置 studentId
    private static final String LUA_SCRIPT =
            "local slotKey = KEYS[1];\n" +
            "local studentId = ARGV[1];\n" +
            "local currentStatus = redis.call('get', slotKey);\n" +
            "if currentStatus == false or currentStatus == '0' then\n" +
            "    redis.call('set', slotKey, studentId);\n" +
            "    redis.call('expire', slotKey, 86400);\n" + // 设置 24 小时过期
            "    return 1;\n" +
            "else\n" +
            "    return 0;\n" +
            "end";

    public RedisBookingService(RedissonClient redissonClient) {
        this.redissonClient = redissonClient;
    }

    */
/**
     * 尝试预约槽位。
     * @param teacherId 老师 ID
     * @param slotId 槽位 ID (例如: "2023-10-27-09-00")
     * @param studentId 学生 ID
     * @return 如果预约成功返回 true，否则返回 false
     *//*

    public boolean bookSlot(String teacherId, String slotId, String studentId) {
        String key = "booking:slot:" + teacherId + ":" + slotId;
        
        RScript script = redissonClient.getScript(StringCodec.INSTANCE);
        Long result = script.eval(
                RScript.Mode.READ_WRITE,
                LUA_SCRIPT,
                RScript.ReturnType.INTEGER,
                Collections.singletonList(key),
                studentId
        );

        if (result != null && result == 1) {
            // Redis 层逻辑成功。现在发送到 MQ 进行异步持久化。
            enqueueBookingRequest(teacherId, slotId, studentId);
            return true;
        }
        return false;
    }

    private void enqueueBookingRequest(String teacherId, String slotId, String studentId) {
        // 模拟发送消息到 RocketMQ
        System.out.println(String.format("[MQ] 已入队: 老师 %s, 槽位 %s, 学生 %s", teacherId, slotId, studentId));
        // 实际场景中：rocketMQTemplate.convertAndSend("booking-topic", new BookingMessage(...));
    }
}
*/
