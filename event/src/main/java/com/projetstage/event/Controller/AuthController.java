package com.projetstage.event.Controller;

import com.projetstage.event.Model.Client;
import com.projetstage.event.Model.User;
import com.projetstage.event.Repository.AuthView;
import com.projetstage.event.Repository.ClientView;
import com.projetstage.event.Repository.GerantView;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin("*")
@RequestMapping("/Auth")
public class AuthController {
    @Autowired
    private AuthView authView;
    @PostMapping("/login")
    public User login(@RequestParam String email, @RequestParam String password) {
        return authView.login(email, password);

    }

}
