package com.example.demo.user;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/user/*")
public class UserController {
	
	@Autowired
	private UserService userService;
	
	@GetMapping("register")
	public void register() {
		System.out.println("register");
		
		// return "user/register";
	}
	
	@PostMapping("register")
	public void register(UserDTO userDTO) throws Exception {
		System.out.println("register process");
		
		userService.register(userDTO);
		
		// return "user/register";
	}
	
	// @RequestMapping(value = "login", method = RequestMethod.GET)
	@GetMapping("login")
	public String login() {
		System.out.println("login");
		
		return "user/login";
	}
	
	// @RequestMapping(value = "login", method = RequestMethod.POST)
	@PostMapping("login")
	public String login(UserDTO userDTO, Model model, HttpSession session) throws Exception {
	// public String login(@RequestParam("userId") int id, String pw) {
		System.out.println("login process");
		// System.out.println("id : " + id + ", pw : " + pw);
		
		// UserDTO userDTO = new UserDTO();
		// userDTO.setId(id);
		// userDTO.setPw(pw);
		
		// 파라미터 이름과 DTO의 setter 이름과 동일해야 동작함
		
		userDTO = userService.login(userDTO);
		
		if (userDTO == null) {
			model.addAttribute("msg", "로그인에 실패했습니다.");
			model.addAttribute("path", "../");
			
			return "commons/result";
		}
		
		session.setAttribute("user", userDTO);
		
		System.out.println("id : " + userDTO.getId() + ", pw : " + userDTO.getPw());
		
		return "redirect:/";
	}
	
	@GetMapping("logout")
	public String logout(HttpSession session) throws Exception {
		// session.setAttribute("user", null);
		// session.setMaxInactiveInterval(0);
		session.invalidate();
		
		return "redirect:/";
	}
	
	@GetMapping("list")
	public void list(Model model) throws Exception {
		System.out.println("list");
		
		List<UserDTO> userList = userService.list();
		model.addAttribute("userList", userList);
		
		// return "user/list";
	}

}
