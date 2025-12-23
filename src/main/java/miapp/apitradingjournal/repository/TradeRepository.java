package miapp.apitradingjournal.repository;

import miapp.apitradingjournal.entity.Trade;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TradeRepository extends JpaRepository<Trade, Long> {
}
