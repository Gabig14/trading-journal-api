package miapp.apitradingjournal.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import miapp.apitradingjournal.entity.Enum.Market;
import miapp.apitradingjournal.entity.Enum.Side;
import miapp.apitradingjournal.entity.Enum.TradeStatus;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "trades",
            indexes = {
                @Index(name = "idx_trades_symbol", columnList = "symbol"),
                @Index(name = "idx_trades_closed_at", columnList = "closed_at"),
                @Index(name = "idx_trades_closed_at", columnList = "account_id")
            })
@Getter
@Setter
@NoArgsConstructor
public class Trade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "account_id", nullable = false,
                    foreignKey = @ForeignKey(name = "fk_trades_account"))
    private TradingAccount tradingAccount;


    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "strategy_id", nullable = false,
                    foreignKey = @ForeignKey(name = "fk_trades_strategy"))
    private Strategy strategy;

    @Column(nullable = false, length = 30)
    private String symbol;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Market market;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private Side side;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private TradeStatus tradeStatus = TradeStatus.OPEN;

    @Column(precision = 19, scale = 8)
    private BigDecimal entryPrice;

    @Column(precision = 19, scale = 8)
    private BigDecimal exitPrice;

    @Column(precision = 19, scale = 8)
    private BigDecimal size;

    @Column(precision = 19, scale = 4)
    private BigDecimal riskAmount;

    @Column(precision = 10, scale = 4)
    private BigDecimal resultAmount;

    @Column(precision = 10, scale = 4)
    private BigDecimal resultR;

    @Column(columnDefinition = "text")
    private  String notes;

    @Column(nullable = false, updatable = false)
    private Instant openedAt = Instant.now();

    @Column(name = "closed_at")
    private Instant closedAt;
}
