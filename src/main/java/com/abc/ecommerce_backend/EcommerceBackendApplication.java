package com.abc.ecommerce_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.core.env.Environment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.time.LocalDateTime;
import java.util.Arrays;

@SpringBootApplication
public class EcommerceBackendApplication extends SpringBootServletInitializer implements ApplicationRunner {

    @Autowired
    private Environment environment;

    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(EcommerceBackendApplication.class);

        // 添加启动前的自定义配置
        app.setBanner(new CustomBanner());

        // 运行应用
        app.run(args);
    }

    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder builder) {
        // 支持WAR包部署
        return builder.sources(EcommerceBackendApplication.class);
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        // 应用启动后执行
        logApplicationStartup();
    }

    private void logApplicationStartup() {
        String protocol = "http";
        String serverPort = environment.getProperty("server.port", "8080");
        String contextPath = environment.getProperty("server.servlet.context-path", "");
        String hostAddress = "localhost";

        try {
            hostAddress = InetAddress.getLocalHost().getHostAddress();
        } catch (UnknownHostException e) {
            // 使用默认的localhost
        }

        System.out.println("\n" +
                "=============================================================\n" +
                "🛒 电商后台系统启动成功! \n" +
                "=============================================================\n" +
                "➤ 应用名称: " + environment.getProperty("spring.application.name", "Shop Backend") + "\n" +
                "➤ 启动时间: " + LocalDateTime.now() + "\n" +
                "➤ 运行环境: " + Arrays.toString(environment.getActiveProfiles()) + "\n" +
                "➤ 访问地址: " + protocol + "://" + hostAddress + ":" + serverPort + contextPath + "\n" +
                "➤ 本地访问: " + protocol + "://localhost:" + serverPort + contextPath + "\n" +
                "➤ API文档: " + protocol + "://localhost:" + serverPort + contextPath + "/swagger-ui.html\n" +
                "➤ 数据库: " + environment.getProperty("spring.datasource.url", "未配置") + "\n" +
                "=============================================================\n");
    }

    // 自定义Banner
    static class CustomBanner implements org.springframework.boot.Banner {
        @Override
        public void printBanner(org.springframework.core.env.Environment environment,
                                Class<?> sourceClass, java.io.PrintStream out) {
            out.println("\n" +
                    "  ███████╗██╗  ██╗ ██████╗ ██████╗     ██████╗  █████╗  ██████╗██╗  ██╗███████╗███╗   ██╗██████╗ \n" +
                    "  ██╔════╝██║  ██║██╔═══██╗██╔══██╗    ██╔══██╗██╔══██╗██╔════╝██║ ██╔╝██╔════╝████╗  ██║██╔══██╗\n" +
                    "  ███████╗███████║██║   ██║██████╔╝    ██████╔╝███████║██║     █████╔╝ █████╗  ██╔██╗ ██║██║  ██║\n" +
                    "  ╚════██║██╔══██║██║   ██║██╔═══╝     ██╔══██╗██╔══██║██║     ██╔═██╗ ██╔══╝  ██║╚██╗██║██║  ██║\n" +
                    "  ███████║██║  ██║╚██████╔║██║         ██████╔╝██║  ██║╚██████╗██║  ██╗███████╗██║ ╚████║██████╔╝\n" +
                    "  ╚══════╝╚═╝  ╚═╝ ╚═════╝ ╚═╝         ╚═════╝ ╚═╝  ╚═╝ ╚═════╝╚═╝  ╚═╝╚══════╝╚═╝  ╚═══╝╚═════╝ \n" +
                    "                                                                                                  \n");
        }
    }

    // 健康检查端点（可选）
    @Bean
    public String healthCheck() {
        return "✅ Application is healthy";
    }

    // 应用信息Bean（可选）
    @Bean
    public ApplicationInfo applicationInfo() {
        return new ApplicationInfo(
                "Shop Backend System",
                "1.0.0",
                "电商平台后端API服务",
                "Java 21 + Spring Boot 3.5.5"
        );
    }

    // 应用信息类
    public static class ApplicationInfo {
        private final String name;
        private final String version;
        private final String description;
        private final String technology;

        public ApplicationInfo(String name, String version, String description, String technology) {
            this.name = name;
            this.version = version;
            this.description = description;
            this.technology = technology;
        }

        // Getter方法
        public String getName() { return name; }
        public String getVersion() { return version; }
        public String getDescription() { return description; }
        public String getTechnology() { return technology; }

        @Override
        public String toString() {
            return String.format("ApplicationInfo{name='%s', version='%s', description='%s', technology='%s'}",
                    name, version, description, technology);
        }
    }
}
