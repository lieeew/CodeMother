package org.example.yingaicodemother.ai;

import dev.langchain4j.service.SystemMessage;
import org.example.yingaicodemother.ai.model.HtmlCodeResult;
import org.example.yingaicodemother.ai.model.MultiFileCodeResult;
import reactor.core.publisher.Flux;

/**
 * 创建服务接口
 */
public interface AiCodeGeneratorService {
    /**
     * 生成 HTML 代码（流式）
     *
     * @param userMessage 用户消息
     * @return 生成的代码结果
     */
    @SystemMessage(fromResource = "prompt/codegen-html-system-prompt.txt")
    Flux<String> generateHtmlCodeStream(String userMessage);

    /**
     * 生成多文件代码（流式）
     *
     * @param userMessage 用户消息
     * @return 生成的代码结果
     */
    @SystemMessage(fromResource = "prompt/codegen-multi-file-system-prompt.txt")
    Flux<String> generateMultiFileCodeStream(String userMessage);

}


