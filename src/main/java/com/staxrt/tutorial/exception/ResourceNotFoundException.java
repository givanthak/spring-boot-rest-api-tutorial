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

import org.springframework.web.bind.annotation.ResponseStatus;

 import org.springframework.http.HttpStatus;
// import org.springframework.web.bind.annotation.ResponseStatus;

// /**
//  * The type Resource not found exception.
//  *
//  * @author Givantha Kalansuriya
//  */
// @ResponseStatus(value = HttpStatus.NOT_FOUND)
// public class ResourceNotFoundException extends Exception {

//   /**
//    * Instantiates a new Resource not found exception.
//    *
//    * @param message the message
//    */
//   public ResourceNotFoundException(String message) {
//     super(message);
//   }
// }

@ResponseStatus(org.springframework.http.HttpStatus.NOT_FOUND)
public class ResourceNotFoundException extends RuntimeException {
  public ResourceNotFoundException(String msg) {
    super(msg);
  }
}
