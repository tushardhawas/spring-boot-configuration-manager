package com.Project.ConfigurationManager.controller;

import com.Project.ConfigurationManager.Config.DatabaseConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class ConfigController {

    @Value("${app.name}")
    private String appname;
    @Value("${app.version}")
    private String version;
    @Value("${app.description}")
    private String description;

    @Autowired
    private DatabaseConfig obj;

    @GetMapping("/config")
    public Map<String, String> Configaration() {
        Map<String, String> info = new HashMap<>();
        info.put("Name" ,appname);
        info.put("Version" ,version);
        info.put("Description" ,description);
        info.put("URL" ,obj.getUrl());
        info.put("Username" ,obj.getUsername());
        info.put("Environment" ,obj.getEnvironment());
return info;
    }
}


