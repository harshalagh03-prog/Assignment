package com.company.responsemodifier.engine;

import com.company.responsemodifier.enums.RuleType;
import com.company.responsemodifier.model.ModificationRule;
import java.util.List;
import java.util.Map;

public class ResponseModificationEngine {

    private final List<ModificationRule> rules;

    public ResponseModificationEngine(List<ModificationRule> rules) {
        this.rules = rules;
    }

    public Map<String, Object> modify(Map<String, Object> body) {

        if (rules == null || rules.isEmpty()) return body;

        for (ModificationRule rule : rules) {

            if (rule.type() == RuleType.ADD) {
                body.put(rule.key(), rule.value());
            }

            if (rule.type() == RuleType.REMOVE) {
                body.remove(rule.key());
            }

            if (rule.type() == RuleType.RENAME) {
                Object val = body.remove(rule.oldKey());
                if (val != null) {
                    body.put(rule.newKey(), val);
                }
            }
        }
        return body;
    }
}
