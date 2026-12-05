package com.newrelic.agent.android.payload;

import android.content.Context;
import android.util.Base64;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.com.google.gson.Gson;
import com.newrelic.com.google.gson.JsonObject;
import in.juspay.hypersdk.core.PaymentConstants;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class FilePayloadStore extends AbstractFileStore<Payload> implements PayloadStore<Payload> {
    static final String DIR_NAME = "nr_payload_cache";

    public FilePayloadStore(Context context, AgentConfiguration agentConfiguration) {
        super(context, DIR_NAME, resolveCap(agentConfiguration), MetricNames.SUPPORTABILITY_PAYLOAD_EVICTED, MetricNames.SUPPORTABILITY_PAYLOAD_CORRUPTED, "FilePayloadStore");
    }

    private static byte[] decodeStringToBytes(String str) {
        return Base64.decode(str, 0);
    }

    private static String encodeBytes(byte[] bArr) {
        return Base64.encodeToString(bArr, 2);
    }

    private static int resolveCap(AgentConfiguration agentConfiguration) {
        int maxCachedPayloadCount = agentConfiguration.getMaxCachedPayloadCount();
        if (maxCachedPayloadCount > 0) {
            return maxCachedPayloadCount;
        }
        return Integer.MAX_VALUE;
    }

    @Override // com.newrelic.agent.android.payload.PayloadStore
    public void clear() {
        clearInternal();
    }

    @Override // com.newrelic.agent.android.payload.PayloadStore
    public int count() {
        return countInternal();
    }

    @Override // com.newrelic.agent.android.payload.PayloadStore
    public void delete(Payload payload) {
        if (payload == null) {
            return;
        }
        deleteInternal(payload.getUuid());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.newrelic.agent.android.payload.AbstractFileStore
    public Payload deserialize(String str, String str2) throws IOException {
        JsonObject jsonObject = (JsonObject) new Gson().fromJson(str2, JsonObject.class);
        if (jsonObject == null || !jsonObject.has(PaymentConstants.PAYLOAD) || !jsonObject.has("encodedPayload")) {
            kotlinx.io.a.B("missing payload fields");
            return null;
        }
        JsonObject asJsonObject = jsonObject.getAsJsonObject(PaymentConstants.PAYLOAD);
        if (asJsonObject == null || !asJsonObject.has("uuid") || !asJsonObject.has("timestamp")) {
            kotlinx.io.a.B("invalid payload metadata");
            return null;
        }
        Payload payload = new Payload();
        payload.uuid = asJsonObject.get("uuid").getAsString();
        payload.timestamp = asJsonObject.get("timestamp").getAsLong();
        payload.putBytes(decodeStringToBytes(jsonObject.get("encodedPayload").getAsString()));
        return payload;
    }

    @Override // com.newrelic.agent.android.payload.PayloadStore
    public List<Payload> fetchAll() {
        return fetchAllInternal();
    }

    @Override // com.newrelic.agent.android.payload.AbstractFileStore
    public String serialize(Payload payload) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add(PaymentConstants.PAYLOAD, payload.asJsonObject());
        jsonObject.addProperty("encodedPayload", encodeBytes(payload.getBytes()));
        return jsonObject.toString();
    }

    @Override // com.newrelic.agent.android.payload.AbstractFileStore
    public String keyOf(Payload payload) {
        return payload.getUuid();
    }

    @Override // com.newrelic.agent.android.payload.PayloadStore
    public boolean store(Payload payload) {
        return storeInternal(payload);
    }
}
