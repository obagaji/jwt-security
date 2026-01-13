package com.obagaji.jwt.security.models;

import java.util.Set;

public record ParentRecord(String parentUsername, String parentName,
                           Address parentAddress, Set<Child> parentChild,
                           User userTable) {
}
