package sis.admin.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Table(name = "Time")
@NoArgsConstructor
@AllArgsConstructor
public class Time {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "classStart")
    private String classStart;

    @Column(name = "classEnd")
    private String classEnd;

    @Column(name = "timeInfo")
    private String timeInfo;
}
