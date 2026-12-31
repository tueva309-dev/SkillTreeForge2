package com.example.skilltree;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public final class SkillProgress {
    private static final Set<String> UNLOCKED = new HashSet<>();
    private SkillProgress() {}

    public static synchronized boolean has(String id) { return UNLOCKED.contains(id); }
    public static synchronized void replace(String encoded) {
        UNLOCKED.clear();
        if (encoded == null || encoded.isBlank()) return;
        for (String id : encoded.split(",")) {
            if (Skill.byId(id).isPresent()) UNLOCKED.add(id);
        }
    }
    public static synchronized Set<String> snapshot() {
        return Collections.unmodifiableSet(new HashSet<>(UNLOCKED));
    }
}
