package com.kolli.employee.exception;
import org.springframework.http.*; import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*; import java.util.*;
@RestControllerAdvice
public class GlobalExceptionHandler {
 @ExceptionHandler(ResourceNotFoundException.class)
 public ResponseEntity<Map<String,Object>> notFound(ResourceNotFoundException ex){ return body(HttpStatus.NOT_FOUND,ex.getMessage()); }
 @ExceptionHandler(MethodArgumentNotValidException.class)
 public ResponseEntity<Map<String,Object>> invalid(MethodArgumentNotValidException ex){
   List<String> errors=new ArrayList<String>();
   ex.getBindingResult().getFieldErrors().forEach(e->errors.add(e.getField()+": "+e.getDefaultMessage()));
   Map<String,Object> m=new LinkedHashMap<String,Object>(); m.put("status",400); m.put("errors",errors);
   return ResponseEntity.badRequest().body(m); }
 @ExceptionHandler(Exception.class)
 public ResponseEntity<Map<String,Object>> other(Exception ex){ return body(HttpStatus.INTERNAL_SERVER_ERROR,"Unexpected error"); }
 private ResponseEntity<Map<String,Object>> body(HttpStatus s,String msg){ Map<String,Object> m=new LinkedHashMap<String,Object>(); m.put("status",s.value()); m.put("error",s.getReasonPhrase()); m.put("message",msg); return ResponseEntity.status(s).body(m); }
}
