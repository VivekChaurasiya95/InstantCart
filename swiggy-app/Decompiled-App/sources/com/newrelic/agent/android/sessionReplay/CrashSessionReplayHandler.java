package com.newrelic.agent.android.sessionReplay;

import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.crash.Crash;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.payload.AbstractFileStore;
import com.newrelic.agent.android.util.Constants;
import com.newrelic.agent.android.util.Streams;
import com.newrelic.com.google.gson.Gson;
import com.newrelic.com.google.gson.JsonArray;
import com.newrelic.com.google.gson.JsonObject;
import com.newrelic.com.google.gson.JsonSyntaxException;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes.dex */
public class CrashSessionReplayHandler {
    private static final AgentLog log = AgentLogManager.getAgentLog();
    private final AgentConfiguration agentConfiguration;

    public CrashSessionReplayHandler(AgentConfiguration agentConfiguration) {
        this.agentConfiguration = agentConfiguration;
    }

    private Map<String, Object> buildSessionAttributes(Crash crash) {
        HashMap map = new HashMap();
        Set<AnalyticsAttribute> sessionAttributes = crash.getSessionAttributes();
        if (sessionAttributes != null) {
            for (AnalyticsAttribute analyticsAttribute : sessionAttributes) {
                if ("sessionId".equals(analyticsAttribute.getName())) {
                    map.put(analyticsAttribute.getName(), analyticsAttribute.getStringValue());
                }
            }
        }
        return map;
    }

    private void cleanupOldSessionReplayFiles() {
        for (File file : (Set) Streams.list(getSessionReplayDataStore()).filter(new b(this.agentConfiguration.getSessionID(), 1)).collect(Collectors.toSet())) {
            if (!file.delete()) {
                log.warn("Failed to delete old session replay file: " + file.getName());
            }
        }
    }

    private String extractSessionId(Crash crash) {
        Set<AnalyticsAttribute> sessionAttributes = crash.getSessionAttributes();
        if (sessionAttributes == null) {
            return null;
        }
        for (AnalyticsAttribute analyticsAttribute : sessionAttributes) {
            if ("sessionId".equals(analyticsAttribute.getName())) {
                return analyticsAttribute.getStringValue();
            }
        }
        return null;
    }

    private File getSessionReplayDataStore() {
        return new File(System.getProperty("java.io.tmpdir", "/tmp"), Constants.SessionReplay.SESSION_REPLAY_DATA_DIR).getAbsoluteFile();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$cleanupOldSessionReplayFiles$2(String str, File file) {
        return file.isFile() && !file.getName().contains(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$processSessionReplayFile$1(JsonArray jsonArray, AtomicReference atomicReference, AtomicReference atomicReference2, String str) {
        if (str == null || str.trim().isEmpty()) {
            return;
        }
        processSessionReplayLine(str, jsonArray, atomicReference, atomicReference2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$processSessionReplayFiles$0(String str, File file) {
        return file.isFile() && file.getName().matches(str);
    }

    private void processSessionReplayFiles(String str, Map<String, Object> map, Crash crash) {
        File sessionReplayDataStore = getSessionReplayDataStore();
        Locale.getDefault();
        for (File file : (Set) Streams.list(sessionReplayDataStore).filter(new b("sessionReplaydata" + str + AbstractFileStore.TMP_SUFFIX, 0)).collect(Collectors.toSet())) {
            log.info("CrashSessionReplayHandler: Found Session Replay Data for Crash [" + crash.getUuid().toString() + "]");
            processSessionReplayFile(file, map);
        }
    }

    public void handleCrashSessionReplay(Crash crash) {
        if (!this.agentConfiguration.getSessionReplayConfiguration().isEnabled()) {
            log.debug("Session replay is disabled, skipping crash session replay handling");
            return;
        }
        if (crash == null) {
            log.warn("Cannot handle session replay for null crash");
            return;
        }
        String strExtractSessionId = extractSessionId(crash);
        if (strExtractSessionId == null || strExtractSessionId.isEmpty()) {
            log.debug("No session ID found in crash, skipping session replay handling");
        } else {
            processSessionReplayFiles(strExtractSessionId, buildSessionAttributes(crash), crash);
            cleanupOldSessionReplayFiles();
        }
    }

    public void processSessionReplayFile(File file, Map<String, Object> map) {
        JsonArray jsonArray = new JsonArray();
        AtomicReference atomicReference = new AtomicReference(0L);
        AtomicReference atomicReference2 = new AtomicReference(0L);
        try {
            BufferedReader bufferedReaderNewBufferedFileReader = Streams.newBufferedFileReader(file);
            try {
                bufferedReaderNewBufferedFileReader.lines().forEach(new a(this, jsonArray, atomicReference, atomicReference2));
                bufferedReaderNewBufferedFileReader.close();
                if (jsonArray.isEmpty() || map == null) {
                    return;
                }
                HashMap map2 = new HashMap(map);
                map2.put(Constants.SessionReplay.FIRST_TIMESTAMP, atomicReference.get());
                map2.put(Constants.SessionReplay.LAST_TIMESTAMP, atomicReference2.get());
                SessionReplayReporter.reportSessionReplayData(jsonArray.toString().getBytes(), map2);
            } catch (Throwable th) {
                if (bufferedReaderNewBufferedFileReader != null) {
                    try {
                        bufferedReaderNewBufferedFileReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (IOException e2) {
            log.error("Error reading session replay file: " + file.getName(), e2);
        }
    }

    public void processSessionReplayLine(String str, JsonArray jsonArray, AtomicReference<Long> atomicReference, AtomicReference<Long> atomicReference2) {
        try {
            JsonObject jsonObject = (JsonObject) new Gson().fromJson(str, JsonObject.class);
            if (jsonObject.has("type") && (jsonObject.get("type").getAsInt() == 2 || jsonObject.get("type").getAsInt() == 3)) {
                updateTimestamps(jsonObject, atomicReference, atomicReference2);
            }
            jsonArray.add(jsonObject);
        } catch (JsonSyntaxException e2) {
            log.error("Invalid JSON entry skipped [" + str + "]", e2);
        }
    }

    public void updateTimestamps(JsonObject jsonObject, AtomicReference<Long> atomicReference, AtomicReference<Long> atomicReference2) {
        if (jsonObject.has("timestamp")) {
            long asLong = jsonObject.get("timestamp").getAsLong();
            if (atomicReference.get().longValue() == 0 && atomicReference2.get().longValue() == 0) {
                atomicReference.set(Long.valueOf(asLong));
                atomicReference2.set(Long.valueOf(asLong));
            } else if (asLong > atomicReference2.get().longValue()) {
                atomicReference2.set(Long.valueOf(asLong));
            } else if (asLong < atomicReference.get().longValue()) {
                atomicReference.set(Long.valueOf(asLong));
            }
        }
    }
}
