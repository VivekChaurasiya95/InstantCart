package com.newrelic.agent.android.logging;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface Logger {
    public static final String TAG = "newrelic";

    /* JADX INFO: renamed from: com.newrelic.agent.android.logging.Logger$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    public static /* synthetic */ class AnonymousClass1 {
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

    default boolean isLevelEnabled(LogLevel logLevel) {
        return LogReporting.isLevelEnabled(logLevel);
    }

    default void log(LogLevel logLevel, String str) {
        if (LogReporting.isLevelEnabled(logLevel)) {
            AgentLog agentLog = AgentLogManager.getAgentLog();
            int i2 = AnonymousClass1.$SwitchMap$com$newrelic$agent$android$logging$LogLevel[logLevel.ordinal()];
            if (i2 == 1) {
                agentLog.error(str);
                return;
            }
            if (i2 == 2) {
                agentLog.warn(str);
                return;
            }
            if (i2 == 3) {
                agentLog.info(str);
            } else if (i2 == 4) {
                agentLog.verbose(str);
            } else {
                if (i2 != 5) {
                    return;
                }
                agentLog.debug(str);
            }
        }
    }

    default void logAll(Throwable th, Map<String, Object> map) {
    }

    default void logAttributes(Map<String, Object> map) {
    }

    default void logThrowable(LogLevel logLevel, String str, Throwable th) {
    }
}
