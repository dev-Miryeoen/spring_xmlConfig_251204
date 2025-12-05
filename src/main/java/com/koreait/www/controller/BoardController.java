package com.koreait.www.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.koreait.www.domain.BoardVO;
import com.koreait.www.service.BoardService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RequestMapping("/board/*")
@RequiredArgsConstructor
@Slf4j
@Controller
public class BoardController {

	private final BoardService bsv;

	// return destPage와 비슷한 의미 => 내가 가야할 jsp의 위치
	// /WEB-INF/views/board/register.jsp
	// mapping 경로와 폴더/파일명의 경로가 같다면 생략가능 => void
//	@GetMapping("register")
//	public String register() {
//		return "/board/register";
//	}

	// mapping 경로와 폴더/파일명의 경로가 같다면 생략가능 => void
	@GetMapping("/register")
	public void register() {
	}

	@PostMapping("/insert")
	public String insert(BoardVO board) {
		log.info(">>> insert board > {}", board);
		int isOk = bsv.insert(board);
		log.info(">>> register > {}", isOk > 0 ? "OK" : "FAIL");
		return "redirect:/";
	}

	@GetMapping("/list")
	public String list(Model model) {
		// request.setAttribute => 데이터 전송 => Model 객체
		List<BoardVO> list = bsv.getList();
		model.addAttribute("list", list);
		return "/board/list";
	}

	@GetMapping({ "/detail", "/modify" })
	public void detail(Model model, @RequestParam("bno") int bno) {
		// 각자 본인의 주소대로 리턴
		BoardVO board = bsv.getDetail(bno);
		// redirectAttributes => redirect로 객체 보내야 할 때 사용
//		re.addAttribute(null, board);
		model.addAttribute("board", board);
	}
}
