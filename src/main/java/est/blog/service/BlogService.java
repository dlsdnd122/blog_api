package est.blog.service;

import est.blog.domain.Article;
import est.blog.domain.Comment;
import est.blog.dto.AddArticleRequest;
import est.blog.dto.ArticleCommentResponse;
import est.blog.repository.BlogRepository;
import est.blog.repository.CommentRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
@RequiredArgsConstructor
public class BlogService {

    private final BlogRepository blogRepository;
    private final CommentRepository commentRepository;

    public Article save(AddArticleRequest request) {
        return blogRepository.save(request.toEntity());
    }

    public List<Article> findAll() {
        return blogRepository.findAll();
    }

    public Article findById(Long id) {
        Optional<Article> optArticle = blogRepository.findById(id);
        return optArticle.orElseGet(Article::new);
    }

    public void delete(Long id) {
        blogRepository.deleteById(id);
    }

    public void deleteAll() {
        blogRepository.deleteAll();
    }


    @Transactional
    public Article update(Long id, UpdateArticleRequest request) {
        Article article = blogRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("not found " + id));    // 500 error
        article.update(request.getTitle(), request.getContent());
        return article;
        // return blogREpository.save(article);
    }

    // 게시글 + 댓글 리스트 조회
    public ArticleCommentResponse getArticleWithComments(Long articleId) {
        Article article = blogRepository.findById(articleId)
                .orElseThrow(() -> new IllegalArgumentException("not found " + articleId));


        List<Comment> comments = commentRepository.findAll()
                .stream()
                .filter(c -> c.getArticle().getId().equals(articleId))
                .toList();

        return new ArticleCommentResponse(article, comments);
    }
}
