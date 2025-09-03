    package com.example.library_backend.Entity;

    import jakarta.persistence.*;
    import lombok.Getter;
    import lombok.Setter;

    import java.time.LocalDate;
    import java.util.LinkedHashSet;
    import java.util.Set;

    @Getter
    @Setter
    @Entity
    @Table(name = "members")
    public class Member {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "member_id", nullable = false)
        private Integer id;

        @Column(name = "member_name", nullable = false, length = Integer.MAX_VALUE)
        private String memberName;

        @Column(name = "member_email", nullable = false, length = Integer.MAX_VALUE)
        private String memberEmail;

        @Column(name = "membershipdate", nullable = false)
        private LocalDate membershipdate;

        @OneToMany(mappedBy = "member")
        private Set<Loan> loans = new LinkedHashSet<>();

    }