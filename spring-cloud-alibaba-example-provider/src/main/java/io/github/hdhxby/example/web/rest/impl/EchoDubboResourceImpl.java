package io.github.hdhxby.example.web.rest.impl;

import io.github.hdhxby.example.dubbo.service.EchoDubboService;
import io.github.hdhxby.example.web.rest.EchoDubboResource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
public class EchoDubboResourceImpl implements EchoDubboResource {

    private static final Logger logger = LoggerFactory.getLogger(EchoDubboResourceImpl.class);

    @Autowired
    private EchoDubboService echoDubboService;

    @Override
    public Mono<ResponseEntity<String>> echo(@RequestParam(value = "name",defaultValue = "world",required = false) String name, @RequestParam(value = "millis",defaultValue = "0",required = false) Long millis){
        return Mono.just(ResponseEntity.ok(echoDubboService.echo(name,millis)));
    }
}
