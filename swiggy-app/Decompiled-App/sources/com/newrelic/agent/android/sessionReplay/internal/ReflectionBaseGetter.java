package com.newrelic.agent.android.sessionReplay.internal;

import com.airbnb.lottie.compose.a;
import com.newrelic.agent.android.agentdata.HexAttribute;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import java.lang.reflect.Field;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0017\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u0003H\u0004J\u0006\u0010\f\u001a\u00020\u0003J\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001J\u0016\u0010\u0011\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00062\u0006\u0010\u0012\u001a\u00020\u0003H\u0002J\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u0001*\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0004R\u001a\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0006X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/internal/ReflectionBaseGetter;", "", "targetClassName", "", "(Ljava/lang/String;)V", "targetClass", "Ljava/lang/Class;", "getTargetClass", "()Ljava/lang/Class;", "getField", "Ljava/lang/reflect/Field;", "fieldName", "getTargetClassName", "isAvailable", "", "isInstance", "obj", "loadClass", HexAttribute.HEX_ATTR_CLASS_NAME, "getFieldValue", "instance", "Companion", "android-agent_release"}, k = 1, mv = {1, 7, 1}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class ReflectionBaseGetter {
    private final Class<?> targetClass;

    @NotNull
    private final String targetClassName;
    public static final int $stable = 8;
    private static final AgentLog log = AgentLogManager.getAgentLog();

    public ReflectionBaseGetter(@NotNull String str) {
        str.getClass();
        this.targetClassName = str;
        this.targetClass = loadClass(str);
    }

    private final Class<?> loadClass(String className) {
        try {
            return Class.forName(className);
        } catch (ClassNotFoundException unused) {
            a.y("Class not found: ", className, " (may not be available in this Compose version)", log);
            return null;
        } catch (Exception e2) {
            AgentLog agentLog = log;
            StringBuilder sbV = w.v("Error loading class: ", className, ComposeSessionReplayConstants.Formats.COLON_SPACE);
            sbV.append(e2.getMessage());
            agentLog.warn(sbV.toString());
            return null;
        }
    }

    public final Field getField(@NotNull String fieldName) {
        fieldName.getClass();
        Class<?> cls = this.targetClass;
        if (cls == null) {
            return null;
        }
        try {
            Field declaredField = cls.getDeclaredField(fieldName);
            declaredField.setAccessible(true);
            return declaredField;
        } catch (NoSuchFieldException unused) {
            AgentLog agentLog = log;
            StringBuilder sbV = w.v("Field '", fieldName, "' not found in ");
            sbV.append(cls.getSimpleName());
            sbV.append(" (may have been renamed/removed)");
            agentLog.debug(sbV.toString());
            return null;
        } catch (SecurityException e2) {
            AgentLog agentLog2 = log;
            StringBuilder sbV2 = w.v("Security exception accessing field '", fieldName, "' in ");
            sbV2.append(cls.getSimpleName());
            sbV2.append(ComposeSessionReplayConstants.Formats.COLON_SPACE);
            sbV2.append(e2.getMessage());
            agentLog2.warn(sbV2.toString());
            return null;
        } catch (Exception e3) {
            AgentLog agentLog3 = log;
            StringBuilder sbV3 = w.v("Error getting field '", fieldName, "' from ");
            sbV3.append(cls.getSimpleName());
            sbV3.append(ComposeSessionReplayConstants.Formats.COLON_SPACE);
            sbV3.append(e3.getMessage());
            agentLog3.warn(sbV3.toString());
            return null;
        }
    }

    public final Object getFieldValue(@NotNull Field field, Object obj) {
        field.getClass();
        if (obj == null) {
            return null;
        }
        try {
            return field.get(obj);
        } catch (IllegalAccessException e2) {
            log.warn("Cannot access field '" + field.getName() + "': " + e2.getMessage());
            return null;
        } catch (IllegalArgumentException e3) {
            log.warn("Invalid argument for field '" + field.getName() + "': " + e3.getMessage());
            return null;
        } catch (Exception e4) {
            log.warn("Error getting field value '" + field.getName() + "': " + e4.getMessage());
            return null;
        }
    }

    public final Class<?> getTargetClass() {
        return this.targetClass;
    }

    @NotNull
    public final String getTargetClassName() {
        Class<?> cls = this.targetClass;
        String simpleName = cls != null ? cls.getSimpleName() : null;
        return simpleName == null ? "Unknown" : simpleName;
    }

    public final boolean isAvailable() {
        return this.targetClass != null;
    }

    public final boolean isInstance(Object obj) {
        Class<?> cls;
        if (obj == null || (cls = this.targetClass) == null) {
            return false;
        }
        return cls.isInstance(obj);
    }
}
