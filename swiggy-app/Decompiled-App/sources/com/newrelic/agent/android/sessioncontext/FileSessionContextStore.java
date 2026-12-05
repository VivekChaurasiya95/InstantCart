package com.newrelic.agent.android.sessioncontext;

import android.content.Context;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.payload.AbstractFileStore;
import com.newrelic.agent.android.stats.StatsEngine;
import com.newrelic.agent.android.util.Streams;
import com.newrelic.com.google.gson.JsonObject;
import com.newrelic.com.google.gson.JsonParser;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import kotlinx.io.a;

/* JADX INFO: loaded from: classes.dex */
public class FileSessionContextStore extends AbstractFileStore<SessionManifest> implements SessionContextStore {
    public static final String DIR_NAME = "nr_session_context_cache";

    public FileSessionContextStore(Context context, AgentConfiguration agentConfiguration) {
        super(context, DIR_NAME, resolveCap(agentConfiguration), MetricNames.SUPPORTABILITY_SESSION_CONTEXT_EVICTED, MetricNames.SUPPORTABILITY_SESSION_CONTEXT_CORRUPTED, "FileSessionContextStore");
    }

    private static int resolveCap(AgentConfiguration agentConfiguration) {
        int maxCachedSessionContextCount = agentConfiguration.getMaxCachedSessionContextCount();
        if (maxCachedSessionContextCount > 0) {
            return maxCachedSessionContextCount;
        }
        return 32;
    }

    @Override // com.newrelic.agent.android.sessioncontext.SessionContextStore
    public void clear() {
        clearInternal();
    }

    @Override // com.newrelic.agent.android.sessioncontext.SessionContextStore
    public int count() {
        return countInternal();
    }

    @Override // com.newrelic.agent.android.sessioncontext.SessionContextStore
    public void delete(String str) {
        deleteInternal(str);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.newrelic.agent.android.payload.AbstractFileStore
    public SessionManifest deserialize(String str, String str2) throws IOException {
        JsonObject asJsonObject = JsonParser.parseString(str2).getAsJsonObject();
        if (asJsonObject != null && asJsonObject.has("sessionId")) {
            return SessionManifest.fromJson(asJsonObject);
        }
        a.B("missing sessionId field");
        return null;
    }

    @Override // com.newrelic.agent.android.sessioncontext.SessionContextStore
    public List<SessionManifest> fetchAll() {
        return fetchAllInternal();
    }

    @Override // com.newrelic.agent.android.sessioncontext.SessionContextStore
    public SessionManifest get(String str) {
        if (str != null && !str.isEmpty()) {
            File file = new File(this.dir, AbstractFileStore.safeFilename(str) + AbstractFileStore.FILE_SUFFIX);
            if (!file.exists()) {
                return null;
            }
            try {
                return deserialize(str, Streams.slurpString(file, StandardCharsets.UTF_8.name()));
            } catch (Exception e2) {
                AgentLog agentLog = AbstractFileStore.log;
                agentLog.debug("FileSessionContextStore.get: corrupt entry [" + str + "], deleting: " + e2);
                if (!file.delete()) {
                    com.airbnb.lottie.compose.a.y("FileSessionContextStore.get: failed to delete corrupt entry [", str, "]", agentLog);
                }
                StatsEngine.get().inc(MetricNames.SUPPORTABILITY_SESSION_CONTEXT_CORRUPTED);
            }
        }
        return null;
    }

    @Override // com.newrelic.agent.android.payload.AbstractFileStore
    public String serialize(SessionManifest sessionManifest) {
        return sessionManifest.toJson().toString();
    }

    @Override // com.newrelic.agent.android.sessioncontext.SessionContextStore
    public synchronized void updateExitReason(String str, int i2) {
        if (str != null) {
            try {
                if (!str.isEmpty()) {
                    SessionManifest sessionManifest = get(str);
                    storeInternal(new SessionManifest(1, str, sessionManifest != null ? sessionManifest.getRealAgentId() : 0, sessionManifest != null ? sessionManifest.getSessionStartMs() : 0L, sessionManifest != null ? sessionManifest.getLastUpdateMs() : 0L, sessionManifest != null ? sessionManifest.getAttributes() : null, sessionManifest != null ? sessionManifest.getReachedFullMode() : null, sessionManifest != null ? sessionManifest.getIsFirstChunk() : null, Integer.valueOf(i2)));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.newrelic.agent.android.sessioncontext.SessionContextStore
    public synchronized void updateSessionReplayState(String str, boolean z, boolean z2) {
        if (str != null) {
            try {
                if (!str.isEmpty()) {
                    SessionManifest sessionManifest = get(str);
                    storeInternal(new SessionManifest(1, str, sessionManifest != null ? sessionManifest.getRealAgentId() : 0, sessionManifest != null ? sessionManifest.getSessionStartMs() : 0L, sessionManifest != null ? sessionManifest.getLastUpdateMs() : 0L, sessionManifest != null ? sessionManifest.getAttributes() : null, Boolean.valueOf(z), Boolean.valueOf(z2), sessionManifest != null ? sessionManifest.getExitReason() : null));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.newrelic.agent.android.sessioncontext.SessionContextStore
    public synchronized boolean upsert(SessionManifest sessionManifest) {
        if (sessionManifest != null) {
            try {
                if (sessionManifest.isValid()) {
                    SessionManifest sessionManifest2 = get(sessionManifest.getSessionId());
                    if (sessionManifest2 != null) {
                        sessionManifest = new SessionManifest(1, sessionManifest.getSessionId(), sessionManifest.getRealAgentId(), sessionManifest.getSessionStartMs(), sessionManifest.getLastUpdateMs(), sessionManifest.getAttributes(), sessionManifest.getReachedFullMode() != null ? sessionManifest.getReachedFullMode() : sessionManifest2.getReachedFullMode(), sessionManifest.getIsFirstChunk() != null ? sessionManifest.getIsFirstChunk() : sessionManifest2.getIsFirstChunk(), sessionManifest.getExitReason() != null ? sessionManifest.getExitReason() : sessionManifest2.getExitReason());
                    }
                    return storeInternal(sessionManifest);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        AbstractFileStore.log.warn("FileSessionContextStore.upsert: null or invalid manifest");
        return false;
    }

    @Override // com.newrelic.agent.android.payload.AbstractFileStore
    public String keyOf(SessionManifest sessionManifest) {
        return sessionManifest.getSessionId();
    }
}
