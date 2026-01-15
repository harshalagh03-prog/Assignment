package com.company.responsemodifier.model;

import com.company.responsemodifier.enums.RuleType;

public record ModificationRule(
        RuleType type,
        String key,
        String value,
        String oldKey,
        String newKey
) {}

