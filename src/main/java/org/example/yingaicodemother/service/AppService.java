package org.example.yingaicodemother.service;

import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.core.service.IService;
import org.example.yingaicodemother.entity.App;
import org.example.yingaicodemother.entity.User;
import org.example.yingaicodemother.model.entity.dto.app.AppQueryRequest;
import org.example.yingaicodemother.model.entity.vo.AppVO;
import reactor.core.publisher.Flux;

import java.util.List;

/**
 * 应用 服务层。
 *
 * @author <a href="https://github.com/yingzai1">程序员鱼皮</a>
 */
public interface AppService extends IService<App> {
    public AppVO getAppVO(App app);

    QueryWrapper getQueryWrapper(AppQueryRequest appQueryRequest);

    List<AppVO> getAppVOList(List<App> appList);

    Flux<String> chatToGenCode(Long appId, String message, User loginUser);

    String deployApp(Long appId, User loginUser);
}
