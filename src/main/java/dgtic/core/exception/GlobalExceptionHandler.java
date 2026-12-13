package dgtic.core.exception;

import dgtic.core.util.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.validation.BindException;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {
    @Autowired
    private MessageSource messageSource;
    // Excepciones generales por ExistException
    @ExceptionHandler(ExistException.class)
    @ResponseBody
    public ResponseEntity<ApiResponse<Void>> handleGeneralException(ExistException ex) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.error(ex.getMessage()));
    }

    // Excepciones generales por ExistException
    @ExceptionHandler(NotFoundElementException.class)
    @ResponseBody
    public ResponseEntity<ApiResponse<Void>> handleGeneralException(NotFoundElementException ex) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.error(ex.getMessage()));
    }

    // Excepciones generales por NotAllowedDeletedException
    @ExceptionHandler(NotAllowedDeletedException.class)
    @ResponseBody
    public ResponseEntity<ApiResponse<Void>> handleGeneralException(NotAllowedDeletedException ex) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.error(ex.getMessage()));
    }


    // Excepciones generales por ExistException
    @ExceptionHandler(NotFoundPageException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleGeneralException(NotFoundPageException ex, Model model) {
        return "errores/notFound";
    }

    //Excepciones generales de MethodArgumentNotValidException
    @ExceptionHandler({MethodArgumentNotValidException.class, BindException.class})
    public ResponseEntity<ApiResponse<Void>> handleValidationExceptions(BindException ex) {
        if (!ex.getBindingResult().getFieldErrors().isEmpty()) {
            FieldError primerError = ex.getBindingResult().getFieldErrors().get(0);
            String mensaje = messageSource.getMessage(primerError, LocaleContextHolder.getLocale());

            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(mensaje));
        }

        ObjectError errorGlobal = ex.getBindingResult().getGlobalErrors().get(0);
        String mensaje = messageSource.getMessage(errorGlobal, LocaleContextHolder.getLocale());

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.error(mensaje));
    }


    // Excepciones generales por IllegalArgumentException
    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseBody
    public ResponseEntity<ApiResponse<Void>> handleBusinessException(IllegalArgumentException ex) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.error(ex.getMessage()));
    }

    // Excepciones generales por RunTimeException
    @ExceptionHandler(RuntimeException.class)
    @ResponseBody
    public ResponseEntity<ApiResponse<Void>> handleBusinessException(RuntimeException ex) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.error(ex.getMessage()));
    }

    // Excepciones generales por Exception
    @ExceptionHandler(Exception.class)
    @ResponseBody
    public ResponseEntity<ApiResponse<Void>> handleGeneralException(Exception ex) {
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.error(ex.getMessage()));
    }

}