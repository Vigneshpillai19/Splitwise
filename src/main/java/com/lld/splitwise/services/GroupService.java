package com.lld.splitwise.services;

import com.lld.splitwise.common.enums.GroupType;
import com.lld.splitwise.models.entity.Group;
import com.lld.splitwise.models.entity.User;
import com.lld.splitwise.repositories.GroupRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class GroupService {
    @Autowired
    private GroupRepository groupRepository;

    public void createGroup(
            String groupName, User creator, List<User> members, GroupType groupType) {
        final Group group = Group
                .builder()
                .name(groupName)
                .groupType(groupType)
                .users(members)
                .build();
    }

    public void getSettlementTransaction(UUID groupId) {

    }
}
