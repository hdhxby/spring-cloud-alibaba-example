package io.github.hdhxby.example.dubbo.service.impl;

import io.github.hdhxby.example.dubbo.service.EchoDubboService;
import org.apache.dubbo.config.annotation.DubboService;

@DubboService
public class EchoDubboServiceImpl implements EchoDubboService {

    @Override
    public String echo(String name, Long millis){
        if (millis < 0) {
            throw new RuntimeException();
        } else if(millis > 0) {
            try {
                Thread.sleep(millis);
            } catch (InterruptedException e) {
                // nothing.
            }
        }
        return String.format("hello %s,sleep %d millis.", name, millis);
    }
}
