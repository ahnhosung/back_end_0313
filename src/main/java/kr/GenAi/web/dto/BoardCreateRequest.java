package kr.GenAi.web.dto;

import org.springframework.web.multipart.MultipartFile;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class BoardCreateRequest {
	private String b_title;
	private String b_writer;
	private String b_content;
	
	// 사용자가 게시글을 작성했을 때 파일까지 다 받아서 처리해줄 수 있는 객체
	private MultipartFile b_file;
	
}
