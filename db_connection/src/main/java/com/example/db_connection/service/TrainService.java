// package com.example.db_connection.service;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;
// import com.example.db_connection.entity.Train;
// import com.example.db_connection.exception.ResourceNotFoundException;
// import com.example.db_connection.repository.TrainRepository;
// @Service
// public class TrainService {
//     @Autowired
//     private TrainRepository trainRepository;

//     public Train createTrain(Train train){
//         return trainRepository.save(train);
//     }
//      public Train getTrainById(Long id){
//         return trainRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("id not found!"));
//     }
// }
