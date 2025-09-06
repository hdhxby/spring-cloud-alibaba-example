package io.github.hdhxby.example.dubbo.web.rest.impl;

import io.github.hdhxby.example.dubbo.service.EchoDubboService;
import io.github.hdhxby.example.dubbo.web.rest.EchoDubboResource;
import org.apache.dubbo.config.annotation.DubboReference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EchoDubboResourceImpl implements EchoDubboResource {

    private static final Logger logger = LoggerFactory.getLogger(EchoDubboResourceImpl.class);

    @DubboReference
    private EchoDubboService echoDubboService;

    @Override
    public ResponseEntity<String> echo(@RequestParam(value = "name",defaultValue = "world",required = false) String name,@RequestParam(value = "millis",defaultValue = "0",required = false) Long millis){
        return ResponseEntity.ok(echoDubboService.echo(name,millis));
    }
}
