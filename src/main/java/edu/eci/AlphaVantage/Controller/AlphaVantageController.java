package edu.eci.AlphaVantage.Controller;


import edu.eci.AlphaVantage.Service.AlphaVantageService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.net.URL;

@RestController
public class AlphaVantageController {
    @GetMapping
    @RequestMapping("/api/")
    public String getActionsIntraday(@RequestParam String function,
            @RequestParam URL url) throws IOException {
        return AlphaVantageService.requestAPI(url);
    }

}
