// /*
//  *
//  *  Copyright (c) 2018-2020 Givantha Kalansuriya, This source is a part of
//  *   Staxrt - sample application source code.
//  *   http://staxrt.com
//  *
//  *   Licensed under the Apache License, Version 2.0 (the "License");
//  *   you may not use this file except in compliance with the License.
//  *   You may obtain a copy of the License at
//  *
//  *      http://www.apache.org/licenses/LICENSE-2.0
//  *
//  *   Unless required by applicable law or agreed to in writing, software
//  *   distributed under the License is distributed on an "AS IS" BASIS,
//  *   WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
//  *   See the License for the specific language governing permissions and
//  *   limitations under the License.
//  *
//  */

 package com.staxrt.tutorial.exception;

// import org.springframework.http.HttpStatus;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.ControllerAdvice;
// import org.springframework.web.bind.annotation.ExceptionHandler;
// import org.springframework.web.context.request.WebRequest;

// import java.util.Date;

// /**
//  * The type Global exception handler.
//  *
//  * @author Givantha Kalansuriya
//  */
// @ControllerAdvice
// public class GlobalExceptionHandler {

//   /**
//    * Resource not found exception response entity.
//    *
//    * @param ex the ex
//    * @param request the request
//    * @return the response entity
//    */
//   @ExceptionHandler(ResourceNotFoundException.class)
//   public ResponseEntity<?> resourceNotFoundException(
//       ResourceNotFoundException ex, WebRequest request) {
//     ErrorResponse errorDetails =
//         new ErrorResponse(new Date(), HttpStatus.NOT_FOUND.toString(), ex.getMessage(), request.getDescription(false));
//     return new ResponseEntity<>(errorDetails, HttpStatus.NOT_FOUND);
//   }

//   /**
//    * Globle excpetion handler response entity.
//    *
//    * @param ex the ex
//    * @param request the request
//    * @return the response entity
//    */
//   @ExceptionHandler(Exception.class)
//   public ResponseEntity<?> globleExcpetionHandler(Exception ex, WebRequest request) {
//     ErrorResponse errorDetails =
//         new ErrorResponse(new Date(), HttpStatus.INTERNAL_SERVER_ERROR.toString() ,ex.getMessage(), request.getDescription(false));
//     return new ResponseEntity<>(errorDetails, HttpStatus.INTERNAL_SERVER_ERROR);
//   }
// }

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler{
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFoundException(ResourceNotFoundException ex) {
        ErrorResponse errorResponse = new ErrorResponse(ex.getMessage(), HttpStatus.NOT_FOUND.value());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
    }

    @ExceptionHandler(UserAlreadyExistException.class)
    public ResponseEntity<ErrorResponse> handleAlreadyExistUserException(UserAlreadyExistException ex){
        ErrorResponse errorResponse = new ErrorResponse(ex.getMessage(), HttpStatus.CONFLICT.value());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(errorResponse);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handeleGlobalException(Exception ex){
        ErrorResponse errorResponse = new ErrorResponse("INTERNAL_SERVER_ERROR", HttpStatus.INTERNAL_SERVER_ERROR.value());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }
}
