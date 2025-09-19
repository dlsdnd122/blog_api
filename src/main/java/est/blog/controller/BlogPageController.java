package est.blog.controller;

import est.blog.domain.Article;
import est.blog.dto.ArticleCommentResponse;
import est.blog.dto.ArticleViewResponse;
import est.blog.service.BlogService;
import est.blog.service.CommentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class BlogPageController {
    private final CommentService commentService;
    private BlogService blogService;

    public BlogPageController(BlogService blogService, CommentService commentService) {
        this.blogService = blogService;
        this.commentService = commentService;
    }

    @GetMapping("/articles")
    public String getArticles(Model model) {
        List<ArticleViewResponse> articles = blogService.findAll()
                .stream()
                .map(ArticleViewResponse::new)
                .toList();
        model.addAttribute("articles", articles);   // model에 블로그 글 리스트 저장

        return "articlesList";  // articleList.html라는 뷰 조회
    }

    @GetMapping("/articles/{id}")
    public String showArticle(@PathVariable Long id, Model model) {
        ArticleCommentResponse articleComment = blogService.getArticleWithComments(id);
//        Article article = blogService.findById(articleComment.getArticleId());

        model.addAttribute("article", new ArticleViewResponse(
                blogService.findById(articleComment.getArticleId())
        ));
//        model.addAttribute("comments", articleComment.getComments());

//        System.out.println("Article ID: " + articleComment.getArticleId());
//        System.out.println("Comment count: " + articleComment.getComments().size());
//        for (CommentResponse c : articleComment.getComments()) {
//            System.out.println(c.getBody());
//        }


//        List<CommentResponse> comments = articleComment.getComments()
//                        .stream()
//                        .map(c -> new CommentResponse((Comment) c))
//                        .toList();

//        model.addAttribute("article", new ArticleViewResponse(article));
//        model.addAttribute("comment", articleComment.getComments());
//        // 댓글 추가
//        List<Comment> comments = commentService.findAll();
//        model.addAttribute("comments", comments);

        return "article";
    }

    // id 키를 가진 queryParameter 값을 id변수에 매핑(id값이 없을 경우도 있음)
    @GetMapping("/new-article")
    public String newArticle(@RequestParam(required = false) Long id, Model model) {
        if (id == null) {
            model.addAttribute("article", new ArticleViewResponse());
        } else {
            Article article = blogService.findById(id);
            model.addAttribute("article", new ArticleViewResponse(article));
        }
        return "newArticle";
    }
}
