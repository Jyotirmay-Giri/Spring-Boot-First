package com.example.first.app;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {
    private Map<Integer,User> userDb = new HashMap<>();

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user){
        System.out.println(user.getEmail());
        userDb.putIfAbsent(user.getId(), user);
//        return ResponseEntity.status(HttpStatus.CREATED).body(user);
        return new ResponseEntity<>(user,HttpStatus.CREATED);

    }
    @PutMapping
    public ResponseEntity<User> updateUser(@RequestBody User user){
        if(userDb.containsKey(user.getId())){
            userDb.put(user.getId(),user);
            return new ResponseEntity<>(user,HttpStatus.OK);
        }
        return new ResponseEntity<>(user,HttpStatus.NOT_FOUND);


    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable int id){
        if(!userDb.containsKey(id)){
            return new ResponseEntity<>("Id Not Found",HttpStatus.NOT_FOUND);
        }
        userDb.remove(id);
        return new ResponseEntity<>("Successfully Deleted",HttpStatus.NO_CONTENT); // deletion succesful
    }
    @GetMapping
    public List<User> getUsers(){
        return new ArrayList<>(userDb.values());
    }

    @GetMapping("/{id}")
    public ResponseEntity<User>getUser(@PathVariable int id){
        if(! userDb.containsKey(id)){
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(userDb.get(id));
    }
    // We can access multiple pathVariable in a single url
    @GetMapping("/{userId}/orders/{orderId}")
    public ResponseEntity<User> getUserOrder
    (@PathVariable("userId") int id,
     @PathVariable int orderId) {

        System.out.println("ORDER ID" + orderId);

        if(! userDb.containsKey(id)){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
