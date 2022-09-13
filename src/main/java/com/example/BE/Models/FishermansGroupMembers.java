package com.example.BE.Models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "be_fishermansGroupMembers")
public class FishermansGroupMembers {
    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "groupMembers_id")
    private UUID groupMembersId;
    private String groupMembersFirstname;
    private String groupMembersMiddlename;
    private String groupMembersLastname;
    private String gender;
    private String groupMembersPosition;
    private String groupMembersZMAnumber;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "fishermansGroup_id",referencedColumnName = "fishermansGroup_id")
    private FishermansGroup fishermansGroup;
}
