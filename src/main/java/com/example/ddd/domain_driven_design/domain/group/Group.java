package com.example.ddd.domain_driven_design.domain.group;

import com.example.ddd.domain_driven_design.domain.common.AggregateRoot;
import com.example.ddd.domain_driven_design.events.group.GroupCreatedEvent;
import com.example.ddd.domain_driven_design.events.group.MemberAddedEvent;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/**
 * @author Heshan Karunaratne
 */
public class Group extends AggregateRoot<UUID> {

    private GroupName name;
    private Set<UUID> members = new HashSet<>();

    public Group(UUID id, GroupName name) {
        this.id = id;
        this.name = name;

        registerEvent(new GroupCreatedEvent(id));
    }

    public void addMember(UUID personId) {
        members.add(personId);
        registerEvent(new MemberAddedEvent(this.id, personId));
    }
}