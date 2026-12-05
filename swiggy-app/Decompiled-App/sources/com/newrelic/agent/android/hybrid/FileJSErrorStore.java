package com.newrelic.agent.android.hybrid;

import android.content.Context;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.payload.AbstractFileStore;
import com.newrelic.com.google.gson.Gson;
import com.newrelic.com.google.gson.JsonObject;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlinx.io.a;

/* JADX INFO: loaded from: classes.dex */
public class FileJSErrorStore extends AbstractFileStore<Map.Entry<String, String>> implements JSErrorStore {
    public static final String DIR_NAME = "nr_jserror_cache";

    public FileJSErrorStore(Context context, AgentConfiguration agentConfiguration) {
        super(context, DIR_NAME, resolveCap(agentConfiguration), MetricNames.SUPPORTABILITY_JS_ERROR_EVICTED, MetricNames.SUPPORTABILITY_JS_ERROR_CORRUPTED, "FileJSErrorStore");
    }

    private static int resolveCap(AgentConfiguration agentConfiguration) {
        int maxCachedJsErrorCount = agentConfiguration.getMaxCachedJsErrorCount();
        if (maxCachedJsErrorCount > 0) {
            return maxCachedJsErrorCount;
        }
        return Integer.MAX_VALUE;
    }

    @Override // com.newrelic.agent.android.hybrid.JSErrorStore
    public void clear() {
        clearInternal();
    }

    @Override // com.newrelic.agent.android.hybrid.JSErrorStore
    public int count() {
        return countInternal();
    }

    @Override // com.newrelic.agent.android.hybrid.JSErrorStore
    public void delete(String str) {
        deleteInternal(str);
    }

    @Override // com.newrelic.agent.android.payload.AbstractFileStore
    public Map.Entry<String, String> deserialize(String str, String str2) throws IOException {
        JsonObject jsonObject = (JsonObject) new Gson().fromJson(str2, JsonObject.class);
        if (jsonObject != null && jsonObject.has("id") && jsonObject.has("data")) {
            return new AbstractMap.SimpleImmutableEntry(jsonObject.get("id").getAsString(), jsonObject.get("data").getAsString());
        }
        a.B("missing id/data fields");
        return null;
    }

    @Override // com.newrelic.agent.android.hybrid.JSErrorStore
    public List<String> fetchAll() {
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, String>> it = fetchAllInternal().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue());
        }
        return arrayList;
    }

    @Override // com.newrelic.agent.android.hybrid.JSErrorStore
    public Map<String, String> fetchAllEntries() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : fetchAllInternal()) {
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        return linkedHashMap;
    }

    @Override // com.newrelic.agent.android.payload.AbstractFileStore
    public String serialize(Map.Entry<String, String> entry) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("id", entry.getKey());
        jsonObject.addProperty("data", entry.getValue());
        return jsonObject.toString();
    }

    @Override // com.newrelic.agent.android.hybrid.JSErrorStore
    public boolean store(String str, String str2) {
        if (str == null || str.isEmpty()) {
            AbstractFileStore.log.warn("FileJSErrorStore.store: id is null or empty");
            return false;
        }
        if (str2 != null && !str2.trim().isEmpty()) {
            return storeInternal(new AbstractMap.SimpleImmutableEntry(str, str2));
        }
        AbstractFileStore.log.warn("FileJSErrorStore.store: data is null or empty");
        return false;
    }

    @Override // com.newrelic.agent.android.payload.AbstractFileStore
    public String keyOf(Map.Entry<String, String> entry) {
        return entry.getKey();
    }
}
