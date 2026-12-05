package com.newrelic.agent.android.sessionReplay.recovery;

import android.os.Build;
import com.facebook.internal.instrument.d;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.payload.AbstractFileStore;
import com.newrelic.agent.android.sessioncontext.SessionContextStore;
import com.newrelic.agent.android.sessioncontext.SessionManifest;
import com.newrelic.agent.android.stats.StatsEngine;
import com.newrelic.agent.android.util.Constants;
import com.newrelic.agent.android.util.Streams;
import com.newrelic.com.google.gson.Gson;
import com.newrelic.com.google.gson.JsonArray;
import com.newrelic.com.google.gson.JsonObject;
import defpackage.w;
import java.io.BufferedReader;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
public class SessionReplayOrphanRecoverer {
    private static final AgentLog log = AgentLogManager.getAgentLog();
    private final SessionContextStore contextStore;
    private final String currentSessionId;
    private final long payloadTtlMs;
    private final File srDir;
    private final ReplayUploader uploader;

    public interface ReplayUploader {
        boolean upload(byte[] bArr, Map<String, Object> map);
    }

    public SessionReplayOrphanRecoverer(File file, SessionContextStore sessionContextStore, ReplayUploader replayUploader, String str, long j2) {
        this.srDir = file;
        this.contextStore = sessionContextStore;
        this.uploader = replayUploader;
        this.currentSessionId = str == null ? "" : str;
        this.payloadTtlMs = j2;
    }

    private Map<String, Object> buildRecoveredAttributes(String str, long[] jArr, boolean z) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Constants.SessionReplay.FIRST_TIMESTAMP, Long.valueOf(jArr[0]));
        linkedHashMap.put(Constants.SessionReplay.LAST_TIMESTAMP, Long.valueOf(jArr[1]));
        linkedHashMap.put(Constants.SessionReplay.IS_FIRST_CHUNK, Boolean.valueOf(z));
        linkedHashMap.put(Constants.SessionReplay.HAS_META, "true");
        linkedHashMap.put("sessionId", str);
        return linkedHashMap;
    }

    private void delete(File file) {
        if (!file.exists() || file.delete()) {
            return;
        }
        log.debug("SessionReplayOrphanRecoverer: failed to delete [" + file.getName() + "]");
    }

    private static boolean isAbnormal(Integer num) {
        if (num == null || Build.VERSION.SDK_INT < 30) {
            return false;
        }
        int iIntValue = num.intValue();
        return iIntValue == 3 || iIntValue == 4 || iIntValue == 5 || iIntValue == 6 || iIntValue == 9;
    }

    private boolean isStale(File file) {
        return this.payloadTtlMs > 0 && System.currentTimeMillis() - file.lastModified() > this.payloadTtlMs;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$recover$0(File file, String str) {
        return str.endsWith(AbstractFileStore.TMP_SUFFIX);
    }

    private boolean readEvents(File file, JsonArray jsonArray, long[] jArr) {
        Gson gson = new Gson();
        try {
            BufferedReader bufferedReaderNewBufferedFileReader = Streams.newBufferedFileReader(file);
            while (true) {
                try {
                    String line = bufferedReaderNewBufferedFileReader.readLine();
                    if (line == null) {
                        bufferedReaderNewBufferedFileReader.close();
                        return true;
                    }
                    if (!line.trim().isEmpty()) {
                        JsonObject jsonObject = (JsonObject) gson.fromJson(line, JsonObject.class);
                        if (jsonObject.has("timestamp")) {
                            long asLong = jsonObject.get("timestamp").getAsLong();
                            long j2 = jArr[0];
                            if (j2 == 0 || asLong < j2) {
                                jArr[0] = asLong;
                            }
                            if (asLong > jArr[1]) {
                                jArr[1] = asLong;
                            }
                        }
                        jsonArray.add(jsonObject);
                    }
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
            }
        } catch (Exception e2) {
            log.error("SessionReplayOrphanRecoverer: corrupt orphan [" + file.getName() + "]: " + e2);
            StatsEngine.get().inc(MetricNames.SUPPORTABILITY_SESSION_REPLAY_RECOVER_CORRUPT);
            delete(file);
            return false;
        }
    }

    private void recoverOne(File file) {
        String strSessionIdFromFileName = sessionIdFromFileName(file.getName());
        if (strSessionIdFromFileName == null || strSessionIdFromFileName.isEmpty() || strSessionIdFromFileName.equals(this.currentSessionId)) {
            return;
        }
        JsonArray jsonArray = new JsonArray();
        long[] jArr = {0, 0};
        if (!readEvents(file, jsonArray, jArr) || jsonArray.isEmpty()) {
            delete(file);
            return;
        }
        SessionManifest sessionManifest = this.contextStore.get(strSessionIdFromFileName);
        Integer exitReason = sessionManifest != null ? sessionManifest.getExitReason() : null;
        boolean z = sessionManifest != null && Boolean.TRUE.equals(sessionManifest.getReachedFullMode());
        if (!isAbnormal(exitReason) && !z) {
            if (isStale(file)) {
                StatsEngine.get().inc(MetricNames.SUPPORTABILITY_SESSION_REPLAY_RECOVER_STALE);
                delete(file);
                return;
            }
            return;
        }
        if (this.uploader.upload(jsonArray.toString().getBytes(), buildRecoveredAttributes(strSessionIdFromFileName, jArr, sessionManifest == null || sessionManifest.getIsFirstChunk() == null || Boolean.TRUE.equals(sessionManifest.getIsFirstChunk())))) {
            StatsEngine.get().inc(MetricNames.SUPPORTABILITY_SESSION_REPLAY_RECOVERED);
            delete(file);
            return;
        }
        log.debug("SessionReplayOrphanRecoverer: reporter not ready, retaining [" + file.getName() + "]");
    }

    private static String sessionIdFromFileName(String str) {
        Locale locale = Locale.US;
        String strReplace = "sessionReplaydata.".replace(CLConstants.DOT_SALT_DELIMETER, "");
        if (str.startsWith(strReplace) && str.endsWith(AbstractFileStore.TMP_SUFFIX)) {
            return w.f(4, strReplace.length(), str);
        }
        return null;
    }

    public void recover() {
        File[] fileArrListFiles;
        File file = this.srDir;
        if (file == null || !file.isDirectory() || this.uploader == null || (fileArrListFiles = this.srDir.listFiles(new d(4))) == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            try {
                recoverOne(file2);
            } catch (Exception e2) {
                log.error("SessionReplayOrphanRecoverer: error on [" + file2.getName() + "]: " + e2);
            }
        }
    }
}
