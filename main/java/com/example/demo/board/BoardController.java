package com.example.demo.board;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
// Annotation도 Library
@RequestMapping("/board/*")
public class BoardController {
	
	@Autowired
	private BoardService boardService;
	
	@GetMapping("detail")
	public String detail(BoardDTO boardDTO, Model model) throws Exception {
		System.out.println("detail");
		
		boardDTO = boardService.detail(boardDTO);
		
		if (boardDTO == null) {
			model.addAttribute("msg", "글이 없음");
			model.addAttribute("path", "./list");
			
			return "commons/result";
		}
		
		model.addAttribute("detail", boardDTO);
		
		return "board/detail";
	}
	
	@GetMapping("list")
	public String list(Model model) throws Exception {
		System.out.println("list");
		
		List<BoardDTO> ar = boardService.list();
		model.addAttribute("list", ar);
		
		return "board/list";
//		mv.setViewName("jsp, url");
//		return mv;
	}
	
	// 글 쓰기
	@GetMapping("add")
	public String add(Model model) {
		System.out.println("add");
		
		model.addAttribute("kind", "Add");
		
		return "board/board_form";
	}
	
	@PostMapping("add")
	public String add(BoardDTO boardDTO, Model model) throws Exception {
		System.out.println("title : " + boardDTO.getTitle() + ", contents : " + boardDTO.getContents());
		
		int result = boardService.add(boardDTO);
		
		String message = "글 등록 실패";
		if (result > 0) {
			message = "글 등록 성공";
		}
		
		model.addAttribute("msg", message);
		model.addAttribute("path", "./list"); 
		// 웹브라우저의 url 기준으로 작성해야 함(client가 /board/add로 요청을 보냈으니까 board 폴더 내의 add 파일을 가져오는 것이고(현재 위치 : board 폴더), 이 함수에서 forward를 시켰으니까 client가 요청한 주소는 여전히 /board/add로 유지됨 따라서 상대경로를 작성할 때 /board로 유지됨)
		
		// return "board/list"; // list에 담긴 자료가 없음, redirection을 사용해야 함
		// return "redirect:list"; // 상대 경로
		return "commons/result";
	}
	
	@PostMapping("delete")
	public String delete(BoardDTO boardDTO, Model model) throws Exception {
		System.out.println("delete");
		
		int result = boardService.delete(boardDTO);
		
		String message = "글 삭제 실패";
		if (result > 0) {
			message = "글 삭제 성공";
		}
		
		model.addAttribute("msg", message);
		model.addAttribute("path", "./list");
		
		return "commons/result";
	}
	
	@GetMapping("update")
	public String update(BoardDTO boardDTO, Model model) throws Exception {
		System.out.println("update");
		
		boardDTO = boardService.detail(boardDTO);
		
		if (boardDTO == null) {
			model.addAttribute("msg", "글이 없음");
			model.addAttribute("path", "./list");
			
			return "commons/result";
		}
		
		model.addAttribute("detail", boardDTO);
		model.addAttribute("kind", "Update");
		
		return "board/board_form";
	}
	
	@PostMapping("update")
	public String updateProc(BoardDTO boardDTO, Model model) throws Exception {
		System.out.println("update process");
		
		int result = boardService.update(boardDTO);
		
		String message = "글 수정 실패";
		if (result > 0) {
			message = "글 수정 성공";
		}
		
		return "redirect:list";
	}
	
}
