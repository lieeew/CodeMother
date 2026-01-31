package org.example.yingaicodemother.core.saver;

import cn.hutool.core.util.StrUtil;
import org.example.yingaicodemother.ai.model.HtmlCodeResult;
import org.example.yingaicodemother.ai.model.enums.CodeGenTypeEnum;
import org.example.yingaicodemother.exception.BusinessException;
import org.example.yingaicodemother.exception.ErrorCode;

/**
 * HTML代码文件保存期
 */
public class HtmlCodeFileSaverTemplate extends CodeFileSaverTemplate<HtmlCodeResult>{

    @Override
    protected CodeGenTypeEnum getCodeType() {
        return CodeGenTypeEnum.HTML;
    }

    @Override
    protected void saveFiles(HtmlCodeResult result, String baseDirPath) {
        //保存HTML文件
        writeToFile(baseDirPath,"index.html",result.getHtmlCode());
    }
    @Override
    protected void validateInput(HtmlCodeResult result){
        super.validateInput(result);
        if(StrUtil.isBlank(result.getHtmlCode())){
            throw new BusinessException(ErrorCode.SYSTEM_ERROR,"HTML代码不能为空");
        }
    }
}
