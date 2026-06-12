package me.hyomin.layered.h2;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "members")
@Getter
@NoArgsConstructor
public class H2Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // H2/MySQL의 Auto Increment 숫자 ID
    private Long id;

    private String name;

    public H2Member(String name) {
        this.name = name;
    }

    public void changeName(String name) {
        this.name = name;
    }
}
