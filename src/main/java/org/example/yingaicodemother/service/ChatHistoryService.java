package org.example.yingaicodemother.service;

import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.core.service.IService;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import org.example.yingaicodemother.entity.ChatHistory;
import org.example.yingaicodemother.entity.User;
import org.example.yingaicodemother.model.entity.dto.chathistory.ChatHistoryQueryRequest;

import java.time.LocalDateTime;

/**
 * 对话历史 服务层。
 *
 * @author <a href="https://github.com/yingzai1">程序员鱼皮</a>
 */
public interface ChatHistoryService extends IService<ChatHistory> {
    // 方法负责将用户或 AI 的聊天消息保存到数据库中
    boolean addChatMessage(Long appId, String message, String messageType, Long userId);

    boolean deleteByAppId(Long appId);

    QueryWrapper getQueryWrapper(ChatHistoryQueryRequest chatHistoryQueryRequest);

    Page<ChatHistory> listAppChatHistoryByPage(Long appId, int pageSize,
                                               LocalDateTime lastCreateTime,
                                               User loginUser);

    int loadChatHistoryToMemory(Long appId, MessageWindowChatMemory chatMemory, int maxCount);
}
