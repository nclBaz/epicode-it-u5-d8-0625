package riccardogulin.u5d8.services;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import riccardogulin.u5d8.entities.User;
import riccardogulin.u5d8.exceptions.BadRequestException;
import riccardogulin.u5d8.payloads.UserPayload;
import riccardogulin.u5d8.repositories.UsersRepository;

@Service
@Slf4j
public class UsersService {

	private final UsersRepository usersRepository;

	public UsersService(UsersRepository usersRepository) {
		this.usersRepository = usersRepository;
	}

	public User save(UserPayload body) {
		// 1. Verifichiamo che l'email ricevuta non sia già in uso
		if (this.usersRepository.existsByEmail(body.getEmail()))
			throw new BadRequestException("L'indirizzo email " + body.getEmail() + " è già in uso!");

		// 2. Salvo
		User newUser = new User(body.getName(), body.getSurname(), body.getEmail(), body.getPassword(), body.getDateOfBirth());
		User savedUser = this.usersRepository.save(newUser);

		// 3. Log
		log.info("L'utente con id " + savedUser.getUserId() + " è stato salvato correttamente!");

		// 4. Ritorno l'utente salvato
		return savedUser;

	}
}
