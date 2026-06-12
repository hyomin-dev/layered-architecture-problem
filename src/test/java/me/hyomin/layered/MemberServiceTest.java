package me.hyomin.layered;

import me.hyomin.layered.h2.H2Member;
import me.hyomin.layered.h2.H2MemberRepository;
import me.hyomin.layered.mongo.MongoMember;
import me.hyomin.layered.mongo.MongoMemberRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class MemberServiceTest {

    @Autowired
    MemberService memberService;

    @Autowired
    H2MemberRepository h2MemberRepository;

    @Autowired
    MongoMemberRepository mongoMemberRepository;

    @Test
    @DisplayName("jpa 테스트")
    void testJPA(){
        memberService.joinMember("hyomin");

        H2Member member = h2MemberRepository.findByName("hyomin") .orElseThrow(() -> new IllegalArgumentException("회원이 없습니다."));

        memberService.updateMemberName(member.getName(),"hyomin-update");

    }

    @Test
    @DisplayName("mongodb 테스트")
    void testMongoDB(){
        memberService.joinMember("hyomin");

        MongoMember member = mongoMemberRepository.findByName("hyomin") .orElseThrow(() -> new IllegalArgumentException("회원이 없습니다."));

        memberService.updateMemberName(member.getName(),"hyomin-update");

    }

}