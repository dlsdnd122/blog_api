package est.blog.dto;

import est.blog.domain.Article;
import est.blog.domain.Comment;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@AllArgsConstructor
@Setter
public class AddCommentRequest {
    private String body;
    private Long articleId;

    public Comment toEntity(Article article) {
        return Comment.builder()
                .body(body)
                .article(article)
                .build();
    }
}
