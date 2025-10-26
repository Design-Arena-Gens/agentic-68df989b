package com.canteen.repository;

import com.canteen.entity.SpecialOffer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;

public interface SpecialOfferRepository extends JpaRepository<SpecialOffer, Long> {
    List<SpecialOffer> findByActiveTrue();

    List<SpecialOffer> findByStartAtLessThanEqualAndEndAtGreaterThanEqual(Instant start, Instant end);
}
