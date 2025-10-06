package com.kumkum.secureatm.Repository;

import com.kumkum.secureatm.Entity.Card;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CardRepository extends JpaRepository<Card, String> {
}
