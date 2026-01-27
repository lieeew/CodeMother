package org.example.yingaicodemother;

import org.example.yingaicodemother.ai.model.HtmlCodeResult;
import org.example.yingaicodemother.ai.model.MultiFileCodeResult;
import org.example.yingaicodemother.core.CodeParser;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class CodeParserTest {

    @Test
    void parseHtmlCode() {
        String codeContent = """
                <!DOCTYPE html>
                <html>
                <head>
                    <title>测试页面</title>
                </head>
                <body>
                    <h1>Hello World!</h1>
                </body>
                </html>
                """;
        HtmlCodeResult result = CodeParser.parseHtmlCode(codeContent);
        assertNotNull(result);
        assertNotNull(result.getHtmlCode());
        System.out.println("打印html代码");
        System.out.println(result.getHtmlCode());
    }

    @Test
    void parseMultiFileCode() {
        String codeContent = """
                创建一个完整的网页：
                ```html
                <!DOCTYPE html>
                <html>
                <head>
                    <title>多文件示例</title>
                    <link rel="stylesheet" href="style.css">
                </head>
                <body>
                    <h1>欢迎使用</h1>
                    <script src="script.js"></script>
                </body>
                </html>
                ```
                
                ```css
                h1 {
                    color: blue;
                    text-align: center;
                }
                ```
                
                ```js
                console.log('页面加载完成');
                ```
                
                文件创建完成！
                """;
        MultiFileCodeResult result = CodeParser.parseMultiFileCode(codeContent);
        assertNotNull(result);
        assertNotNull(result.getHtmlCode());
        System.out.println("打印html代码");
        System.out.println(result.getHtmlCode());
        assertNotNull(result.getCssCode());
        System.out.println("打印css代码");
        System.out.println(result.getCssCode());
        assertNotNull(result.getJsCode());
        System.out.println("打印js代码");
        System.out.println(result.getJsCode());
    }
}