package com.example.ddd.domain_driven_design.application.group;

import com.example.ddd.domain_driven_design.commands.group.AddMemberCommand;
import com.example.ddd.domain_driven_design.commands.group.CreateGroupCommand;

import java.util.UUID;

/**
 * @author Heshan Karunaratne
 */
public interface GroupApplicationService {

    UUID createGroup(CreateGroupCommand command);

    void addMember(AddMemberCommand command);
}