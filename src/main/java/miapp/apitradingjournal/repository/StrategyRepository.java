package miapp.apitradingjournal.repository;

import miapp.apitradingjournal.entity.Strategy;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StrategyRepository extends JpaRepository<Strategy, Long> {
    List<Strategy> findByUserId(Long userId);
}
