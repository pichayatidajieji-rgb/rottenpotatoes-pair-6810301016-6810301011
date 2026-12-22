package th.ac.cdti.rottenpotatoes.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import th.ac.cdti.rottenpotatoes.service.MovieNotFoundException;

@RestControllerAdvice
class ApiExceptionHandler {

    @ExceptionHandler(MovieNotFoundException.class)
    ResponseEntity<ProblemDetail> handleNotFound(MovieNotFoundException ex) {
        ProblemDetail problem =
                ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
        problem.setTitle("Movie not found");
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .contentType(MediaType.APPLICATION_PROBLEM_JSON)
                .body(problem);
    }
}
