package me.hyomin.layered;


import lombok.RequiredArgsConstructor;
import me.hyomin.layered.h2.H2Member;
import me.hyomin.layered.h2.H2MemberRepository;
import me.hyomin.layered.mongo.MongoMember;
import me.hyomin.layered.mongo.MongoMemberRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class MemberService {

    // 1. [기존 H2 상태] - 주석을 풀고 테스트해 보세요.
    //private final H2MemberRepository h2MemberRepository;

    // 2. [변경 Mongo 상태] - DB를 바꿀 때 이 주석을 풀면 아래 비즈니스 로직들이 전부 터집니다.
     private final MongoMemberRepository mongoMemberRepository;

    /**
     * 회원 가입 로직
     */
    //@Transactional // 💥 문제점 1: 이 어노테이션은 오직 RDB용 트랜잭션 매니저에 결합되어 있어 NoSQL인 몽고디비에서는 에러가 나거나 먹히지 않습니다.
    public void joinMember(String name) {
        // [H2 전용 코드]
        /*H2Member member = new H2Member(name);
        h2MemberRepository.save(member);
        System.out.println("🟢 [H2] 저장 성공! 회원 번호: " + member.getId());*/

        // 💥 문제점 2: 만약 몽고디비로 바꾸려고 아래 주석을 풀면?
        MongoMember mongoMember = new MongoMember(name);
        mongoMemberRepository.save(mongoMember);

        // 💥 대형 컴파일 에러 발생!!
        // 몽고디비 자체는 ID 없이 저장을 잘 해주지만, 정작 '자바 코드' 레벨인 이 서비스 레이어에서
        // 저장된 회원의 식별자(ID)를 가져올 수 있는 방법(mongoMember.getId())이 아예 없어서 비즈니스 연속성이 깨집니다.
        //System.out.println("🍃 [Mongo] 저장 성공! 근데 ID가 없어서 자바에선 조회가 안 되네? " + mongoMember.getId());
    }

    /**
     * 회원 이름 변경 로직
     */
    //@Transactional
    public void updateMemberName(String name, String newName) { // 💥 문제점 3: H2는 ID가 Long이지만, 몽고디비는 기본이 String이라 매개변수 타입부터 깨집니다.

        // [H2 전용 코드]
       /* H2Member member = h2MemberRepository.findByName(name)
                .orElseThrow(() -> new IllegalArgumentException("회원이 없습니다."));
        member.changeName(newName);

        // 💡 [H2/JPA의 특권] 더티 체킹 덕분에 레포지토리의 save()를 호출하지 않아도 자동으로 DB에 반영됩니다.
        System.out.println("🟢 [H2] JPA 변경 감지로 이름 수정 완료!");*/

        // 💥 문제점 4: 몽고디비로 바꾸면?
        // Spring Data MongoDB는 JPA 같은 자동 영속성 변경 감지(더티 체킹)를 기본 지원하지 않습니다!
        // 따라서 아래처럼 강제로 레포지토리를 다시 호출해 주는 구조 수정을 '서비스 레이어 내부'에서 직접 수동으로 고쳐야 합니다.
        MongoMember mongoMember = mongoMemberRepository.findByName(name).orElseThrow();
        mongoMember.changeName(newName);
        mongoMemberRepository.save(mongoMember); // 💥 이 라인을 서비스 코드에 개발자가 수동으로 타이핑해서 추가해야 함!
    }
}
