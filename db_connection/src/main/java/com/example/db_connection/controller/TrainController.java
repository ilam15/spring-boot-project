// package com.example.db_connection.controller;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.PathVariable;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RestController;

// import com.example.db_connection.entity.Train;
// import com.example.db_connection.service.TrainService;


// @RestController
// @RequestMapping("/api/trains")
// public class TrainController {
//     @Autowired
//     private TrainService TrainService;

//     @PostMapping
//     public ResponseEntity<Train>createTrain(@RequestBody Train train){
//         return ResponseEntity.ok(TrainService.createTrain(train));
//     }
//     public ResponseEntity<Train>getTrainById(@PathVariable Long id){
//         return ResponseEntity.ok(TrainService.getTrainById(id));
//     }
    
// }
