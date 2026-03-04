package com.Project.ConfigurationManager.service;


import org.springframework.boot.autoconfigure.condition.ConditionalOnProperties;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

@Service
@ConditionalOnProperty(prefix = "feature.email",value = "enable",havingValue="true" ,matchIfMissing = false)
public class EmailService {


}
