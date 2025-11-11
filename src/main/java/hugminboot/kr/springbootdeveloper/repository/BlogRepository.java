package hugminboot.kr.springbootdeveloper.repository;

import hugminboot.kr.springbootdeveloper.domain.Article;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BlogRepository extends JpaRepository<Article, Long> {
}
