package com.newrelic.agent.android.logging;

import androidx.camera.camera2.internal.l;
import com.google.android.exoplayer2.audio.o;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.Agent;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.ApplicationFramework;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.analytics.AnalyticsControllerImpl;
import com.newrelic.agent.android.harvest.Harvest;
import com.newrelic.agent.android.harvest.HarvestLifecycleAware;
import com.newrelic.agent.android.metric.MetricNames;
import com.newrelic.agent.android.payload.PayloadReporter;
import com.newrelic.agent.android.stats.StatsEngine;
import com.newrelic.agent.android.util.Constants;
import com.newrelic.agent.android.util.Streams;
import com.newrelic.com.google.gson.Gson;
import com.newrelic.com.google.gson.GsonBuilder;
import com.newrelic.com.google.gson.JsonArray;
import com.newrelic.com.google.gson.JsonElement;
import com.newrelic.com.google.gson.JsonObject;
import com.newrelic.com.google.gson.JsonSyntaxException;
import com.newrelic.com.google.gson.reflect.TypeToken;
import defpackage.w;
import in.swiggy.android.tejas.feature.listing.v;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.ToIntFunction;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.zip.GZIPOutputStream;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
public class LogReporter extends PayloadReporter {
    static final long LOG_ENDPOINT_TIMEOUT = 10;
    static final String LOG_FILE_MASK = "logdata%s.%s";
    protected int payloadBudget;
    protected long reportTTL;
    protected File workingLogfile;
    protected AtomicReference<BufferedWriter> workingLogfileWriter;
    private static final ExecutorService cleanupExecutor = Executors.newSingleThreadExecutor();
    protected static final Type gtype = new TypeToken<Map<String, Object>>() { // from class: com.newrelic.agent.android.logging.LogReporter.1
    }.getType();
    protected static final Gson gson = new GsonBuilder().enableComplexMapKeySerialization().create();
    static int VORTEX_PAYLOAD_LIMIT = 1024000;
    static int MIN_PAYLOAD_THRESHOLD = -1;
    static final Pattern LOG_FILE_REGEX = Pattern.compile("^(.*/newrelic/logReporting)/(logdata.*)\\.(.*)$");
    static final AtomicReference<LogReporter> instance = new AtomicReference<>(null);
    static final String LOG_REPORTS_DIR = "newrelic/logReporting";
    static File logDataStore = new File(System.getProperty("java.io.tmpdir", "/tmp"), LOG_REPORTS_DIR).getAbsoluteFile();

    /* JADX INFO: renamed from: com.newrelic.agent.android.logging.LogReporter$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$newrelic$agent$android$logging$LogReporter$LogReportState;

        static {
            int[] iArr = new int[LogReportState.values().length];
            $SwitchMap$com$newrelic$agent$android$logging$LogReporter$LogReportState = iArr;
            try {
                iArr[LogReportState.CLOSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$newrelic$agent$android$logging$LogReporter$LogReportState[LogReportState.ROLLUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public enum LogReportState {
        WORKING("tmp"),
        CLOSED("dat"),
        ROLLUP("rollup"),
        EXPIRED("bak"),
        ALL(in.swiggy.android.tejas.utils.g.patternWildcard);

        final String extension;

        LogReportState(String str) {
            this.extension = str;
        }

        public String asExtension() {
            Locale.getDefault();
            return w.k(CLConstants.DOT_SALT_DELIMETER, this.extension);
        }
    }

    public LogReporter(AgentConfiguration agentConfiguration) {
        super(agentConfiguration);
        this.payloadBudget = VORTEX_PAYLOAD_LIMIT;
        this.reportTTL = LogReportingConfiguration.DEFAULT_EXPIRATION_PERIOD;
        this.workingLogfileWriter = new AtomicReference<>(null);
        setEnabled(agentConfiguration.getLogReportingConfiguration().getLoggingEnabledAndSessionSampled());
        try {
            resetWorkingLogfile();
        } catch (IOException e2) {
            PayloadReporter.log.error("LogReporter error: ".concat(String.valueOf(e2)));
            setEnabled(false);
        }
    }

    public static File generateUniqueLogfile(LogReportState logReportState) {
        File file;
        int i2 = 5;
        while (true) {
            File file2 = logDataStore;
            Locale.getDefault();
            file = new File(file2, "logdata" + UUID.randomUUID() + CLConstants.DOT_SALT_DELIMETER + logReportState.extension);
            if (!file.exists() || 0 >= file.length()) {
                break;
            }
            int i3 = i2 - 1;
            if (i2 <= 0) {
                break;
            }
            i2 = i3;
        }
        return file;
    }

    public static Map<String, Object> getCommonBlockAttributes() {
        HashMap map = new HashMap();
        map.put("entity.guid", AgentConfiguration.getInstance().getEntityGuid());
        map.put("sessionId", AgentConfiguration.getInstance().getSessionID());
        map.put(Constants.INSTRUMENTATION_PROVIDER, Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE);
        map.put(Constants.INSTRUMENTATION_NAME, AgentConfiguration.getInstance().getApplicationFramework().equals(ApplicationFramework.Native) ? Constants.INSTRUMENTATION_ANDROID_NAME : AgentConfiguration.getInstance().getApplicationFramework().name());
        map.put(Constants.INSTRUMENTATION_VERSION, AgentConfiguration.getInstance().getApplicationFrameworkVersion());
        map.put(Constants.INSTRUMENTATION_COLLECTOR_NAME, Constants.INSTRUMENTATION_ANDROID_NAME);
        AnalyticsControllerImpl analyticsControllerImpl = AnalyticsControllerImpl.getInstance();
        HashMap map2 = new HashMap();
        for (AnalyticsAttribute analyticsAttribute : analyticsControllerImpl.getSessionAttributes()) {
            map2.put(analyticsAttribute.getName(), analyticsAttribute.asJsonElement());
        }
        map.putAll(map2);
        return map;
    }

    public static LogReporter getInstance() {
        return instance.get();
    }

    public static LogReporter initialize(File file, AgentConfiguration agentConfiguration) throws IOException {
        if (!file.isDirectory() || !file.exists() || !file.canWrite()) {
            kotlinx.io.a.B(w.D("Reports directory [", file.getAbsolutePath(), "] must exist and be writable!"));
            return null;
        }
        File file2 = new File(file, LOG_REPORTS_DIR);
        logDataStore = file2;
        file2.mkdirs();
        if (!logDataStore.exists() || !logDataStore.canWrite()) {
            kotlinx.io.a.B(w.D("LogReporter: Reports directory [", file.getAbsolutePath(), "] must exist and be writable!"));
            return null;
        }
        AgentLog agentLog = PayloadReporter.log;
        agentLog.debug("LogReporting: saving log reports to " + logDataStore.getAbsolutePath());
        AtomicReference<LogReporter> atomicReference = instance;
        atomicReference.set(new LogReporter(agentConfiguration));
        agentLog.debug("LogReporting: reporter instance initialized");
        LogReporting.setLogger(new RemoteLogger());
        agentLog.debug("LogReporting: logger has been set to ".concat(LogReporting.getLogger().getClass().getSimpleName()));
        StatsEngine statsEngine = StatsEngine.SUPPORTABILITY;
        statsEngine.inc(MetricNames.SUPPORTABILITY_LOG_REPORTING_INIT);
        statsEngine.inc(MetricNames.SUPPORTABILITY_LOG_SAMPLED.concat(agentConfiguration.getLogReportingConfiguration().isSampled() ? "true" : v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT));
        return atomicReference.get();
    }

    public static File jsonArrayToLogfile(JsonArray jsonArray, File file) throws IOException {
        if (file == null) {
            file = generateUniqueLogfile(LogReportState.CLOSED);
        }
        BufferedWriter bufferedWriterNewBufferedFileWriter = Streams.newBufferedFileWriter(file);
        try {
            bufferedWriterNewBufferedFileWriter.write(jsonArray.toString());
            bufferedWriterNewBufferedFileWriter.flush();
            bufferedWriterNewBufferedFileWriter.close();
            file.setReadOnly();
            bufferedWriterNewBufferedFileWriter.close();
            return file;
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
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$cleanup$7(File file) {
        if (file.delete()) {
            com.airbnb.lottie.compose.a.y("LogReporter: Log data [", file.getName(), "] removed.", PayloadReporter.log);
            return;
        }
        PayloadReporter.log.warn("LogReporter: Log data [" + file.getName() + "] not removed!");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$cleanup$8(Set set) {
        set.forEach(new d(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$expire$4(long j2, File file) {
        return file.exists() && isLogfileTypeOf(file, LogReportState.WORKING) && file.lastModified() + j2 < System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$expire$5(File file) {
        StatsEngine.SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_LOG_EXPIRED);
        com.airbnb.lottie.compose.a.y("LogReporter: Remote log data [", file.getName(), "] has expired and will be removed.", PayloadReporter.log);
        lambda$rollupLogDataFiles$3(file);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$expire$6(final long j2) {
        try {
            Set set = (Set) Streams.list(logDataStore, new FileFilter() { // from class: com.newrelic.agent.android.logging.f
                @Override // java.io.FileFilter
                public final boolean accept(File file) {
                    return this.f24912a.lambda$expire$4(j2, file);
                }
            }).collect(Collectors.toSet());
            set.forEach(new c(this, 2));
            PayloadReporter.log.debug("LogReporter: Expired " + set.size() + " log files");
        } catch (Exception e2) {
            PayloadReporter.log.error("LogReporter: Error during file expiration: " + e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getCachedLogReports$1(String str, File file) {
        return file.isFile() && file.getName().matches(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$logfileToJsonArray$11(JsonArray jsonArray, String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        try {
            jsonArray.add((JsonObject) gson.fromJson(str, JsonObject.class));
        } catch (JsonSyntaxException unused) {
            com.google.android.gms.internal.mlkit_genai_prompt.a.o("Invalid Json entry skipped [", str, "]", PayloadReporter.log);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onHarvestComplete$0(File file) {
        if (!postLogReport(file)) {
            com.google.android.gms.internal.mlkit_genai_prompt.a.o("LogReporter: Upload failed for remote log data [", file.getAbsolutePath(), "]", PayloadReporter.log);
            return;
        }
        PayloadReporter.log.info("LogReporter: Uploaded remote log data [" + file.getAbsolutePath() + "]");
        lambda$rollupLogDataFiles$3(file);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$recover$9(File file) {
        file.setWritable(true);
        file.renameTo(new File(file.getAbsolutePath().replace(LogReportState.EXPIRED.asExtension(), "")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$rollupLogDataFiles$2(File file) {
        return Math.toIntExact(file.length());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$typeOfLogfile$10(String str, LogReportState logReportState) {
        return logReportState.extension.equals(str);
    }

    public static JsonArray logfileToJsonArray(File file, JsonArray jsonArray) throws IOException {
        JsonArray jsonArray2 = new JsonArray();
        JsonObject jsonObject = new JsonObject();
        JsonObject asJsonObject = gson.toJsonTree(getCommonBlockAttributes()).getAsJsonObject();
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.add(Constants.SessionReplay.OFFLINE_KEY_ATTRIBUTES, asJsonObject);
        jsonObject.add("common", jsonObject2);
        BufferedReader bufferedReaderNewBufferedFileReader = Streams.newBufferedFileReader(file);
        try {
            bufferedReaderNewBufferedFileReader.lines().forEach(new c(jsonArray2, 3));
            bufferedReaderNewBufferedFileReader.close();
            jsonObject.add("logs", jsonArray2);
            jsonArray.add(jsonObject);
            return jsonArray;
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

    public synchronized void appendToWorkingLogfile(Map<String, Object> map) throws IOException {
        try {
            try {
                String json = gson.toJson(map, gtype);
                if (this.workingLogfileWriter.get() != null) {
                    int length = this.payloadBudget - (json.length() + System.lineSeparator().length());
                    this.payloadBudget = length;
                    if (length < 0) {
                        finalizeWorkingLogfile();
                        rollWorkingLogfile();
                    }
                    this.workingLogfileWriter.get().append((CharSequence) json);
                    this.workingLogfileWriter.get().newLine();
                }
            } catch (IOException e2) {
                PayloadReporter.log.error("LogReporter: Could not write to working log file: ".concat(String.valueOf(e2)));
                throw e2;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public Set<File> cleanup() {
        final Set<File> cachedLogReports = getCachedLogReports(LogReportState.EXPIRED);
        cachedLogReports.addAll(getCachedLogReports(LogReportState.CLOSED));
        if (!cachedLogReports.isEmpty()) {
            cleanupExecutor.submit(new Runnable() { // from class: com.newrelic.agent.android.logging.a
                @Override // java.lang.Runnable
                public final void run() {
                    LogReporter.lambda$cleanup$8(cachedLogReports);
                }
            });
        }
        return cachedLogReports;
    }

    public File compress(File file, boolean z) throws IOException {
        File file2 = new File(l.o(file.getAbsolutePath(), ".gz"));
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(fileOutputStream, Streams.DEFAULT_BUFFER_SIZE, true);
                try {
                    Streams.copy(fileInputStream, gZIPOutputStream);
                    gZIPOutputStream.flush();
                    if (z) {
                        file.delete();
                    }
                    gZIPOutputStream.close();
                    fileOutputStream.close();
                    fileInputStream.close();
                    return file2;
                } catch (Throwable th) {
                    try {
                        gZIPOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (Throwable th5) {
            try {
                fileInputStream.close();
            } catch (Throwable th6) {
                th5.addSuppressed(th6);
            }
            throw th5;
        }
    }

    public Set<File> decompose(File file) throws IOException {
        if (file.length() <= VORTEX_PAYLOAD_LIMIT) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet();
        JsonArray jsonArray = new JsonArray();
        int i2 = AnonymousClass2.$SwitchMap$com$newrelic$agent$android$logging$LogReporter$LogReportState[typeOfLogfile(file).ordinal()];
        if (i2 == 1) {
            jsonArray = logfileToJsonArray(file).get(0).getAsJsonObject().get("logs").getAsJsonArray();
        } else if (i2 == 2) {
            jsonArray = ((JsonArray) gson.fromJson(Streams.slurpString(file, (String) null), JsonArray.class)).get(0).getAsJsonObject().get("logs").getAsJsonArray();
        }
        if (!jsonArray.isEmpty()) {
            int size = jsonArray.size() / 2;
            int size2 = jsonArray.size();
            JsonArray jsonArray2 = new JsonArray();
            Iterator<JsonElement> it = jsonArray.iterator();
            while (it.hasNext()) {
                jsonArray2.add(it.next());
                if (jsonArray2.size() > size) {
                    hashSet.add(jsonArrayToLogfile(jsonArray2, generateUniqueLogfile(LogReportState.ROLLUP)));
                    size2 -= jsonArray2.size();
                    jsonArray2 = new JsonArray();
                }
            }
            if (!jsonArray2.isEmpty()) {
                hashSet.add(jsonArrayToLogfile(jsonArray2, generateUniqueLogfile(LogReportState.ROLLUP)));
                size2 -= jsonArray2.size();
            }
            if (size2 == 0) {
                file.delete();
            }
        }
        return hashSet;
    }

    public Set<File> expire(long j2) {
        HashSet hashSet = new HashSet();
        cleanupExecutor.submit(new o(this, j2, 1));
        return hashSet;
    }

    public void finalizeWorkingLogfile() {
        try {
            this.workingLogfileWriter.get().flush();
            this.workingLogfileWriter.get().close();
            this.workingLogfileWriter.set(null);
        } catch (Exception e2) {
            PayloadReporter.log.error(e2.toString());
        }
    }

    public Set<File> getCachedLogReports(String str) {
        HashSet hashSet = new HashSet();
        try {
            Locale.getDefault();
            return (Set) Streams.list(logDataStore).filter(new b("logdata.*." + str, 1)).collect(Collectors.toSet());
        } catch (Exception e2) {
            com.airbnb.lottie.compose.a.x(e2, "LogReporter: Can't query cached log reports: ", PayloadReporter.log);
            return hashSet;
        }
    }

    public File getWorkingLogfile() throws IOException {
        File file = logDataStore;
        Locale.getDefault();
        File file2 = new File(file, w.k("logdata.", LogReportState.WORKING.extension));
        file2.getParentFile().mkdirs();
        if (!file2.exists()) {
            file2.createNewFile();
        }
        file2.setLastModified(System.currentTimeMillis());
        return file2;
    }

    public boolean isLogfileTypeOf(File file, LogReportState logReportState) {
        return logFileNameAsParts(file).getOrDefault("extension", "").equals(logReportState.extension);
    }

    public Map<String, String> logFileNameAsParts(File file) {
        HashMap map = new HashMap();
        Matcher matcher = LOG_FILE_REGEX.matcher(file.getAbsolutePath());
        if (matcher.matches()) {
            if (3 > matcher.groupCount()) {
                PayloadReporter.log.error("LogReporter: Couldn't determine log filename components. " + file.getAbsolutePath());
                return map;
            }
            map.put("path", matcher.group(1));
            map.put("file", matcher.group(2));
            map.put("extension", matcher.group(3));
        }
        return map;
    }

    @Override // com.newrelic.agent.android.harvest.HarvestLifecycleAware
    public void onHarvest() {
        processLogs();
    }

    @Override // com.newrelic.agent.android.harvest.HarvestLifecycleAware
    public void onHarvestComplete() {
        Logger logger = LogReporting.getLogger();
        if (logger instanceof HarvestLifecycleAware) {
            ((HarvestLifecycleAware) logger).onHarvestComplete();
        }
        getCachedLogReports(LogReportState.ROLLUP).forEach(new c(this, 0));
        cleanup();
    }

    @Override // com.newrelic.agent.android.payload.PayloadReporter, com.newrelic.agent.android.harvest.HarvestLifecycleAware
    public void onHarvestConfigurationChanged() {
        setEnabled(this.agentConfiguration.getLogReportingConfiguration().getLoggingEnabledAndSessionSampled());
        if (this.agentConfiguration.getLogReportingConfiguration().getExpirationPeriod() != this.reportTTL) {
            this.reportTTL = Math.max(this.agentConfiguration.getLogReportingConfiguration().getExpirationPeriod(), 30000L);
            com.airbnb.lottie.compose.a.y("LogReporter: logging configuration changed [", this.agentConfiguration.getLogReportingConfiguration().toString(), "]", PayloadReporter.log);
        }
    }

    @Override // com.newrelic.agent.android.harvest.HarvestLifecycleAware
    public void onHarvestConnected() {
        processLogs();
    }

    @Override // com.newrelic.agent.android.harvest.HarvestLifecycleAware
    public void onHarvestStart() {
        Logger logger = LogReporting.getLogger();
        if (logger instanceof HarvestLifecycleAware) {
            ((HarvestLifecycleAware) logger).onHarvestStart();
        }
        expire(Math.toIntExact(this.reportTTL));
        cleanup();
    }

    @Override // com.newrelic.agent.android.harvest.HarvestLifecycleAware
    public void onHarvestStop() {
        try {
            Logger logger = LogReporting.getLogger();
            if (logger instanceof HarvestLifecycleAware) {
                ((HarvestLifecycleAware) logger).onHarvestStop();
            }
        } catch (Exception e2) {
            PayloadReporter.log.error(e2.toString());
        }
    }

    public boolean postLogReport(File file) {
        try {
            if (!file.exists()) {
                PayloadReporter.log.warn("LogReporter: Logfile [" + file.getName() + "] vanished before it could be uploaded.");
                return false;
            }
            LogReportState logReportState = LogReportState.ROLLUP;
            if (!isLogfileTypeOf(file, logReportState)) {
                file = rollupLogDataFiles();
            }
            if (!file.exists() || !isLogfileTypeOf(file, logReportState) || !Agent.hasReachableNetworkConnection(null)) {
                return false;
            }
            LogForwarder logForwarder = new LogForwarder(file, this.agentConfiguration);
            logForwarder.call().getResponseCode();
            return logForwarder.isSuccessfulResponse();
        } catch (Exception e2) {
            com.airbnb.lottie.compose.a.x(e2, "LogReporter: Log upload failed: ", AgentLogManager.getAgentLog());
            return false;
        }
    }

    public void processLogs() {
        File fileRollupLogDataFiles;
        try {
            Logger logger = LogReporting.getLogger();
            if (logger instanceof HarvestLifecycleAware) {
                ((HarvestLifecycleAware) logger).onHarvest();
            }
            this.workingLogfileWriter.get().flush();
            if (this.workingLogfile.length() > MIN_PAYLOAD_THRESHOLD) {
                finalizeWorkingLogfile();
                rollWorkingLogfile();
            }
        } catch (IOException e2) {
            PayloadReporter.log.error("LogReporter: ".concat(String.valueOf(e2)));
        }
        if (isEnabled() && (fileRollupLogDataFiles = rollupLogDataFiles()) != null && fileRollupLogDataFiles.isFile()) {
            if (!postLogReport(fileRollupLogDataFiles)) {
                com.google.android.gms.internal.mlkit_genai_prompt.a.o("LogReporter: Upload failed for remote log data [", String.valueOf(fileRollupLogDataFiles.getAbsoluteFile()), "]", PayloadReporter.log);
                return;
            }
            PayloadReporter.log.info("LogReporter: Uploaded remote log data [" + fileRollupLogDataFiles.getName() + "]");
            lambda$rollupLogDataFiles$3(fileRollupLogDataFiles);
        }
    }

    public Set<File> recover() {
        Set<File> cachedLogReports = getCachedLogReports(LogReportState.EXPIRED);
        cachedLogReports.forEach(new d(1));
        return cachedLogReports;
    }

    public BufferedWriter resetWorkingLogfile() throws IOException {
        this.workingLogfile = getWorkingLogfile();
        this.workingLogfileWriter.set(new BufferedWriter(new FileWriter(this.workingLogfile, true)));
        this.payloadBudget = VORTEX_PAYLOAD_LIMIT;
        return this.workingLogfileWriter.get();
    }

    public File rollLogfile(File file) {
        File fileGenerateUniqueLogfile = generateUniqueLogfile(LogReportState.CLOSED);
        file.renameTo(fileGenerateUniqueLogfile);
        fileGenerateUniqueLogfile.setLastModified(System.currentTimeMillis());
        return fileGenerateUniqueLogfile;
    }

    public File rollWorkingLogfile() throws IOException {
        try {
            File fileRollLogfile = rollLogfile(this.workingLogfile);
            this.workingLogfile = getWorkingLogfile();
            resetWorkingLogfile();
            if (AgentConfiguration.getInstance().getLogReportingConfiguration().isSampled()) {
                fileRollLogfile.setReadOnly();
            } else {
                fileRollLogfile.delete();
            }
            PayloadReporter.log.debug("LogReporter: Finalized log data to [" + fileRollLogfile.getAbsolutePath() + "]");
            return fileRollLogfile;
        } catch (IOException e2) {
            PayloadReporter.log.error("LogReporter: Could not finalize working log file: ".concat(String.valueOf(e2)));
            throw e2;
        }
    }

    public File rollupLogDataFiles() {
        Set<File> cachedLogReports = getCachedLogReports(LogReportState.CLOSED);
        int iSum = cachedLogReports.stream().mapToInt(new ToIntFunction() { // from class: com.newrelic.agent.android.logging.e
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return LogReporter.lambda$rollupLogDataFiles$2((File) obj);
            }
        }).sum();
        if (MIN_PAYLOAD_THRESHOLD <= iSum) {
            HashSet hashSet = new HashSet();
            int length = VORTEX_PAYLOAD_LIMIT;
            try {
                JsonArray jsonArray = new JsonArray();
                for (File file : cachedLogReports) {
                    if (file != null && file.exists() && file.length() > 0) {
                        try {
                            length = (int) (((long) length) - file.length());
                            if (length < 0) {
                                break;
                            }
                            logfileToJsonArray(file, jsonArray);
                            hashSet.add(file);
                        } catch (Exception e2) {
                            PayloadReporter.log.error("LogReporter: " + e2.toString());
                        }
                    }
                }
                if (jsonArray.size() > 0) {
                    File fileGenerateUniqueLogfile = generateUniqueLogfile(LogReportState.ROLLUP);
                    fileGenerateUniqueLogfile.mkdirs();
                    fileGenerateUniqueLogfile.delete();
                    fileGenerateUniqueLogfile.createNewFile();
                    try {
                        jsonArrayToLogfile(jsonArray, fileGenerateUniqueLogfile);
                    } catch (Exception e3) {
                        PayloadReporter.log.error("Log file rollup failed: " + String.valueOf(e3));
                    }
                    hashSet.forEach(new c(this, 1));
                    return fileGenerateUniqueLogfile;
                }
            } catch (IOException e4) {
                PayloadReporter.log.error(e4.toString());
            }
        } else if (!cachedLogReports.isEmpty()) {
            PayloadReporter.log.debug(w.l("LogReporter: buffering log data until the minimum threshold: ", RemoteSettings.FORWARD_SLASH_STRING, iSum, MIN_PAYLOAD_THRESHOLD, " bytes"));
            return null;
        }
        return null;
    }

    /* JADX INFO: renamed from: safeDelete, reason: merged with bridge method [inline-methods] */
    public boolean lambda$rollupLogDataFiles$3(File file) {
        LogReportState logReportState = LogReportState.EXPIRED;
        if (!isLogfileTypeOf(file, logReportState)) {
            file.setReadOnly();
            file.renameTo(new File(l.o(file.getAbsolutePath(), logReportState.asExtension())));
        }
        return !file.exists();
    }

    public void shutdown() {
        if (this.isStarted.get()) {
            stop();
        }
        PayloadReporter.log.info("LogReporting: reporter instance has been shutdown");
    }

    @Override // com.newrelic.agent.android.payload.PayloadReporter
    public void start() {
        if (!isEnabled()) {
            PayloadReporter.log.error("Attempted to start the log reported when disabled.");
        } else {
            Harvest.addHarvestListener(instance.get());
            this.isStarted.set(true);
        }
    }

    @Override // com.newrelic.agent.android.payload.PayloadReporter
    public void stop() {
        Harvest.removeHarvestListener(instance.get());
        this.isStarted.set(false);
        if (isEnabled()) {
            onHarvestStop();
        }
        this.workingLogfileWriter.set(null);
    }

    public LogReportState typeOfLogfile(File file) throws IOException {
        String orDefault = logFileNameAsParts(file).getOrDefault("extension", "");
        if (orDefault != null && !orDefault.isEmpty()) {
            return (LogReportState) Arrays.stream(LogReportState.values()).filter(new b(orDefault, 0)).findFirst().get();
        }
        kotlinx.io.a.B(w.k("LogReporter:  Could not parse the log file name. ", file.getAbsolutePath()));
        return null;
    }

    public Set<File> getCachedLogReports(LogReportState logReportState) {
        return getCachedLogReports(logReportState.extension);
    }

    public static JsonArray logfileToJsonArray(File file) throws IOException {
        return logfileToJsonArray(file, new JsonArray());
    }
}
