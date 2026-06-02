package com.cg.cgbank.contoller;

import com.cg.cgbank.model.Airline;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
// import java.util.stream.Stream;

@RestController
public class TestContoller {


    @GetMapping("/hello")
    public String getHello() {
        return "Welcome to Indigo";
    }

    @GetMapping("/flight")
    public ResponseEntity<List<Airline>> getFilghtDetailById() {
      return ResponseEntity.ok(listOfAirline());

    }



    private List<Airline> listOfAirline(){
      return   List.of(new Airline(1,"airline","destination"),
                new Airline(2,"airline","destination"));
    }
}
