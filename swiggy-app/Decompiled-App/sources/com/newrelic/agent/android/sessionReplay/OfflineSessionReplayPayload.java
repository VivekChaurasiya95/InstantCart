package com.newrelic.agent.android.sessionReplay;

import com.newrelic.agent.android.Agent;
import com.newrelic.agent.android.util.Constants;
import com.newrelic.com.google.gson.JsonElement;
import com.newrelic.com.google.gson.JsonObject;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class OfflineSessionReplayPayload {
    private final Map<String, String> attributes;
    private final byte[] body;
    private final long capturedAt;
    private final long urlTimestamp;
    private final String uuid;

    public OfflineSessionReplayPayload(String str, long j2, long j3, Map<String, String> map, byte[] bArr) {
        this.uuid = str;
        this.capturedAt = j2;
        this.urlTimestamp = j3;
        this.attributes = map != null ? new LinkedHashMap(map) : new LinkedHashMap();
        this.body = bArr == null ? new byte[0] : bArr;
    }

    public static OfflineSessionReplayPayload fromJsonObject(JsonObject jsonObject) {
        if (jsonObject == null) {
            com.google.gson.internal.c.t("null JsonObject");
            return null;
        }
        String asString = jsonObject.has("uuid") ? jsonObject.get("uuid").getAsString() : null;
        long asLong = jsonObject.has(Constants.SessionReplay.OFFLINE_KEY_CAPTURED_AT) ? jsonObject.get(Constants.SessionReplay.OFFLINE_KEY_CAPTURED_AT).getAsLong() : 0L;
        long asLong2 = jsonObject.has(Constants.SessionReplay.OFFLINE_KEY_URL_TIMESTAMP) ? jsonObject.get(Constants.SessionReplay.OFFLINE_KEY_URL_TIMESTAMP).getAsLong() : 0L;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (jsonObject.has(Constants.SessionReplay.OFFLINE_KEY_ATTRIBUTES)) {
            for (Map.Entry<String, JsonElement> entry : jsonObject.getAsJsonObject(Constants.SessionReplay.OFFLINE_KEY_ATTRIBUTES).entrySet()) {
                if (entry.getValue() != null && !entry.getValue().isJsonNull()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue().getAsString());
                }
            }
        }
        byte[] bArrDecode = new byte[0];
        if (jsonObject.has(Constants.SessionReplay.OFFLINE_KEY_BODY)) {
            bArrDecode = Agent.getDecoder().decode(jsonObject.get(Constants.SessionReplay.OFFLINE_KEY_BODY).getAsString());
        }
        return new OfflineSessionReplayPayload(asString, asLong, asLong2, linkedHashMap, bArrDecode);
    }

    public JsonObject asJsonObject() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("uuid", this.uuid);
        jsonObject.addProperty(Constants.SessionReplay.OFFLINE_KEY_CAPTURED_AT, Long.valueOf(this.capturedAt));
        jsonObject.addProperty(Constants.SessionReplay.OFFLINE_KEY_URL_TIMESTAMP, Long.valueOf(this.urlTimestamp));
        JsonObject jsonObject2 = new JsonObject();
        for (Map.Entry<String, String> entry : this.attributes.entrySet()) {
            if (entry.getValue() != null) {
                jsonObject2.addProperty(entry.getKey(), entry.getValue());
            }
        }
        jsonObject.add(Constants.SessionReplay.OFFLINE_KEY_ATTRIBUTES, jsonObject2);
        jsonObject.addProperty(Constants.SessionReplay.OFFLINE_KEY_BODY, Agent.getEncoder().encode(this.body));
        return jsonObject;
    }

    public Map<String, String> getAttributes() {
        return this.attributes;
    }

    public byte[] getBody() {
        return this.body;
    }

    public long getCapturedAt() {
        return this.capturedAt;
    }

    public long getUrlTimestamp() {
        return this.urlTimestamp;
    }

    public String getUuid() {
        return this.uuid;
    }

    public boolean isStale(long j2) {
        return System.currentTimeMillis() - this.capturedAt > j2;
    }
}
