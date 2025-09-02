package com.lld.splitwise.models.entity;

import com.lld.splitwise.common.enums.GroupType;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity(name = "groups")
@Builder(toBuilder = true)
public class Group extends BaseModel {
    private String name;
    @Enumerated(EnumType.STRING)
    private GroupType groupType;
    @ManyToOne
    private User created_by;
    @ManyToMany
    private List<User> users;
}
