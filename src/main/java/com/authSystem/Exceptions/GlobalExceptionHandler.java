package com.authSystem.Exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.authSystem.Responses.MessageResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	 @ExceptionHandler(UserAlreadyExistsException.class)
	    public ResponseEntity<MessageResponse> handleUserAlreadyExists(UserAlreadyExistsException ex) {
		 MessageResponse resp=new MessageResponse();
		 resp.setMessage(ex.getMessage());
		 resp.setSuccess(false);
		 resp.setStatus(HttpStatus.BAD_REQUEST);
			return new ResponseEntity<>(resp,HttpStatus.BAD_REQUEST);

	    }

	    @ExceptionHandler(RoleNotFoundException.class)
	    public ResponseEntity<MessageResponse> handleRoleNotFound(RoleNotFoundException ex) {

	    	 MessageResponse resp=new MessageResponse();
			 resp.setMessage(ex.getMessage());
			 resp.setSuccess(false);
			 resp.setStatus(HttpStatus.NOT_FOUND);
				return new ResponseEntity<>(resp,HttpStatus.NOT_FOUND);
	    }

	    // General Exception
	    @ExceptionHandler(Exception.class)
	    public ResponseEntity<MessageResponse> handleAllExceptions(Exception ex) {

	    	 MessageResponse resp=new MessageResponse();
			 resp.setMessage(ex.getMessage());
			 resp.setSuccess(false);
			 resp.setStatus(HttpStatus.INTERNAL_SERVER_ERROR);
				return new ResponseEntity<>(resp,HttpStatus.INTERNAL_SERVER_ERROR);
	    	
	    }
	    
	    // ---------------- Product Management Exceptions ----------------

	    @ExceptionHandler(ProductNotFoundException.class)
	    public ResponseEntity<MessageResponse> handleProductNotFound(ProductNotFoundException ex) {
	    	 MessageResponse resp=new MessageResponse();
			 resp.setMessage(ex.getMessage());
			 resp.setSuccess(false);
			 resp.setStatus(HttpStatus.INTERNAL_SERVER_ERROR);
				return new ResponseEntity<>(resp,HttpStatus.INTERNAL_SERVER_ERROR);
	        
	        
	    }

	    @ExceptionHandler(CategoryNotFoundException.class)
	    public ResponseEntity<MessageResponse> handleCategoryNotFound(CategoryNotFoundException ex) {
	    	
	    	
	    	 MessageResponse resp=new MessageResponse();
			 resp.setMessage(ex.getMessage());
			 resp.setSuccess(false);
			 resp.setStatus(HttpStatus.NOT_FOUND);
				return new ResponseEntity<>(resp,HttpStatus.NOT_FOUND);
	    }

	    @ExceptionHandler(DuplicateProductException.class)
	    public ResponseEntity<MessageResponse> handleDuplicateProduct(DuplicateProductException ex) {
	    	
	    	 MessageResponse resp=new MessageResponse();
			 resp.setMessage(ex.getMessage());
			 resp.setSuccess(false);
			 resp.setStatus(HttpStatus.CONFLICT);
				return new ResponseEntity<>(resp,HttpStatus.CONFLICT);
	    }

	    @ExceptionHandler(DuplicateCategoryException.class)
	    public ResponseEntity<MessageResponse> handleDuplicateCategory(DuplicateCategoryException ex) {
	    	
	    	 MessageResponse resp=new MessageResponse();
			 resp.setMessage(ex.getMessage());
			 resp.setSuccess(false);
			 resp.setStatus(HttpStatus.CONFLICT);
				return new ResponseEntity<>(resp,HttpStatus.CONFLICT);
	    }

	    @ExceptionHandler(PriceHistoryNotFoundException.class)
	    public ResponseEntity<MessageResponse> handlePriceHistoryNotFound(PriceHistoryNotFoundException ex) {
	    	 MessageResponse resp=new MessageResponse();
			 resp.setMessage(ex.getMessage());
			 resp.setSuccess(false);
			 resp.setStatus(HttpStatus.NOT_FOUND);
				return new ResponseEntity<>(resp,HttpStatus.NOT_FOUND);
	    }
	    
	    @ExceptionHandler(StockNotFoundException.class)
	    public ResponseEntity<MessageResponse> handleStockNotFound(StockNotFoundException ex) {
	    	 MessageResponse resp=new MessageResponse();
			 resp.setMessage(ex.getMessage());
			 resp.setSuccess(false);
			 resp.setStatus(HttpStatus.NOT_FOUND);
				return new ResponseEntity<>(resp,HttpStatus.NOT_FOUND);
	    }

	    @ExceptionHandler(StockLogNotFoundException.class)
	    public ResponseEntity<MessageResponse> handleStockLogNotFound(StockLogNotFoundException ex) {
	    	 MessageResponse resp=new MessageResponse();
			 resp.setMessage(ex.getMessage());
			 resp.setSuccess(false);
			 resp.setStatus(HttpStatus.NOT_FOUND);
				return new ResponseEntity<>(resp,HttpStatus.NOT_FOUND);
	    }

	    @ExceptionHandler(InsufficientStockException.class)
	    public ResponseEntity<MessageResponse> handleInsufficientStock(InsufficientStockException ex) {
	    	 MessageResponse resp=new MessageResponse();
			 resp.setMessage(ex.getMessage());
			 resp.setSuccess(false);
			 resp.setStatus(HttpStatus.NOT_FOUND);
				return new ResponseEntity<>(resp,HttpStatus.NOT_FOUND);
	    }

	 

	    @ExceptionHandler(StockAlreadyExistsException.class)
	    public ResponseEntity<MessageResponse> handleStockAlreadyExists(StockAlreadyExistsException ex) {
	    	 MessageResponse resp=new MessageResponse();
			 resp.setMessage(ex.getMessage());
			 resp.setSuccess(false);
			 resp.setStatus(HttpStatus.CONFLICT);
				return new ResponseEntity<>(resp,HttpStatus.CONFLICT);
	    }
	    

	    @ExceptionHandler(SaleNotFoundException.class)
	    public ResponseEntity<MessageResponse> handleSaleNotFound(SaleNotFoundException ex) {

	    	MessageResponse resp=new MessageResponse();
			 resp.setMessage(ex.getMessage());
			 resp.setSuccess(false);
			 resp.setStatus(HttpStatus.NOT_FOUND);
				return new ResponseEntity<>(resp,HttpStatus.NOT_FOUND);
	    }

	    @ExceptionHandler(SaleItemNotFoundException.class)
	    public ResponseEntity<MessageResponse> handleSaleItemNotFound(SaleItemNotFoundException ex) {

	    	MessageResponse resp=new MessageResponse();
			 resp.setMessage(ex.getMessage());
			 resp.setSuccess(false);
			 resp.setStatus(HttpStatus.NOT_FOUND);
				return new ResponseEntity<>(resp,HttpStatus.NOT_FOUND);
	    }

	    @ExceptionHandler(CustomerNotFoundException.class)
	    public ResponseEntity<MessageResponse> handleCustomerNotFound(CustomerNotFoundException ex) {

	    	MessageResponse resp=new MessageResponse();
			 resp.setMessage(ex.getMessage());
			 resp.setSuccess(false);
			 resp.setStatus(HttpStatus.NOT_FOUND);
				return new ResponseEntity<>(resp,HttpStatus.NOT_FOUND);
	    }

	    // ➕ NotificationNotFoundException
	    @ExceptionHandler(NotificationNotFoundException.class)
	    public ResponseEntity<MessageResponse> handleNotificationNotFound(NotificationNotFoundException ex) {

	    	
	    	MessageResponse resp=new MessageResponse();
			 resp.setMessage(ex.getMessage());
			 resp.setSuccess(false);
			 resp.setStatus(HttpStatus.NOT_FOUND);
				return new ResponseEntity<>(resp,HttpStatus.NOT_FOUND);
	    }

	    // ➕ AlertLogNotFoundException
	    @ExceptionHandler(AlertLogNotFoundException.class)
	    public ResponseEntity<MessageResponse> handleAlertLogNotFound(AlertLogNotFoundException ex) {

	    	
	    	MessageResponse resp=new MessageResponse();
			 resp.setMessage(ex.getMessage());
			 resp.setSuccess(false);
			 resp.setStatus(HttpStatus.NOT_FOUND);
				return new ResponseEntity<>(resp,HttpStatus.NOT_FOUND);
	    }
}
