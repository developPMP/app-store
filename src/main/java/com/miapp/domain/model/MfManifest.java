package com.miapp.domain.model;

import java.util.List;
import java.util.Map;

public class MfManifest {

    public Map<String, MfEntry> microfrontends;
    public Map<String, Boolean> featureFlags;
    public String version;

    public static class MfEntry {
        public String remoteEntry;
        public String exposedModule;
        public String displayName;
        public String routePath;
        public boolean enabled;
        public List<String> roles;
        public String icon;
        public int order;
    }
}
