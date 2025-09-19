package est.blog.controller;

import est.blog.domain.Article;
import est.blog.dto.AddArticleRequest;
import est.blog.dto.ArticleCommentResponse;
import est.blog.dto.ArticleResponse;
import est.blog.service.BlogService;
import est.blog.service.UpdateArticleRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // HTTP Response Body에 객체 데이터를 JSON 형식으로 반환하는 컨트롤러
@RequestMapping(value = "/api/articles")
public class BlogController {
    private BlogService blogService;

    public BlogController(BlogService blogService) {
        this.blogService = blogService;
    }

    // /api -> 이 경로는 프론트엔드와 통신하는 API용이라는 의미로 사용되곤 함
    // HTTP 요청이 'POST /api/articles' 경로일 대 해당 메소드로 매핑
    @PostMapping
    public ResponseEntity<Article> addArticle(@RequestBody AddArticleRequest request) {   // RequestBody로 요청 본문 값 매핑
        Article savedArticle = blogService.save(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedArticle);
    }

    @GetMapping
    public ResponseEntity<List<ArticleResponse>> findAllArticles() {
        List<ArticleResponse> list = blogService.findAll()
                .stream().map(article -> new ArticleResponse(article)) // Article → ArticleResponse
                .toList();
        return ResponseEntity.status(HttpStatus.OK)
                .body(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ArticleResponse> findArticleById(@PathVariable Long id) {
        Article article = blogService.findById(id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ArticleResponse(article));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<ArticleResponse> deleteArticle(@PathVariable Long id) {
        blogService.delete(id);

        return ResponseEntity.ok().build();
    }

    @DeleteMapping
    public ResponseEntity<ArticleResponse> deleteAllArticles() {
        blogService.deleteAll();
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Article> updateArticle(@PathVariable Long id, @RequestBody UpdateArticleRequest request) {
        Article updatedArticle = blogService.update(id, request);
        return ResponseEntity.status(HttpStatus.OK)
                .body(updatedArticle);
    }

    @GetMapping("/{articleId}/comments")
    public ResponseEntity<ArticleCommentResponse> getArticleWithComments(@PathVariable Long articleId) {
        ArticleCommentResponse response = blogService.getArticleWithComments(articleId);
        return ResponseEntity.ok(response);
    }
}
