package com.sparktech.springportfolio2;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Slf4j
@Controller
public class IndexController {
    @GetMapping("index")                         //for rout, the name up to me, rout name must not same
    public String contactpage(){
        return "index";           //the HTML file which I want to show
    }

    // method for receive(post)
    @PostMapping("submit-form" )
    public String submitform(@ModelAttribute Contact index){
        log.info("Informations are submitted {}",index);           //contact info will be in {}

        return "redirect:/index";                             // which page I want to show after above work, redirect for return the same URL
    }
}
