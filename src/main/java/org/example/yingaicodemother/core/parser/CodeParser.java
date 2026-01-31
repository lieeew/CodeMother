package org.example.yingaicodemother.core.parser;

/**
 * 代码解析器策略接口
 * @param <T>
 */
public interface CodeParser<T> {
    /**
     * 解析代码部分（由于返回类型不确定，所以使用泛型T）
     * @param codeContent 原始代码内容
     * @return 解析后的结果对象
     */
    T parseCode(String codeContent);
}
