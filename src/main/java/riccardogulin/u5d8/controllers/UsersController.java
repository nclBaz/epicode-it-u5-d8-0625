package riccardogulin.u5d8.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import riccardogulin.u5d8.entities.User;
import riccardogulin.u5d8.payloads.UserPayload;
import riccardogulin.u5d8.services.UsersService;

@RestController
@RequestMapping("/users")
public class UsersController {

	private final UsersService usersService;

	public UsersController(UsersService usersService) {
		this.usersService = usersService;
	}

	// 1. POST http://localhost:3001/users (+ req.body)
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED) // 201
	public User saveUser(@RequestBody UserPayload body) {
		return this.usersService.save(body);
	}
}
