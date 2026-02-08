package com.irfankara.repository;

import com.irfankara.model.RefreshToken;
import com.irfankara.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RefreshTokenRepository extends JpaRepository<RefreshToken,Long> {


    public Optional<RefreshToken> findByRefreshToken(String refreshToken);


}
