package est.blog.repository;

import est.blog.domain.Article;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BlogRepository  extends JpaRepository<Article, Long> {
}
