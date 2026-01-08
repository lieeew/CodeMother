package org.example.yingaicodemother.model.entity.enums;

import cn.hutool.core.util.ObjUtil;
import lombok.Data;
import lombok.Getter;

@Getter
//对于角色这样的值数量有限、可以枚举的字段，最好定义一个枚举类，便于在项目中获取值、减少枚举值输入错误的情况
public enum UserRoleEnum {
    USER("用户", "user"),
    ADMIN("管理员", "admin");
    private final String text;

    private final String value;

    UserRoleEnum(String text, String value) {
        this.text = text;
        this.value = value;
    }
    /**
     * 根据 value 获取枚举,并返回枚举对象
     * @param value 枚举值的value
     * @return 枚举值
     */
    public static UserRoleEnum getEnumByValue(String value) {
        if (ObjUtil.isEmpty(value)) {
            return null;
        }
        for (UserRoleEnum anEnum : UserRoleEnum.values()) {//UserRoleEnum.values() 返回一个包含该枚举类所有枚举常量的数组
            if (anEnum.value.equals(value)) {
                return anEnum;
            }
        }
        return null;
    }
}
