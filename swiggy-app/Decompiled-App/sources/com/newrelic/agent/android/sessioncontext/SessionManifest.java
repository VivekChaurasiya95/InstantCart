package com.newrelic.agent.android.sessioncontext;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.com.google.gson.JsonElement;
import com.newrelic.com.google.gson.JsonObject;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class SessionManifest {
    public static final int CURRENT_SCHEMA_VERSION = 1;
    static final String KEY_ATTRIBUTES = "attributes";
    static final String KEY_EXIT_REASON = "exitReason";
    static final String KEY_IS_FIRST_CHUNK = "isFirstChunk";
    static final String KEY_LAST_UPDATE_MS = "lastUpdateMs";
    static final String KEY_REACHED_FULL_MODE = "reachedFullMode";
    static final String KEY_REAL_AGENT_ID = "realAgentId";
    static final String KEY_SCHEMA_VERSION = "schemaVersion";
    static final String KEY_SESSION_ID = "sessionId";
    static final String KEY_SESSION_START_MS = "sessionStartMs";
    private final Set<AnalyticsAttribute> attributes;
    private final Integer exitReason;
    private final Boolean isFirstChunk;
    private final long lastUpdateMs;
    private final Boolean reachedFullMode;
    private final int realAgentId;
    private final int schemaVersion;
    private final String sessionId;
    private final long sessionStartMs;

    public SessionManifest(int i2, String str, int i3, long j2, long j3, Set<AnalyticsAttribute> set, Boolean bool, Boolean bool2, Integer num) {
        this.schemaVersion = i2;
        this.sessionId = str == null ? "" : str;
        this.realAgentId = i3;
        this.sessionStartMs = j2;
        this.lastUpdateMs = j3;
        this.attributes = set == null ? new HashSet() : new HashSet(set);
        this.reachedFullMode = bool;
        this.isFirstChunk = bool2;
        this.exitReason = num;
    }

    public static SessionManifest fromJson(JsonObject jsonObject) {
        if (jsonObject == null) {
            return new SessionManifest(1, "", 0, 0L, 0L, new HashSet());
        }
        return new SessionManifest(jsonObject.has(KEY_SCHEMA_VERSION) ? jsonObject.get(KEY_SCHEMA_VERSION).getAsInt() : 1, jsonObject.has("sessionId") ? jsonObject.get("sessionId").getAsString() : "", jsonObject.has(KEY_REAL_AGENT_ID) ? jsonObject.get(KEY_REAL_AGENT_ID).getAsInt() : 0, jsonObject.has(KEY_SESSION_START_MS) ? jsonObject.get(KEY_SESSION_START_MS).getAsLong() : 0L, jsonObject.has(KEY_LAST_UPDATE_MS) ? jsonObject.get(KEY_LAST_UPDATE_MS).getAsLong() : 0L, (jsonObject.has("attributes") && jsonObject.get("attributes").isJsonObject()) ? AnalyticsAttribute.newFromJson(jsonObject.getAsJsonObject("attributes")) : new HashSet(), jsonObject.has(KEY_REACHED_FULL_MODE) ? Boolean.valueOf(jsonObject.get(KEY_REACHED_FULL_MODE).getAsBoolean()) : null, jsonObject.has("isFirstChunk") ? Boolean.valueOf(jsonObject.get("isFirstChunk").getAsBoolean()) : null, jsonObject.has(KEY_EXIT_REASON) ? Integer.valueOf(jsonObject.get(KEY_EXIT_REASON).getAsInt()) : null);
    }

    public Set<AnalyticsAttribute> getAttributes() {
        return Collections.unmodifiableSet(this.attributes);
    }

    public Integer getExitReason() {
        return this.exitReason;
    }

    public Boolean getIsFirstChunk() {
        return this.isFirstChunk;
    }

    public long getLastUpdateMs() {
        return this.lastUpdateMs;
    }

    public Boolean getReachedFullMode() {
        return this.reachedFullMode;
    }

    public int getRealAgentId() {
        return this.realAgentId;
    }

    public int getSchemaVersion() {
        return this.schemaVersion;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public long getSessionStartMs() {
        return this.sessionStartMs;
    }

    public boolean isValid() {
        String str = this.sessionId;
        return (str == null || str.isEmpty()) ? false : true;
    }

    public JsonObject toJson() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(KEY_SCHEMA_VERSION, Integer.valueOf(this.schemaVersion));
        jsonObject.addProperty("sessionId", this.sessionId);
        jsonObject.addProperty(KEY_REAL_AGENT_ID, Integer.valueOf(this.realAgentId));
        jsonObject.addProperty(KEY_SESSION_START_MS, Long.valueOf(this.sessionStartMs));
        jsonObject.addProperty(KEY_LAST_UPDATE_MS, Long.valueOf(this.lastUpdateMs));
        JsonObject jsonObject2 = new JsonObject();
        for (AnalyticsAttribute analyticsAttribute : this.attributes) {
            JsonElement jsonElementAsJsonElement = analyticsAttribute.asJsonElement();
            if (jsonElementAsJsonElement != null) {
                jsonObject2.add(analyticsAttribute.getName(), jsonElementAsJsonElement);
            }
        }
        jsonObject.add("attributes", jsonObject2);
        Boolean bool = this.reachedFullMode;
        if (bool != null) {
            jsonObject.addProperty(KEY_REACHED_FULL_MODE, bool);
        }
        Boolean bool2 = this.isFirstChunk;
        if (bool2 != null) {
            jsonObject.addProperty("isFirstChunk", bool2);
        }
        Integer num = this.exitReason;
        if (num != null) {
            jsonObject.addProperty(KEY_EXIT_REASON, num);
        }
        return jsonObject;
    }

    public SessionManifest(int i2, String str, int i3, long j2, long j3, Set<AnalyticsAttribute> set) {
        this(i2, str, i3, j2, j3, set, null, null, null);
    }

    public SessionManifest(String str, int i2, long j2, long j3, Set<AnalyticsAttribute> set) {
        this(1, str, i2, j2, j3, set, null, null, null);
    }
}
