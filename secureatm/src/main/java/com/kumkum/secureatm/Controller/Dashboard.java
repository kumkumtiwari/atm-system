package com.kumkum.secureatm.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Dashboard {

    @GetMapping("/dashboard")
    public String dashboard() {
        return "dashboard"; // dashboard.html
    }

    @GetMapping("/balance")
    public String balancePage() {
        return "balance"; // balance.html
    }

    @GetMapping("/withdraw")
    public String withdrawPage() {
        return "withdraw"; // withdraw.html
    }

    @GetMapping("/deposit")
    public String depositPage() {
        return "deposit"; // deposit.html
    }

    @GetMapping("/logout")
    public String logoutPage() {
        return "index"; // index.html
    }
}
