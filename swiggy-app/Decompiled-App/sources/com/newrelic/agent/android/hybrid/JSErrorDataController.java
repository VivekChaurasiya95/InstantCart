package com.newrelic.agent.android.hybrid;

import com.newrelic.agent.android.Agent;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.FeatureFlag;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.analytics.AnalyticsControllerImpl;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import com.newrelic.agent.android.analytics.AnalyticsValidator;
import com.newrelic.agent.android.error.Error;
import com.newrelic.agent.android.harvest.ApplicationInformation;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.payload.PayloadController;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.newrelic.com.google.gson.Gson;
import com.newrelic.com.google.gson.GsonBuilder;
import com.newrelic.com.google.gson.JsonArray;
import com.newrelic.com.google.gson.JsonElement;
import com.newrelic.com.google.gson.JsonObject;
import com.newrelic.com.google.gson.JsonParser;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes.dex */
public class JSErrorDataController {
    private static volatile JSErrorDataController instance;
    private final AgentConfiguration agentConfiguration;
    private final JSErrorStore jsErrorStore;
    private final ReentrantReadWriteLock lock;
    private final AnalyticsValidator validator;
    private static final AgentLog log = AgentLogManager.getAgentLog();
    private static final Gson gson = new GsonBuilder().create();

    /* JADX INFO: loaded from: classes4.dex */
    public static final class HarvestSnapshot {
        public final String appVersion;
        public final String payloadJson;
        public final List<String> snapshotIds;

        public HarvestSnapshot(String str, List<String> list, String str2) {
            this.payloadJson = str;
            this.snapshotIds = Collections.unmodifiableList(list);
            this.appVersion = str2;
        }
    }

    private JSErrorDataController() {
        AgentConfiguration agentConfiguration = AgentConfiguration.getInstance();
        this.agentConfiguration = agentConfiguration;
        this.jsErrorStore = agentConfiguration.getJsErrorStore();
        this.lock = new ReentrantReadWriteLock();
        this.validator = new AnalyticsValidator();
    }

    private static String currentAppVersion() {
        try {
            ApplicationInformation applicationInformation = Agent.getApplicationInformation();
            if (applicationInformation == null) {
                return null;
            }
            return applicationInformation.getAppVersion();
        } catch (Exception unused) {
            return null;
        }
    }

    private static String extractAppVersion(String str) {
        JsonElement jsonElement;
        if (str != null && !str.isEmpty()) {
            try {
                JsonElement string = JsonParser.parseString(str);
                if (string.isJsonObject() && (jsonElement = string.getAsJsonObject().get(AnalyticsAttribute.APP_VERSION_AT_RECORD_ATTRIBUTE)) != null && !jsonElement.isJsonNull()) {
                    return jsonElement.getAsString();
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static JSErrorDataController getInstance() {
        if (instance == null) {
            synchronized (JSErrorDataController.class) {
                try {
                    if (instance == null) {
                        instance = new JSErrorDataController();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return instance;
    }

    public static void reset() {
        synchronized (JSErrorDataController.class) {
            instance = null;
        }
    }

    public String buildErrorEnvelope(List<String> list, String str) {
        JsonObject asJsonObject;
        if (AnalyticsControllerImpl.getInstance() == null) {
            log.error("JSError: AnalyticsController is not initialized");
            return null;
        }
        Error error = new Error((Set<AnalyticsAttribute>) null, (HashMap<String, Object>) new HashMap());
        JsonArray jsonArray = new JsonArray();
        for (String str2 : list) {
            if (str2 != null && !str2.trim().isEmpty()) {
                try {
                    JsonElement string = JsonParser.parseString(str2);
                    if (string.isJsonObject()) {
                        string.getAsJsonObject().remove(AnalyticsAttribute.APP_VERSION_AT_RECORD_ATTRIBUTE);
                    }
                    jsonArray.add(string);
                } catch (Exception e2) {
                    log.warn("JSError: Failed to parse stored event JSON: " + e2.getMessage());
                }
            }
        }
        JsonObject jsonObjectAsJsonObject = error.asJsonObject();
        jsonObjectAsJsonObject.add(Error.ANALYTICS_EVENTS_KEY, jsonArray);
        if (str != null && !str.isEmpty() && (asJsonObject = jsonObjectAsJsonObject.getAsJsonObject("appInfo")) != null) {
            asJsonObject.add("appVersion", SafeJsonPrimitive.factory(str));
        }
        return jsonObjectAsJsonObject.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock] */
    public void clearStoredErrors() {
        this.lock.writeLock().lock();
        try {
            try {
                JSErrorStore jSErrorStore = this.jsErrorStore;
                if (jSErrorStore == null) {
                    log.warn("JSErrorStore is not initialized");
                } else {
                    jSErrorStore.clear();
                    log.info("JSError: Cleared all stored errors");
                }
            } catch (Exception e2) {
                log.error("Failed to clear stored JS errors: " + e2.getMessage());
            }
        } finally {
            this.lock.writeLock().unlock();
        }
    }

    public void deleteErrors(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.lock.writeLock().lock();
        try {
            try {
                if (this.jsErrorStore == null) {
                    log.warn("JSErrorStore is not initialized");
                    this.lock.writeLock().unlock();
                    return;
                }
                for (String str : list) {
                    try {
                        this.jsErrorStore.delete(str);
                    } catch (Exception e2) {
                        log.warn("JSError: Failed to delete error ID " + str + ComposeSessionReplayConstants.Formats.COLON_SPACE + e2.getMessage());
                    }
                }
                log.info("JSError: Deleted " + list.size() + " sent errors");
                this.lock.writeLock().unlock();
            } catch (Exception e3) {
                log.error("Failed to delete sent JS errors: " + e3.getMessage());
            }
        } catch (Throwable th) {
            this.lock.writeLock().unlock();
            throw th;
        }
    }

    public int getStoredErrorCount() {
        JSErrorStore jSErrorStore = this.jsErrorStore;
        if (jSErrorStore == null) {
            return 0;
        }
        return jSErrorStore.count();
    }

    public List<HarvestSnapshot> getStoredJSErrorData() {
        List<HarvestSnapshot> list;
        if (this.jsErrorStore == null) {
            log.warn("JSErrorStore is not initialized");
            return Collections.EMPTY_LIST;
        }
        this.lock.readLock().lock();
        try {
            try {
                Map<String, String> mapFetchAllEntries = this.jsErrorStore.fetchAllEntries();
                if (mapFetchAllEntries == null || mapFetchAllEntries.isEmpty()) {
                    log.debug("No JS errors found in store");
                    list = Collections.EMPTY_LIST;
                    this.lock.readLock().unlock();
                    return list;
                }
                this.lock.readLock().unlock();
                String strCurrentAppVersion = currentAppVersion();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry<String, String> entry : mapFetchAllEntries.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    String strExtractAppVersion = extractAppVersion(value);
                    if (strExtractAppVersion == null || strExtractAppVersion.isEmpty()) {
                        strExtractAppVersion = strCurrentAppVersion == null ? "" : strCurrentAppVersion;
                    }
                    List arrayList = (List) linkedHashMap.get(strExtractAppVersion);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        linkedHashMap.put(strExtractAppVersion, arrayList);
                        linkedHashMap2.put(strExtractAppVersion, new ArrayList());
                    }
                    arrayList.add(value);
                    ((List) linkedHashMap2.get(strExtractAppVersion)).add(key);
                }
                ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    String str = (String) entry2.getKey();
                    String str2 = str.isEmpty() ? null : str;
                    String strBuildErrorEnvelope = buildErrorEnvelope((List) entry2.getValue(), str2);
                    if (strBuildErrorEnvelope != null) {
                        arrayList2.add(new HarvestSnapshot(strBuildErrorEnvelope, (List) linkedHashMap2.get(str), str2));
                    }
                }
                return arrayList2;
            } catch (Exception e2) {
                log.error("Failed to retrieve stored JS error data: " + e2.getMessage());
                list = Collections.EMPTY_LIST;
            }
        } catch (Throwable th) {
            this.lock.readLock().unlock();
            throw th;
        }
    }

    public boolean sendJSErrorData(String str, String str2, String str3, boolean z, Map<String, Object> map) {
        try {
            if (!FeatureFlag.featureEnabled(FeatureFlag.JSError)) {
                log.debug("JSError: feature disabled, dropping error");
                return false;
            }
            if (str == null || str.trim().isEmpty()) {
                log.warn("JSError: error name cannot be null or empty");
                return false;
            }
            if (str2 == null) {
                str2 = "";
            }
            if (str3 == null) {
                str3 = "";
            }
            HashMap map2 = new HashMap();
            if (map != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null && !this.validator.isReservedAttributeName(key)) {
                        map2.put(key, entry.getValue());
                    }
                }
            }
            final String string = UUID.randomUUID().toString();
            map2.put(AnalyticsAttribute.JSERROR_ERRORID, string);
            map2.put("threads", str3);
            map2.put(AnalyticsAttribute.JSERROR_ISFATAL, Boolean.valueOf(z));
            map2.put(AnalyticsAttribute.JSERROR_ERRORNAME, str);
            map2.put("errorMessage", str2);
            map2.put("timestamp", Long.valueOf(System.currentTimeMillis()));
            map2.put(AnalyticsAttribute.EVENT_TYPE_ATTRIBUTE, AnalyticsEvent.EVENT_TYPE_MOBILE_JSERROR);
            final JsonObject jsonObject = new JsonObject();
            for (Map.Entry entry2 : map2.entrySet()) {
                jsonObject.add((String) entry2.getKey(), gson.toJsonTree(entry2.getValue()));
            }
            String strCurrentAppVersion = currentAppVersion();
            if (strCurrentAppVersion != null && !strCurrentAppVersion.isEmpty()) {
                jsonObject.addProperty(AnalyticsAttribute.APP_VERSION_AT_RECORD_ATTRIBUTE, strCurrentAppVersion);
            }
            AnalyticsControllerImpl analyticsControllerImpl = AnalyticsControllerImpl.getInstance();
            if (analyticsControllerImpl != null) {
                for (AnalyticsAttribute analyticsAttribute : analyticsControllerImpl.getSessionAttributes()) {
                    if (!jsonObject.has(analyticsAttribute.getName())) {
                        jsonObject.add(analyticsAttribute.getName(), analyticsAttribute.asJsonElement());
                    }
                }
            }
            PayloadController.submitCallable(new Callable<Boolean>() { // from class: com.newrelic.agent.android.hybrid.JSErrorDataController.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public Boolean call() throws Exception {
                    Boolean bool;
                    if (JSErrorDataController.this.jsErrorStore == null) {
                        JSErrorDataController.log.error("JSErrorStore is not initialized");
                        return Boolean.FALSE;
                    }
                    JSErrorDataController.this.lock.writeLock().lock();
                    try {
                        if (JSErrorDataController.this.jsErrorStore.store(string, jsonObject.toString())) {
                            JSErrorDataController.log.debug("JSError stored successfully with ID: " + string);
                            bool = Boolean.TRUE;
                        } else {
                            JSErrorDataController.log.error("Failed to store JSError with ID: " + string);
                            bool = Boolean.FALSE;
                        }
                        return bool;
                    } finally {
                        JSErrorDataController.this.lock.writeLock().unlock();
                    }
                }
            });
            return true;
        } catch (Exception e2) {
            log.error("JSError: Failed to send error data - " + e2.getClass().getSimpleName() + ComposeSessionReplayConstants.Formats.COLON_SPACE + e2.getMessage());
            return false;
        }
    }
}
