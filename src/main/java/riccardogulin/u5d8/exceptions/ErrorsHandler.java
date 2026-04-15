package riccardogulin.u5d8.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import riccardogulin.u5d8.payloads.ErrorsPayload;

import java.time.LocalDateTime;

@RestControllerAdvice
// Grazie a quest'annotazione, questa classe avrà il ruolo di gestore di eccezioni
// Ogniqualvolta verrà lanciata un'eccezione, arriverà a questa classe
// Questa classe avrà N metodi, ognuno dedicato alla gestione di un tipo specifico di eccezione.
// Questi metodi dovranno essere annotati con @ExceptionHandler
public class ErrorsHandler {

	@ExceptionHandler(BadRequestException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST) // 400
	public ErrorsPayload handleBadRequest(BadRequestException ex) {
		return new ErrorsPayload(ex.getMessage(), LocalDateTime.now());
	}

	@ExceptionHandler(NotFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND) // 404
	// Tra le parentesi specifico il tipo di eccezione che dovrà gestire questo metodo
	public ErrorsPayload handleNotFoundEx(NotFoundException ex) { // Abbiamo accesso anche alla stessa eccezione
		return new ErrorsPayload(ex.getMessage(), LocalDateTime.now());
	}

	@ExceptionHandler(Exception.class)
	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR) // 500
	public ErrorsPayload handleGenericEx(Exception ex) {
		// Nel caso di tutti gli altri errori, mandiamo un 500 (non svelando però i dettagli di tale problema)
		ex.printStackTrace(); // E' però importante non nascondere neanche a noi stessi la causa dell'errore
		// quindi un qualcosa tipo un stack trace ci può aiutare nella risoluzione del bug
		return new ErrorsPayload("C'è stato un errore lato server, giuro che lo risolveremo presto!", LocalDateTime.now());
	}
}
