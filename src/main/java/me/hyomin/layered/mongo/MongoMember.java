package me.hyomin.layered.mongo;


import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "members")
@Getter
@NoArgsConstructor
public class MongoMember {

    // 💡 요청하신 조건: 자바 코드에서 @Id 필드를 아예 제외했습니다!
    // 몽고디비 데이터베이스 자체는 이 상태로 저장해도 내부적으로 _id를 알아서 만들어내므로 에러가 나지 않습니다.

     // 💡 몽고디비의 _id와 매핑되는 그릇을 선언합니다.
    private String id;

    private String name;

    public MongoMember(String name) {
        this.name = name;
    }

    public void changeName(String name) {
        this.name = name;
    }
}
