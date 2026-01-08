package org.example.yingaicodemother.model.entity.dto.user;

import lombok.Getter;

import java.io.Serializable;
@Getter
public class UserRegisterRequest implements Serializable {//继承这个类是为了保证保存到硬盘不出问题
    private static final long serialVersionUID = 3191241716373120793L;
    /**
     * 账号
     */
    private String userAccount;

    /**
     * 密码
     */
    private String userPassword;

    /**
     * 确认密码
     */
    private String checkPassword;
}
