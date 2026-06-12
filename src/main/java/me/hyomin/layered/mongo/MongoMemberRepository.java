package me.hyomin.layered.mongo;


import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

// 💡 ID 필드가 없으므로 Key 타입을 관례상 String으로 선언합니다.
@Repository
public interface MongoMemberRepository extends MongoRepository<MongoMember, String> {
    // 💡 이름으로 회원을 찾아오는 커스텀 메서드 선언
    Optional<MongoMember> findByName(String name);
}