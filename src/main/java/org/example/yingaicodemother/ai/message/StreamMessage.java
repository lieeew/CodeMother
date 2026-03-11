package org.example.yingaicodemother.ai.message;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 流式消息响应基类
 */
@Data
@AllArgsConstructor
@NoArgsConstructor//注意封装对象必须有无参构造函数，否则解析JSON会失败
public class StreamMessage {
    private String type;
}

