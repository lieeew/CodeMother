package org.example.yingaicodemother.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import org.example.yingaicodemother.entity.App;
import org.example.yingaicodemother.mapper.AppMapper;
import org.example.yingaicodemother.service.AppService;
import org.springframework.stereotype.Service;

/**
 * 应用 服务层实现。
 *
 * @author <a href="https://github.com/yingzai1">程序员鱼皮</a>
 */
@Service
public class AppServiceImpl extends ServiceImpl<AppMapper, App>  implements AppService{

}
