package com.Project.ConfigurationManager.Config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("prod")
public class ProdDatabaseConfig implements DatabaseConfig{


    @Value("${database.url}")
    private String url;
    @Value("${database.username}")
    private String username;
    @Value("${environment.name}")
    private String environment;


    @Override
    public String getUrl(){
        return url;
    }
    @Override
    public String getUsername(){
        return username;
    }
    @Override
    public String getEnvironment(){
        return environment;
    }

}
