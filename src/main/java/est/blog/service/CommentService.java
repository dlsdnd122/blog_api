package est.blog.service;

import est.blog.domain.Article;
import est.blog.domain.Comment;
import est.blog.dto.AddCommentRequest;
import est.blog.repository.BlogRepository;
import est.blog.repository.CommentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CommentService {

    private final CommentRepository commentRepository;
    private final BlogRepository blogRepository;

    public CommentService(CommentRepository commentRepository, BlogRepository blogRepository) {
        this.commentRepository = commentRepository;
        this.blogRepository = blogRepository;
    }

    // 댓글 정보 생성
    public Comment save(AddCommentRequest request) {
        Article article = blogRepository.findById(request.getArticleId())
                .orElseThrow(() -> new IllegalArgumentException("게시글을 찾을 수 없습니다."));

        Comment comment = request.toEntity(article);
        comment.setArticle(article);

        return commentRepository.save(comment);
    }

    // 댓글 정보 전체 조회
    public List<Comment> findAll() {
        return commentRepository.findAll();
    }

    // 댓글 정보 조회
    public Comment findById(Long id) {
        Optional<Comment> optComment = commentRepository.findById(id);
        return optComment.orElseGet(Comment::new);
    }

    // 댓글 정보 삭제
    public void delete(Long id) {
        commentRepository.deleteById(id);
    }

    // 댓글 정보 수정
    @Transactional
    public Comment update(Long id, UpdateCommendRequest request) {
        Comment comment = commentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("not found " + id));
        comment.update(request.getBody());
        return comment;
    }
}
