package com.mtd.gaming_app.repository;
import com.mtd.gaming_app.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
public interface MemberRepository extends JpaRepository<Member, Long> {}
