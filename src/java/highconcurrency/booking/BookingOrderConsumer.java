/*
package highconcurrency.booking;

*/
/**
 * 模拟 MQ 消费者，处理数据库的异步持久化写入。
 * 在实际场景中，这将是一个 RocketMQ 或 Kafka 监听器。
 *//*

public class BookingOrderConsumer {

    */
/**
     * 处理从 MQ 接收到的约课消息。
     * 使用幂等逻辑防止重复写入。
     *//*

    public void onMessage(BookingMessage message) {
        try {
            // 1. 幂等校验（例如：检查 DB 中是否已存在该订单）
            if (isAlreadyProcessed(message.getOrderId())) {
                return;
            }

            // 2. 执行 DB 写入（乐观锁或唯一索引）
            // SQL: INSERT INTO bookings (id, teacher_id, slot_id, student_id) VALUES (...)
            // ON DUPLICATE KEY UPDATE status=1
            saveToDatabase(message);

            // 3. 向 MQ 确认处理成功
            System.out.println("[DB] 成功持久化预约订单: " + message.getOrderId());
        } catch (Exception e) {
            // 处理重试逻辑
            System.err.println("[DB] 持久化预约时出错: " + e.getMessage());
            throw e; // MQ 将根据消费状态进行重试
        }
    }

    private boolean isAlreadyProcessed(String orderId) {
        // 模拟 DB 检查
        return false;
    }

    private void saveToDatabase(BookingMessage message) {
        // 模拟 JDBC/JPA 调用
    }

    public static class BookingMessage {
        private String orderId;
        private String teacherId;
        private String slotId;
        private String studentId;

        public String getOrderId() { return orderId; }
        public String getTeacherId() { return teacherId; }
        public String getSlotId() { return slotId; }
        public String getStudentId() { return studentId; }
    }
}
*/
