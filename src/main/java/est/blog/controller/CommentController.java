package est.blog.controller;

import est.blog.domain.Comment;
import est.blog.dto.AddCommentRequest;
import est.blog.dto.CommentResponse;
import est.blog.repository.CommentRepository;
import est.blog.service.CommentService;
import est.blog.service.UpdateCommendRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class CommentController {

    private final CommentRepository commentRepository;
    private final CommentService commentService;

    @PostMapping("/api/articles/{articleId}/comments")
    public ResponseEntity<Comment> addComment(
            @PathVariable Long articleId,
            @RequestBody AddCommentRequest request) {

        request.setArticleId(articleId);
        Comment savedComment = commentService.save(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedComment);
    }

//    // 댓글 전체 조회
//    @GetMapping("/api/articles/{articleId}/comments")
//    public ResponseEntity<List<CommentResponse>> findAllCommnets(@PathVariable Long articleId) {
//        List<CommentResponse> list = commentService.findAll()
//                .stream().map(comment -> new CommentResponse(comment))
//                .toList();
//        return ResponseEntity.status(HttpStatus.OK)
//                .body(list);
//    }

    // 댓글 아이디별 조회
    @GetMapping("/api/comments/{commentId}")
    public ResponseEntity<CommentResponse> findCommentById(@PathVariable Long commentId) {
        Comment comment = commentService.findById(commentId);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new CommentResponse(comment));
    }

    // 댓글 삭제
    @DeleteMapping("/api/comments/{commentId}")
    public ResponseEntity<CommentResponse> deleteCommentById(@PathVariable Long commentId) {
        commentService.delete(commentId);

        return ResponseEntity.ok().build();
    }

    // 댓글 수정
    @PutMapping("/api/comments/{commentId}")
    public ResponseEntity<Comment> updateComment(@PathVariable Long commentId, @RequestBody UpdateCommendRequest request) {
        Comment updateComment = commentService.update(commentId, request);
        return ResponseEntity.status(HttpStatus.OK)
                .body(updateComment);
    }


}
