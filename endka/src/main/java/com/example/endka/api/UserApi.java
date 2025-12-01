package com.example.endka.api;

import com.example.endka.model.User;
import com.example.endka.service.MovieService;
import com.example.endka.service.impl.MyServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class UserApi {
    private final MyServiceImpl myServiceImpl;
    private final MovieService movieService;
    @GetMapping
    public String getAuth(){
        return "hello";
    }

    @PostMapping("/registr")
    public String getRegistr(@RequestBody User user){
        myServiceImpl.register(user);
        return "done";
    }

    @GetMapping("/movies")
    @PreAuthorize("hasAuthority('ROLE_USER')")
    public ResponseEntity<?> getAll(){
        return new ResponseEntity<>(movieService.getAll(), HttpStatus.OK);
    }

}
