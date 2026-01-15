package com.company.responsemodifier.properties;

import com.company.responsemodifier.model.ModificationRule;
import org.springframework.boot.context.properties.ConfigurationProperties;
import java.util.List;

@ConfigurationProperties(prefix = "response.modifier")
public class ResponseModifierProperties {

    private boolean enabled = false;
    private List<ModificationRule> rules = List.of();

    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }

    public List<ModificationRule> getRules() { return rules; }
    public void setRules(List<ModificationRule> rules) { this.rules = rules; }
}

