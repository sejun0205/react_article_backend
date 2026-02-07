package org.example.react_article_back.controller;

import jakarta.servlet.http.HttpSession;
import org.apache.coyote.Response;
import org.example.react_article_back.dto.*;
import org.example.react_article_back.service.BoardService;
import org.example.react_article_back.service.CommentService;
import org.example.react_article_back.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ArticleController {
    @Autowired
    private UserService userService;
    @Autowired
    private BoardService boardService;
    @Autowired
    private CommentService commentService;

    // 회원가입
    @PostMapping("/signup")
    public ResponseEntity<?> userInsert(@RequestBody UserDto userDto){
    int result = userService.insertUser(userDto);

        return ResponseEntity.ok(result);
    }

    @PostMapping("/boardWrite")
    public ResponseEntity<?> boardInsert(@RequestBody BoardDto boardDto, HttpSession session){
        Object bno= session.getAttribute("LOGIN_USER_BNO");
        if(bno == null) {
            return  ResponseEntity.status(401).build();

        }
       boardDto.setUserBno((Integer) bno);
        int result = boardService.insertBoard(boardDto);

        return ResponseEntity.ok(result);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody RoginRequestDto roginRequestDto,
                                   HttpSession session){
        //1. 로그인 처리
        UserDto user = userService.login(roginRequestDto.getUserId(), roginRequestDto.getUserPwd());

        //2. 로그인 실패
        if(user == null){
            return ResponseEntity.status(401).body("아이디 또는 비밀번호가 일치하지 않습니다.");
        }
        //3. 로그인 성공 및 세션 저장
        session.setAttribute("LOGIN_USER_BNO", user.getUserBno());
        session.setAttribute("LOGIN_USER_ID", user.getUserId());



        //4. 응답
        return ResponseEntity.ok("로그인 성공");
    }

    //로그인 상태 조회 api
    @GetMapping("/session-user")
    public ResponseEntity<?> sessionUser(HttpSession session){
        Object userId = session.getAttribute("LOGIN_USER_ID");

        if(userId == null){
            return ResponseEntity.ok(""); // 로그인 아니면 빈값
        }
        return ResponseEntity.ok(userId.toString()); //로그인이면 아이디 문자열만
    }

    //로그아웃
    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpSession session){
        //session.removeAttribute("LOGIN_USER_BNO");
        //session.removeAttribute("LOGIN_USER_ID");
        session.invalidate(); //세션 제거
        return ResponseEntity.ok().build();
    }

    //전체 리스트 조회
    @GetMapping("/boards")
    public ResponseEntity<?> boardList(){
        List result = boardService.selectBoardList();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/boards/{boardBno}")
    public ResponseEntity<?> boardDetail(@PathVariable int boardBno){
        BoardDetailDto result = boardService.selectBoardDetail(boardBno);
        if(result == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(result);
    }

    @PutMapping("/boards/{boardBno}")
    public ResponseEntity<?> updateBoard(@PathVariable int boardBno, @RequestBody BoardUpdateRequestDto boardUpdateRequestDto,
                                         HttpSession session){
        //로그인 체크
        Object bnoObj = session.getAttribute("LOGIN_USER_BNO") ;
        if(bnoObj == null){
            return ResponseEntity.status(401).body("로그인이 필요합니다.");
        }
        int userBno = (Integer) bnoObj;

        //dto에 식별자 / 작성자 세팅(프론트x 서바 세팅)
        boardUpdateRequestDto.setBoardBno(boardBno);
        boardUpdateRequestDto.setUserBno(userBno);

        //업데이트
        int result = boardService.updateBoard(boardUpdateRequestDto);

        //결과 처리
        if(result == 1){
            return ResponseEntity.ok(result); //성공
        }

        //작성자 글이아니거나 글이 없는 경우
        return ResponseEntity.status(403).body("수정 권한이 없거나 게시글이 존재 하지 않습니다.");

    }

    @DeleteMapping("/boards/{boardBno}")
    public ResponseEntity<?> deleteBoard(@PathVariable int boardBno, HttpSession session){
        Object bnoObj = session.getAttribute("LOGIN_USER_BNO");
        if(bnoObj == null){
            return ResponseEntity.status(401).body("로그인이 필요합니다.");
        }

        int userBno = (Integer) bnoObj;

        int result = boardService.deleteBoard(boardBno,userBno);

        if(result ==1) return ResponseEntity.ok(result);

        return ResponseEntity.status(403).body("삭제권한이 없거나 게시글이 존재하지 않습니다.");
    }


    @PostMapping("/comments")
    public ResponseEntity<?> insertComment(@RequestBody CommentDto commentDto, HttpSession session){
        Object bnoObj = session.getAttribute("LOGIN_USER_BNO");
        if(bnoObj == null){
            return ResponseEntity.status(401).body("로그인이 필요합니다.");
        }

        commentDto.setUserBno((Integer) bnoObj);

        //간단 검증
       if(commentDto.getCommentContent() == null || commentDto.getCommentContent().isBlank()){
           return ResponseEntity.badRequest().body("댓글 내용을 입력하세요.");
       }

       int result = commentService.insertComment(commentDto);
       return ResponseEntity.ok(result);

    }

    @GetMapping("/boards/{boardBno}/comments")
    public ResponseEntity<?> commentList(@PathVariable int boardBno){
        List<CommentListDto> result = commentService.selectCommentsByBoard(boardBno);
        return ResponseEntity.ok(result);
    }

    @PutMapping("/comments/{commentBno}")
    public ResponseEntity<?> updateComment(@PathVariable int commentBno,
                                           @RequestBody CommentUpdateRequestDto commentUpdateRequestDto,
                                           HttpSession session){

        //로그인 체크
        Object bnoObj = session.getAttribute("LOGIN_USER_BNO");
        if(bnoObj == null){
            return ResponseEntity.status(401).body("로그인이 필요합니다.");
        }

        // 서버에서 식별자/작성자 세팅
        commentUpdateRequestDto.setCommentBno(commentBno);
        commentUpdateRequestDto.setUserBno((Integer) bnoObj);

        // 내용 검증
        if(commentUpdateRequestDto.getCommentContent()==null || commentUpdateRequestDto.getCommentContent().isBlank()){
            return ResponseEntity.badRequest().body("댓글 내용을 입력하세요.");
        }
        //수정 실행
        int result = commentService.updateComment(commentUpdateRequestDto);

        //결과
        if(result == 1){
            return ResponseEntity.ok(result);
        }
        return ResponseEntity.status(403).body("수정 권한이 없거나 댓글이 존재하지 않습니다.");
    }

    @DeleteMapping("/comments/{commentBno}")
    public ResponseEntity<?> deleteComment(@PathVariable int commentBno, HttpSession session){
        Object bnoObj = session.getAttribute("LOGIN_USER_BNO");
        if(bnoObj == null){
            return ResponseEntity.status(401).body("로그인이 필요합니다.");
        }

        int userBno = (Integer) bnoObj;
        int result = commentService.deleteComment(commentBno,userBno);

        if(result == 1){
            return ResponseEntity.ok(result); // 삭제 완료
        }
        return ResponseEntity.status(403).body("삭제권한이 없거나 댓글이 존재하지 않습니다.");
    }
}
