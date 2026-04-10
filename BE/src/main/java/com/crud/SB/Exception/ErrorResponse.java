package com.crud.SB.Exception;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ErrorResponse {
    
    private int status;
    private String message;
    private LocalDateTime timeStamp;

    // public ErrorResponse(int status,String message) {
    //     this.message = message;
    //     this.status = status;
    //     this.timeStamp = LocalDateTime.now();
    // }

    // public void setStatus(int status) {
    //     this.status = status;
    // }

    // public void setMessage(String message) {
    //     this.message = message;
    // }

    // public void setTimeStamp(LocalDateTime timeStamp) {
    //     this.timeStamp = timeStamp;
    // }


    

}
