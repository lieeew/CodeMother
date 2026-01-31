package org.example.yingaicodemother.core.parser;

import org.example.yingaicodemother.ai.model.enums.CodeGenTypeEnum;
import org.example.yingaicodemother.exception.BusinessException;
import org.example.yingaicodemother.exception.ErrorCode;

/**
 * 代码解析执行器
 * 根据代码类型执行相应的解析逻辑
 */
public class CodeParserExecutor {
    private static final HtmlCodeParser htmlCodeParser=new HtmlCodeParser();
    private static final MultiFileCodeParser multiFileCodeParser=new MultiFileCodeParser();

    /**
     * 执行代码解析
     * @param codeContent 代码内容
     * @param codeGenTypeEnum 代码生成类型
     * @return 解析结果（HtmlCodeResult或MutiFileCodeResult）
     */
    public static Object executeParser(String codeContent, CodeGenTypeEnum codeGenTypeEnum){
        return switch (codeGenTypeEnum){
            case HTML -> htmlCodeParser.parseCode(codeContent);
            case MULTI_FILE -> multiFileCodeParser.parseCode(codeContent);
            default -> throw new BusinessException(ErrorCode.SYSTEM_ERROR,"不支持的生成代码类型"+codeGenTypeEnum);
        };
    }
}
