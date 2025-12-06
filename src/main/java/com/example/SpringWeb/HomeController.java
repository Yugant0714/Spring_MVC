package com.example.SpringWeb;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HomeController {

    @RequestMapping("/")
    public String Home(){
        System.out.println("Home");
        return "index";
    }
    @RequestMapping("add")
    public ModelAndView ResultPage(int num1, int num2, ModelAndView mv){
        System.out.println("HomeController");
        int result = num1+num2;
        mv.addObject("result",result);
        mv.setViewName("result");
        return mv;
    }
}
