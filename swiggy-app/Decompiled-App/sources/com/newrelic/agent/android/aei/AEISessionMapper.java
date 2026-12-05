package com.newrelic.agent.android.aei;

import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.util.Streams;
import com.newrelic.com.google.gson.Gson;
import com.newrelic.com.google.gson.GsonBuilder;
import com.newrelic.com.google.gson.reflect.TypeToken;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes.dex */
public class AEISessionMapper {
    static final Gson gson = new GsonBuilder().create();
    final File mapStore;
    final Map<Integer, AEISessionMeta> mapper = new HashMap();

    public static class AEISessionMeta {
        public final int realAgentId;
        final String sessionId;

        public AEISessionMeta(String str, int i2) {
            this.sessionId = str == null ? "" : str;
            this.realAgentId = i2;
        }

        public boolean isValid() {
            return (this.sessionId.isEmpty() || this.realAgentId == 0) ? false : true;
        }
    }

    public AEISessionMapper(File file) {
        this.mapStore = file;
        if (file.exists()) {
            load();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$erase$1(Set set, Integer num) {
        return !set.contains(num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$load$0(Object obj, Object obj2) {
        this.mapper.putIfAbsent((Integer) obj, (AEISessionMeta) obj2);
    }

    public void clear() {
        this.mapper.clear();
    }

    public void delete() {
        if (this.mapStore.exists()) {
            this.mapStore.delete();
        }
    }

    public synchronized void erase(Set<Integer> set) {
        int i2 = 0;
        Set set2 = (Set) this.mapper.keySet().stream().filter(new a(set, i2)).collect(Collectors.toSet());
        Map<Integer, AEISessionMeta> map = this.mapper;
        Objects.requireNonNull(map);
        set2.forEach(new b(map, i2));
    }

    public boolean flush() {
        boolean zIsEmpty = this.mapper.isEmpty();
        File file = this.mapStore;
        if (zIsEmpty) {
            file.delete();
        } else {
            try {
                BufferedWriter bufferedWriterNewBufferedFileWriter = Streams.newBufferedFileWriter(file);
                try {
                    bufferedWriterNewBufferedFileWriter.write(gson.toJson(this.mapper));
                    bufferedWriterNewBufferedFileWriter.flush();
                    bufferedWriterNewBufferedFileWriter.close();
                } catch (Throwable th) {
                    if (bufferedWriterNewBufferedFileWriter != null) {
                        try {
                            bufferedWriterNewBufferedFileWriter.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (IOException e2) {
                AgentLogManager.getAgentLog().error("Cannot write session ID mapping file: ".concat(String.valueOf(e2)));
            }
        }
        return this.mapStore.exists() && this.mapStore.canRead();
    }

    public AEISessionMeta get(int i2) {
        return this.mapper.getOrDefault(Integer.valueOf(i2), null);
    }

    public String getOrDefault(int i2, String str) {
        String str2;
        AEISessionMeta aEISessionMeta = get(i2);
        return (aEISessionMeta == null || (str2 = aEISessionMeta.sessionId) == null || str2.isEmpty()) ? str : aEISessionMeta.sessionId;
    }

    public int getRealAgentID(int i2) {
        AEISessionMeta aEISessionMeta = get(i2);
        if (aEISessionMeta == null) {
            return 0;
        }
        return aEISessionMeta.realAgentId;
    }

    public String getSessionId(int i2) {
        AEISessionMeta aEISessionMeta = get(i2);
        return aEISessionMeta == null ? "" : aEISessionMeta.sessionId;
    }

    public AEISessionMapper load() {
        if (!this.mapStore.exists() || !this.mapStore.canRead()) {
            AgentLogManager.getAgentLog().debug("Cannot read session ID mapper: file does not exist or is unreadable");
            return this;
        }
        try {
            ((Map) gson.fromJson(Streams.slurpString(this.mapStore, StandardCharsets.UTF_8.toString()), new TypeToken<Map<Integer, AEISessionMeta>>() { // from class: com.newrelic.agent.android.aei.AEISessionMapper.1
            }.getType())).forEach(new BiConsumer() { // from class: com.newrelic.agent.android.aei.c
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    this.f24892a.lambda$load$0(obj, obj2);
                }
            });
            return this;
        } catch (Exception e2) {
            com.airbnb.lottie.compose.a.x(e2, "Cannot read session ID mapper: ", AgentLogManager.getAgentLog());
            return this;
        }
    }

    public AEISessionMapper put(int i2, AEISessionMeta aEISessionMeta) {
        String str;
        if (aEISessionMeta != null && (str = aEISessionMeta.sessionId) != null && !str.isEmpty()) {
            this.mapper.put(Integer.valueOf(i2), aEISessionMeta);
            return this;
        }
        AgentLogManager.getAgentLog().debug("Refusing to store null or empty session model for pid[" + i2 + "]");
        return this;
    }

    public int size() {
        return this.mapper.size();
    }

    public void erase(int i2) {
        this.mapper.remove(Integer.valueOf(i2));
    }
}
