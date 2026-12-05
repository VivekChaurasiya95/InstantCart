package com.newrelic.agent.android.sessionReplay.compose;

import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.w;
import androidx.compose.ui.graphics.z0;
import androidx.compose.ui.p;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.sessionReplay.internal.ReflectionBaseGetter;
import java.lang.reflect.Field;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.u;
import kotlin.v;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00130\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001c\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006!"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/compose/BackgroundNodeGetter;", "Lcom/newrelic/agent/android/sessionReplay/internal/ReflectionBaseGetter;", "<init>", "()V", "Landroidx/compose/ui/p;", "node", "Landroidx/compose/ui/graphics/a0;", "getColor-vNxB06k", "(Landroidx/compose/ui/p;)J", "getColor", "Landroidx/compose/ui/graphics/w;", "getBrush", "(Landroidx/compose/ui/p;)Landroidx/compose/ui/graphics/w;", "", "getAlpha", "(Landroidx/compose/ui/p;)F", "Landroidx/compose/ui/graphics/z0;", "getShape", "(Landroidx/compose/ui/p;)Landroidx/compose/ui/graphics/z0;", "", "areAllFieldsAvailable", "()Z", "", "", "getFieldAvailability", "()Ljava/util/Map;", "Ljava/lang/reflect/Field;", "colorField", "Ljava/lang/reflect/Field;", "brushField", "alphaField", "shapeField", "Companion", "android-agent_release"}, k = 1, mv = {1, 7, 1}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BackgroundNodeGetter extends ReflectionBaseGetter {

    @NotNull
    private static final String FIELD_ALPHA = "alpha";

    @NotNull
    private static final String FIELD_BRUSH = "brush";

    @NotNull
    private static final String FIELD_COLOR = "color";

    @NotNull
    private static final String FIELD_SHAPE = "shape";

    @NotNull
    private static final String TARGET_CLASS_NAME = "androidx.compose.foundation.BackgroundNode";
    private final Field alphaField;
    private final Field brushField;
    private final Field colorField;
    private final Field shapeField;
    public static final int $stable = 8;
    private static final AgentLog log = AgentLogManager.getAgentLog();

    public BackgroundNodeGetter() {
        super(TARGET_CLASS_NAME);
        this.colorField = getField("color");
        this.brushField = getField(FIELD_BRUSH);
        this.alphaField = getField(FIELD_ALPHA);
        this.shapeField = getField(FIELD_SHAPE);
    }

    public final boolean areAllFieldsAvailable() {
        return (this.colorField == null || this.brushField == null || this.alphaField == null || this.shapeField == null) ? false : true;
    }

    public final float getAlpha(@NotNull p node) {
        node.getClass();
        try {
            Field field = this.alphaField;
            Object fieldValue = field != null ? getFieldValue(field, node) : null;
            if (fieldValue instanceof Float) {
                return ((Number) fieldValue).floatValue();
            }
            if (fieldValue instanceof Number) {
                return ((Number) fieldValue).floatValue();
            }
            if (fieldValue != null) {
                log.debug("Alpha field value is not Float: ".concat(fieldValue.getClass().getSimpleName()));
            }
            return 1.0f;
        } catch (Exception e2) {
            log.warn("Error getting alpha from BackgroundNode: " + e2.getMessage());
            return 1.0f;
        }
    }

    public final w getBrush(@NotNull p node) {
        node.getClass();
        try {
            Field field = this.brushField;
            Object fieldValue = field != null ? getFieldValue(field, node) : null;
            if (fieldValue instanceof w) {
                return (w) fieldValue;
            }
            if (fieldValue != null) {
                log.debug("Brush field value is not Brush: ".concat(fieldValue.getClass().getSimpleName()));
            }
            return null;
        } catch (Exception e2) {
            log.warn("Error getting brush from BackgroundNode: " + e2.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: getColor-vNxB06k, reason: not valid java name */
    public final long m249getColorvNxB06k(@NotNull p node) {
        node.getClass();
        try {
            Field field = this.colorField;
            Object fieldValue = field != null ? getFieldValue(field, node) : null;
            if (fieldValue instanceof Long) {
                long jLongValue = ((Number) fieldValue).longValue();
                u uVar = v.b;
                int i2 = a0.f7016l;
                return jLongValue;
            }
            if (fieldValue instanceof v) {
                long j2 = ((v) fieldValue).f87598a;
                int i3 = a0.f7016l;
                return j2;
            }
            AgentLog agentLog = log;
            StringBuilder sb = new StringBuilder("Color field value is not Long/ULong: ");
            sb.append(fieldValue != null ? fieldValue.getClass().getSimpleName() : null);
            agentLog.debug(sb.toString());
            int i4 = a0.f7016l;
            return a0.f7015k;
        } catch (Exception e2) {
            log.warn("Error getting color from BackgroundNode: " + e2.getMessage());
            int i5 = a0.f7016l;
            return a0.f7015k;
        }
    }

    @NotNull
    public final Map<String, Boolean> getFieldAvailability() {
        return p0.g(new Pair("color", Boolean.valueOf(this.colorField != null)), new Pair(FIELD_BRUSH, Boolean.valueOf(this.brushField != null)), new Pair(FIELD_ALPHA, Boolean.valueOf(this.alphaField != null)), new Pair(FIELD_SHAPE, Boolean.valueOf(this.shapeField != null)));
    }

    public final z0 getShape(@NotNull p node) {
        node.getClass();
        try {
            Field field = this.shapeField;
            Object fieldValue = field != null ? getFieldValue(field, node) : null;
            if (fieldValue instanceof z0) {
                return (z0) fieldValue;
            }
            if (fieldValue != null) {
                log.debug("Shape field value is not Shape: ".concat(fieldValue.getClass().getSimpleName()));
            }
            return null;
        } catch (Exception e2) {
            log.warn("Error getting shape from BackgroundNode: " + e2.getMessage());
            return null;
        }
    }
}
