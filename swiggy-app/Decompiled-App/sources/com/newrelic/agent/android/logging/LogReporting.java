package com.newrelic.agent.android.logging;

import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.FeatureFlag;
import defpackage.w;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiConsumer;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes.dex */
public abstract class LogReporting {
    public static final String INVALID_MSG = "<invalid message>";
    protected static final String LOG_ATTRIBUTES_ATTRIBUTE = "attributes";
    protected static final String LOG_ENTITY_ATTRIBUTE = "entity.guid";
    protected static final String LOG_ERROR_CLASS_ATTRIBUTE = "error.class";
    protected static final String LOG_ERROR_MESSAGE_ATTRIBUTE = "error.message";
    protected static final String LOG_ERROR_STACK_ATTRIBUTE = "error.stack";
    protected static final String LOG_LEVEL_ATTRIBUTE = "level";
    protected static final String LOG_LOGGER_ATTRIBUTE = "logger";
    protected static final String LOG_MESSAGE_ATTRIBUTE = "message";
    protected static final String LOG_PAYLOAD_ATTRIBUTES_ATTRIBUTE = "attributes";
    protected static final String LOG_PAYLOAD_COMMON_ATTRIBUTE = "common";
    protected static final String LOG_PAYLOAD_LOGS_ATTRIBUTE = "logs";
    protected static final String LOG_SESSION_ID = "sessionId";
    protected static final String LOG_TIMESTAMP_ATTRIBUTE = "timestamp";
    protected static LogLevel logLevel = LogLevel.WARN;
    protected static AgentLogger agentLogger = new AgentLogger();
    protected static AtomicReference<Logger> instance = new AtomicReference<>(agentLogger);
    public static MessageValidator validator = new MessageValidator() { // from class: com.newrelic.agent.android.logging.LogReporting.1
    };

    /* JADX INFO: renamed from: com.newrelic.agent.android.logging.LogReporting$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$newrelic$agent$android$logging$LogLevel;

        static {
            int[] iArr = new int[LogLevel.values().length];
            $SwitchMap$com$newrelic$agent$android$logging$LogLevel = iArr;
            try {
                iArr[LogLevel.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$newrelic$agent$android$logging$LogLevel[LogLevel.WARN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$newrelic$agent$android$logging$LogLevel[LogLevel.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$newrelic$agent$android$logging$LogLevel[LogLevel.VERBOSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$newrelic$agent$android$logging$LogLevel[LogLevel.DEBUG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static class AgentLogger implements Logger {
        MessageValidator validator = new MessageValidator() { // from class: com.newrelic.agent.android.logging.LogReporting.AgentLogger.1
        };

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String lambda$logAll$1(Map map, String str) {
            return w.m(str, "=", String.valueOf(map.get(str)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String lambda$logAttributes$0(Map map, String str) {
            return w.m(str, "=", String.valueOf(map.get(str)));
        }

        @Override // com.newrelic.agent.android.logging.Logger
        public void log(LogLevel logLevel, String str) {
            logToAgent(logLevel, str);
        }

        @Override // com.newrelic.agent.android.logging.Logger
        public void logAll(Throwable th, Map<String, Object> map) {
            String str;
            Map<String, Object> mapValidate = this.validator.validate(map);
            String str2 = (String) mapValidate.getOrDefault("level", LogLevel.INFO.name());
            String str3 = (String) mapValidate.keySet().stream().map(new h(mapValidate, 0)).collect(Collectors.joining(",", "{", "}"));
            if (th == null) {
                Locale.getDefault();
                str = "newrelic: " + str3;
            } else {
                StringWriter stringWriter = new StringWriter();
                th.printStackTrace(new PrintWriter(stringWriter));
                str = String.format(Locale.getDefault(), "%s: %s %s", "newrelic", str3, stringWriter);
            }
            logToAgent(LogLevel.valueOf(str2.toUpperCase()), str);
        }

        @Override // com.newrelic.agent.android.logging.Logger
        public void logAttributes(Map<String, Object> map) {
            Map<String, Object> mapValidate = this.validator.validate(map);
            String str = (String) mapValidate.getOrDefault("level", LogLevel.INFO.name());
            String str2 = (String) mapValidate.keySet().stream().map(new h(mapValidate, 1)).collect(Collectors.joining(",", "{", "}"));
            LogLevel logLevelValueOf = LogLevel.valueOf(str.toUpperCase());
            Locale.getDefault();
            logToAgent(logLevelValueOf, "newrelic: " + str2);
        }

        @Override // com.newrelic.agent.android.logging.Logger
        public void logThrowable(LogLevel logLevel, String str, Throwable th) {
            if (th == null) {
                logToAgent(logLevel, str);
                return;
            }
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            logToAgent(logLevel, String.format(Locale.getDefault(), "%s %s", str, stringWriter));
        }

        public void logToAgent(LogLevel logLevel, String str) {
            String strValidate = this.validator.validate(str);
            AgentLog agentLog = AgentLogManager.getAgentLog();
            int i2 = AnonymousClass2.$SwitchMap$com$newrelic$agent$android$logging$LogLevel[logLevel.ordinal()];
            if (i2 == 1) {
                agentLog.error(strValidate);
                return;
            }
            if (i2 == 2) {
                agentLog.warn(strValidate);
                return;
            }
            if (i2 == 3) {
                agentLog.info(strValidate);
            } else if (i2 == 4) {
                agentLog.verbose(strValidate);
            } else {
                if (i2 != 5) {
                    return;
                }
                agentLog.debug(strValidate);
            }
        }
    }

    public static LogLevel getLogLevel() {
        return logLevel;
    }

    public static int getLogLevelAsInt() {
        return logLevel.ordinal();
    }

    public static Logger getLogger() {
        return instance.get();
    }

    public static void initialize(File file, AgentConfiguration agentConfiguration) throws IOException {
        if (agentConfiguration.getLogReportingConfiguration().enabled) {
            setLogLevel(agentConfiguration.getLogReportingConfiguration().getLogLevel());
            LogReporter.initialize(file, agentConfiguration);
            LogReporter.getInstance().start();
            if (LogReporter.getInstance().isStarted()) {
                return;
            }
            agentLogger.log(LogLevel.ERROR, "LogReporting failed to initialize!");
        }
    }

    public static boolean isInitialized() {
        return LogReporter.getInstance() != null;
    }

    public static boolean isLevelEnabled(LogLevel logLevel2) {
        return logLevel.value >= logLevel2.value;
    }

    public static boolean isRemoteLoggingEnabled() {
        return FeatureFlag.featureEnabled(FeatureFlag.LogReporting) && LogLevel.NONE != getLogLevel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$validateLogData$0(String str, Object obj) {
    }

    public static void setLogLevel(String str) {
        setLogLevel(LogLevel.valueOf(str.toUpperCase()));
    }

    public static Logger setLogger(Logger logger) {
        instance.set(logger);
        return instance.get();
    }

    public static void shutdown() {
        if (isInitialized()) {
            LogReporter.getInstance().shutdown();
        }
    }

    public static Map<String, Object> validateLogData(MessageValidator messageValidator, Map<String, Object> map) {
        if (map != null) {
            map.forEach(new BiConsumer() { // from class: com.newrelic.agent.android.logging.g
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    LogReporting.lambda$validateLogData$0((String) obj, obj2);
                }
            });
        }
        return map;
    }

    public Map<String, Object> decorateLogData(MessageValidator messageValidator, Map<String, Object> map) {
        return map;
    }

    public static void setLogLevel(int i2) {
        logLevel = LogLevel.levels[i2];
    }

    public static void setLogLevel(LogLevel logLevel2) {
        logLevel = logLevel2;
    }
}
