package com.goodsroad.repo;

import com.goodsroad.domain.Trade;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TradeRepository extends JpaRepository<Trade, Long> { }
