package com.pratiknidhi.repository;

import com.pratiknidhi.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import com.pratiknidhi.entity.Member;

public interface MemberRepository extends JpaRepository<Member, Integer> {
}
