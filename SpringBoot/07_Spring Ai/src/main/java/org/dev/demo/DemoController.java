package org.dev.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin("*")
public class DemoController {

    @Autowired
    DemoService demoService;

    @RequestMapping("/ai")
    public String getMessage(@RequestBody String msg){
        return demoService.getResponse(msg);
    }

}
