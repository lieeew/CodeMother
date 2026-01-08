package org.example.yingaicodemother.aop;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.example.yingaicodemother.annotation.AuthCheck;
import org.example.yingaicodemother.entity.User;
import org.example.yingaicodemother.exception.BusinessException;
import org.example.yingaicodemother.exception.ErrorCode;
import org.example.yingaicodemother.model.entity.enums.UserRoleEnum;
import org.example.yingaicodemother.service.UserService;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Aspect
public class AuthInterceptor {
    @Resource
    private UserService userService;

    /**
     * 权限界定：代码实现逻辑：先检查方式是否为公共方法---》
     * @param proceedingJoinPoint
     * @param authCheck
     * @return
     * @throws Throwable
     */
    @Around("@annotation(authCheck)")//指定其在指定的注解生效
    public Object doInterceptor(ProceedingJoinPoint proceedingJoinPoint, AuthCheck authCheck) throws Throwable {
        String mustRole = authCheck.mustRole();
        RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
        //TODO待总结
        //问：RequestContextHolder作用是什么？
        //1、在线程范围内存储请求上下文：它将 HttpServletRequest、HttpServletResponse 等请求信息与当前线程关联起来
        //2、跨方法访问请求信息：在 AOP 拦截器、服务层方法等没有直接接收请求参数的地方，依然可以获取到请求信息
        //3、支持异步处理：在异步处理场景中，也能正确获取到对应的请求上下文
        HttpServletRequest request = ((ServletRequestAttributes) requestAttributes).getRequest();
        //当前登陆用户
        User loginUser = userService.getLoginUser(request);
        UserRoleEnum mustRoleEnum = UserRoleEnum.getEnumByValue(mustRole);
        if(mustRoleEnum==null){//指定的方法不需要权限
            return proceedingJoinPoint.proceed();
        }
        //以下为：必须有该权限才通过
        //获取当前用户具有的权限
        UserRoleEnum userRoleEnum = UserRoleEnum.getEnumByValue(loginUser.getUserRole());
        if(userRoleEnum==null){
            throw new BusinessException(ErrorCode.NO_AUTH_ERROR);
        }
        //要求必须有管理员权限，但用户没有管理员权限，拒绝。（及管理员专用的方法）
        if(UserRoleEnum.ADMIN.equals(mustRoleEnum)&&!UserRoleEnum.ADMIN.equals(userRoleEnum)){
            //第一个判断：检查当前方法是为管理员独享
            //第二个判断：检查当前用户不是管理员
            throw new BusinessException(ErrorCode.NO_AUTH_ERROR);
        }
        //通过权限校验放行
        return proceedingJoinPoint.proceed();
    }
}
