package com.newrelic.agent.android.sessionReplay.capture;

import android.app.Application;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.payload.AbstractFileStore;
import com.newrelic.agent.android.sessionReplay.models.RRWebEvent;
import com.newrelic.agent.android.sessionReplay.models.RRWebTouch;
import com.newrelic.agent.android.sessionReplay.touch.TouchTracker;
import com.newrelic.agent.android.util.Constants;
import com.newrelic.agent.android.util.NamedThreadFactory;
import com.newrelic.com.google.gson.Gson;
import com.newrelic.com.google.gson.JsonArray;
import com.newrelic.com.google.gson.JsonObject;
import com.newrelic.com.google.gson.JsonParser;
import defpackage.w;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class SessionReplayFileManager {
    private static final String TAG = "SessionReplayFileManager";
    private static Gson gson;
    protected static File workingSessionReplayFile;
    private final SessionReplayProcessor processor;
    protected static final AgentLog log = AgentLogManager.getAgentLog();
    static File sessionReplayDataStore = new File(System.getProperty("java.io.tmpdir", "/tmp"), Constants.SessionReplay.SESSION_REPLAY_DATA_DIR).getAbsoluteFile();
    protected static AtomicReference<BufferedWriter> workingSessionReplayFileWriter = new AtomicReference<>(null);
    private static final Object fileSyncLock = new Object();
    static int POOL_SIZE = Math.max(2, Runtime.getRuntime().availableProcessors() / 4);
    private static final ThreadPoolExecutor fileWriteExecutor = new ThreadPoolExecutor(2, POOL_SIZE, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), new NamedThreadFactory("SessionReplayFileWriter"));

    /* JADX INFO: renamed from: com.newrelic.agent.android.sessionReplay.capture.SessionReplayFileManager$2, reason: invalid class name */
    public class AnonymousClass2 implements Callable<Void> {
        final /* synthetic */ TouchTracker val$touchTracker;

        public AnonymousClass2(TouchTracker touchTracker) {
            this.val$touchTracker = touchTracker;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$call$0(RRWebTouch rRWebTouch) {
            try {
                SessionReplayFileManager.workingSessionReplayFileWriter.get().write(SessionReplayFileManager.gson.toJson(rRWebTouch));
                SessionReplayFileManager.workingSessionReplayFileWriter.get().newLine();
            } catch (IOException e2) {
                kotlinx.io.a.n(e2);
            }
        }

        @Override // java.util.concurrent.Callable
        public Void call() throws Exception {
            synchronized (SessionReplayFileManager.fileSyncLock) {
                try {
                    try {
                        if (SessionReplayFileManager.workingSessionReplayFileWriter.get() != null) {
                            this.val$touchTracker.processTouchData().forEach(new a());
                        }
                        BufferedWriter bufferedWriter = SessionReplayFileManager.workingSessionReplayFileWriter.get();
                        if (bufferedWriter != null) {
                            bufferedWriter.flush();
                        }
                    } catch (IOException e2) {
                        SessionReplayFileManager.log.error("Error writing touch data to file: " + e2.getMessage(), e2);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return null;
        }
    }

    public SessionReplayFileManager(SessionReplayProcessor sessionReplayProcessor) {
        this.processor = sessionReplayProcessor;
    }

    public static File getSessionReplayDataStore() {
        return sessionReplayDataStore;
    }

    public static File getWorkingSessionReplayFile() throws IOException {
        File file = sessionReplayDataStore;
        Locale.getDefault();
        File file2 = new File(file, w.D("sessionReplaydata", AgentConfiguration.getInstance().getSessionID(), AbstractFileStore.TMP_SUFFIX));
        file2.getParentFile().mkdirs();
        if (!file2.exists()) {
            file2.createNewFile();
        }
        file2.setLastModified(System.currentTimeMillis());
        return file2;
    }

    public static void initialize(Application application) {
        if (application == null) {
            log.error("Cannot initialize with null application");
            return;
        }
        gson = new Gson();
        File cacheDir = application.getCacheDir();
        if (!cacheDir.isDirectory() || !cacheDir.exists() || !cacheDir.canWrite()) {
            log.error("Cache directory is not available or writable");
            return;
        }
        File file = new File(cacheDir, Constants.SessionReplay.SESSION_REPLAY_DATA_DIR);
        sessionReplayDataStore = file;
        file.mkdirs();
        initializeFileWriter();
    }

    private static void initializeFileWriter() {
        try {
            lambda$initializeFileWriter$0();
        } catch (Exception e2) {
            log.error("Failed to initialize file writer", e2);
        }
    }

    private static /* synthetic */ Void lambda$initializeFileWriter$0() throws Exception {
        try {
            workingSessionReplayFile = getWorkingSessionReplayFile();
            workingSessionReplayFileWriter.set(new BufferedWriter(new FileWriter(workingSessionReplayFile)));
            log.debug("Initialized session replay file: " + workingSessionReplayFile.getAbsolutePath());
            return null;
        } catch (IOException e2) {
            log.error("Error initializing session replay file", e2);
            return null;
        }
    }

    public static void pruneEventsOlderThan(final long j2) {
        submitFileWriteTask(new Callable<Void>() { // from class: com.newrelic.agent.android.sessionReplay.capture.SessionReplayFileManager.5
            @Override // java.util.concurrent.Callable
            public Void call() throws Exception {
                synchronized (SessionReplayFileManager.fileSyncLock) {
                    try {
                        try {
                            File file = SessionReplayFileManager.workingSessionReplayFile;
                            if (file != null && file.exists()) {
                                long jCurrentTimeMillis = System.currentTimeMillis() - j2;
                                JsonArray jsonArray = new JsonArray();
                                BufferedReader bufferedReader = new BufferedReader(new FileReader(SessionReplayFileManager.workingSessionReplayFile));
                                while (true) {
                                    try {
                                        String line = bufferedReader.readLine();
                                        if (line == null) {
                                            break;
                                        }
                                        if (!line.trim().isEmpty()) {
                                            try {
                                                jsonArray.add(JsonParser.parseString(line).getAsJsonObject());
                                            } catch (Exception unused) {
                                                SessionReplayFileManager.log.warn("Failed to parse event JSON during pruning: " + line);
                                            }
                                        }
                                    } catch (Throwable th) {
                                        try {
                                            bufferedReader.close();
                                        } catch (Throwable th2) {
                                            th.addSuppressed(th2);
                                        }
                                        throw th;
                                    }
                                }
                                bufferedReader.close();
                                JsonArray jsonArray2 = new JsonArray();
                                for (int i2 = 0; i2 < jsonArray.size(); i2++) {
                                    JsonObject asJsonObject = jsonArray.get(i2).getAsJsonObject();
                                    try {
                                        if (!asJsonObject.has("timestamp")) {
                                            jsonArray2.add(asJsonObject);
                                        } else if (asJsonObject.get("timestamp").getAsLong() >= jCurrentTimeMillis) {
                                            jsonArray2.add(asJsonObject);
                                        }
                                    } catch (Exception unused2) {
                                        SessionReplayFileManager.log.warn("Error filtering event during pruning, keeping event anyway");
                                        jsonArray2.add(asJsonObject);
                                    }
                                }
                                SessionReplayFileManager.log.debug("Pruning: removed " + (jsonArray.size() - jsonArray2.size()) + " old events, kept " + jsonArray2.size() + " recent events");
                                BufferedWriter bufferedWriter = SessionReplayFileManager.workingSessionReplayFileWriter.get();
                                if (bufferedWriter != null) {
                                    bufferedWriter.flush();
                                    bufferedWriter.close();
                                    SessionReplayFileManager.workingSessionReplayFileWriter.set(null);
                                }
                                BufferedWriter bufferedWriter2 = new BufferedWriter(new FileWriter(SessionReplayFileManager.workingSessionReplayFile, false));
                                for (int i3 = 0; i3 < jsonArray2.size(); i3++) {
                                    try {
                                        bufferedWriter2.write(SessionReplayFileManager.gson.toJson(jsonArray2.get(i3)));
                                        bufferedWriter2.newLine();
                                    } catch (Throwable th3) {
                                        try {
                                            bufferedWriter2.close();
                                        } catch (Throwable th4) {
                                            th3.addSuppressed(th4);
                                        }
                                        throw th3;
                                    }
                                }
                                bufferedWriter2.flush();
                                bufferedWriter2.close();
                                SessionReplayFileManager.workingSessionReplayFileWriter.set(new BufferedWriter(new FileWriter(SessionReplayFileManager.workingSessionReplayFile, true)));
                                SessionReplayFileManager.log.debug("Successfully pruned events older than " + j2 + "ms");
                                return null;
                            }
                            SessionReplayFileManager.log.debug("Session replay file does not exist, nothing to prune");
                            return null;
                        } catch (IOException e2) {
                            SessionReplayFileManager.log.error("Error during pruning of session replay file", e2);
                        }
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
            }
        });
    }

    public static JsonArray readEventsAsJsonArray() {
        JsonArray jsonArray = new JsonArray();
        File file = workingSessionReplayFile;
        if (file == null || !file.exists()) {
            log.debug("Session replay file does not exist or is not initialized");
            return jsonArray;
        }
        synchronized (fileSyncLock) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(workingSessionReplayFile));
                while (true) {
                    try {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            if (!line.trim().isEmpty()) {
                                try {
                                    jsonArray.add(JsonParser.parseString(line).getAsJsonObject());
                                } catch (Exception unused) {
                                    log.warn("Failed to parse event JSON from file: " + line);
                                }
                            }
                        } catch (Throwable th) {
                            bufferedReader.close();
                            throw th;
                        }
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
                log.debug("Successfully read " + jsonArray.size() + " events from session replay file as JsonArray");
                bufferedReader.close();
            } catch (IOException e2) {
                AgentLog agentLog = log;
                StringBuilder sb = new StringBuilder();
                sb.append("Error reading session replay file: ");
                File file2 = workingSessionReplayFile;
                sb.append(file2 != null ? file2.getAbsolutePath() : "unknown");
                agentLog.error(sb.toString(), e2);
            }
        }
        return jsonArray;
    }

    public static void shutdown() {
        try {
            BufferedWriter bufferedWriter = workingSessionReplayFileWriter.get();
            if (bufferedWriter != null) {
                bufferedWriter.flush();
                bufferedWriter.close();
                workingSessionReplayFileWriter.set(null);
            }
        } catch (Exception e2) {
            log.error("Error during shutdown", e2);
        }
    }

    private static void submitFileWriteTask(Callable<Void> callable) {
        try {
            fileWriteExecutor.submit(callable);
        } catch (Exception e2) {
            log.error("Failed to submit file write task", e2);
        }
    }

    public void addFrameToFile(final List<RRWebEvent> list) {
        submitFileWriteTask(new Callable<Void>() { // from class: com.newrelic.agent.android.sessionReplay.capture.SessionReplayFileManager.1
            @Override // java.util.concurrent.Callable
            public Void call() throws Exception {
                synchronized (SessionReplayFileManager.fileSyncLock) {
                    try {
                        try {
                            if (SessionReplayFileManager.workingSessionReplayFileWriter.get() != null) {
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    SessionReplayFileManager.workingSessionReplayFileWriter.get().write(SessionReplayFileManager.gson.toJson((RRWebEvent) it.next()));
                                    SessionReplayFileManager.workingSessionReplayFileWriter.get().newLine();
                                }
                            }
                            BufferedWriter bufferedWriter = SessionReplayFileManager.workingSessionReplayFileWriter.get();
                            if (bufferedWriter != null) {
                                bufferedWriter.flush();
                            }
                        } catch (IOException e2) {
                            SessionReplayFileManager.log.error("Error writing " + list.size() + " frame event(s) to file: " + e2.getMessage(), e2);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return null;
            }
        });
    }

    public void addTouchToFile(TouchTracker touchTracker) {
        submitFileWriteTask(new AnonymousClass2(touchTracker));
    }

    public void clearWorkingFile() {
        submitFileWriteTask(new Callable<Void>() { // from class: com.newrelic.agent.android.sessionReplay.capture.SessionReplayFileManager.4
            @Override // java.util.concurrent.Callable
            public Void call() throws Exception {
                try {
                    BufferedWriter bufferedWriter = SessionReplayFileManager.workingSessionReplayFileWriter.get();
                    if (bufferedWriter != null) {
                        bufferedWriter.flush();
                        bufferedWriter.close();
                    }
                    File file = SessionReplayFileManager.workingSessionReplayFile;
                    if (file != null && file.exists() && !SessionReplayFileManager.workingSessionReplayFile.delete()) {
                        SessionReplayFileManager.log.warn("Failed to delete working session replay file");
                    }
                    SessionReplayFileManager.log.debug("Created new session replay file: " + SessionReplayFileManager.workingSessionReplayFile.getAbsolutePath());
                    return null;
                } catch (IOException e2) {
                    SessionReplayFileManager.log.error("Error clearing working session replay file", e2);
                    return null;
                }
            }
        });
    }

    public void clearWorkingFileWhileRunningSession() {
        submitFileWriteTask(new Callable<Void>() { // from class: com.newrelic.agent.android.sessionReplay.capture.SessionReplayFileManager.3
            @Override // java.util.concurrent.Callable
            public Void call() throws Exception {
                synchronized (SessionReplayFileManager.fileSyncLock) {
                    try {
                        try {
                            BufferedWriter bufferedWriter = SessionReplayFileManager.workingSessionReplayFileWriter.get();
                            if (bufferedWriter != null) {
                                bufferedWriter.flush();
                                SessionReplayFileManager.workingSessionReplayFileWriter.set(null);
                            }
                            File file = SessionReplayFileManager.workingSessionReplayFile;
                            if (file != null && file.exists()) {
                                new FileWriter(SessionReplayFileManager.workingSessionReplayFile, false).close();
                            }
                            if (SessionReplayFileManager.workingSessionReplayFile != null) {
                                SessionReplayFileManager.workingSessionReplayFileWriter.set(new BufferedWriter(new FileWriter(SessionReplayFileManager.workingSessionReplayFile, true)));
                            }
                        } catch (IOException e2) {
                            SessionReplayFileManager.log.error("Error clearing working session replay file", e2);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return null;
            }
        });
    }
}
