package com.springboot_book.demo.config;
import com.springboot_book.demo.interceptor.JWTIntercepter;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**") // 匹配所有路径，也可以指定路径模式，如 "/api/**"
                //.allowedOriginPatterns("*") // 允许的源
                .allowedOriginPatterns("http://localhost:8099") // 允许的源
                .allowedMethods("GET", "POST", "PUT", "DELETE") // 允许的方法
                .allowedHeaders("*") // 允许的头部信息，也可以指定具体的头部信息，如 "Authorization"
                .allowCredentials(true) // 是否允许发送Cookie等凭证信息
                .maxAge(3600); // 预检请求的缓存时间（秒）
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        JWTIntercepter jwtIntercepter = new JWTIntercepter();
        registry.addInterceptor(jwtIntercepter)
                .addPathPatterns("/**")
                //注意：登陆和注册请求放行
                .excludePathPatterns("/api/user/login", "/api/user/register");
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        //在windows环境下的图片存放资源路径
        String winPath = System.getProperty("user.dir") + "\\src\\main\\resources\\static\\files\\";
        //在Linux环境下的图片存放资源路径
        String linuxPath = "/usr/local/my_project/files/";
        String os = System.getProperty("os.name");
        if (os.toLowerCase().startsWith("win")) {  //windows系统
            //第一个方法设置访问路径前缀，第二个方法设置资源路径
            registry.addResourceHandler("/files/**").
                    addResourceLocations("file:" + winPath);
        } else {//linux系统
            registry.addResourceHandler("/files/**").
                    addResourceLocations("file:" + linuxPath);
        }

    }
}