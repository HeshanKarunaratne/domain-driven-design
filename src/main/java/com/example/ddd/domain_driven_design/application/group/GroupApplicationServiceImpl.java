package com.example.ddd.domain_driven_design.application.group;

import com.example.ddd.domain_driven_design.commands.group.AddMemberCommand;
import com.example.ddd.domain_driven_design.commands.group.CreateGroupCommand;
import com.example.ddd.domain_driven_design.domain.group.Group;
import com.example.ddd.domain_driven_design.domain.group.GroupName;
import com.example.ddd.domain_driven_design.interfaces.DomainEventPublisher;
import com.example.ddd.domain_driven_design.repository.GroupRepository;

import java.util.UUID;

/**
 * @author Heshan Karunaratne
 */
public class GroupApplicationServiceImpl implements GroupApplicationService {

    private final GroupRepository groupRepository;
    private final DomainEventPublisher eventPublisher;

    public GroupApplicationServiceImpl(GroupRepository groupRepository,
                                       DomainEventPublisher eventPublisher) {
        this.groupRepository = groupRepository;
        this.eventPublisher = eventPublisher;
    }

    @Override
    public UUID createGroup(CreateGroupCommand command) {

        Group group = new Group(
                UUID.randomUUID(),
                new GroupName(command.name())
        );

        groupRepository.save(group);

        eventPublisher.publish(group.getDomainEvents());
        group.clearEvents();

        return group.getId();
    }

    @Override
    public void addMember(AddMemberCommand command) {

        Group group = groupRepository.findById(command.groupId())
                .orElseThrow(() -> new IllegalArgumentException("Group not found"));

        group.addMember(command.personId());

        groupRepository.save(group);

        eventPublisher.publish(group.getDomainEvents());
        group.clearEvents();
    }
}
