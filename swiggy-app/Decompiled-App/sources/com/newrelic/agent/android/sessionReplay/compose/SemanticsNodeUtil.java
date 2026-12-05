package com.newrelic.agent.android.sessionReplay.compose;

import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.z0;
import androidx.compose.ui.p;
import androidx.compose.ui.q;
import androidx.compose.ui.semantics.t;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.lang.reflect.Field;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.u;
import kotlin.v;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/compose/SemanticsNodeUtil;", "", "()V", "Companion", "android-agent_release"}, k = 1, mv = {1, 7, 1}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SemanticsNodeUtil {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<BackgroundNodeGetter> backgroundNodeGetter$delegate = LazyKt.lazy(new Function0<BackgroundNodeGetter>() { // from class: com.newrelic.agent.android.sessionReplay.compose.SemanticsNodeUtil$Companion$backgroundNodeGetter$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final BackgroundNodeGetter invoke() {
            return new BackgroundNodeGetter();
        }
    });

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0005\u001a\u00020\u000e¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cR\u001b\u0010 \u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u001c¨\u0006!"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/compose/SemanticsNodeUtil$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/semantics/t;", "node", "", "isNodePositionUnAvailable", "(Landroidx/compose/ui/semantics/t;)Z", "Landroidx/compose/ui/q;", "modifier", "", "getBackgroundColor", "(Landroidx/compose/ui/q;)Ljava/lang/String;", "Landroidx/compose/ui/p;", "getBackgroundColorFromNode", "(Landroidx/compose/ui/p;)Ljava/lang/String;", "", "getBackgroundAlpha", "(Landroidx/compose/ui/p;)F", "hasGradientBackground", "(Landroidx/compose/ui/p;)Z", "hasVisibleBackground", "Landroidx/compose/ui/graphics/z0;", "getBackgroundShape", "(Landroidx/compose/ui/p;)Landroidx/compose/ui/graphics/z0;", "Lcom/newrelic/agent/android/sessionReplay/compose/BackgroundNodeGetter;", "getBackgroundGetter", "()Lcom/newrelic/agent/android/sessionReplay/compose/BackgroundNodeGetter;", "backgroundNodeGetter$delegate", "Lkotlin/Lazy;", "getBackgroundNodeGetter", "backgroundNodeGetter", "android-agent_release"}, k = 1, mv = {1, 7, 1}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final BackgroundNodeGetter getBackgroundNodeGetter() {
            return (BackgroundNodeGetter) SemanticsNodeUtil.backgroundNodeGetter$delegate.getF87262a();
        }

        public final float getBackgroundAlpha(@NotNull p node) {
            node.getClass();
            try {
                if (getBackgroundNodeGetter().isInstance(node)) {
                    return getBackgroundNodeGetter().getAlpha(node);
                }
                return 1.0f;
            } catch (Exception e2) {
                e2.printStackTrace();
                return 1.0f;
            }
        }

        public final String getBackgroundColor(q modifier) throws ClassNotFoundException {
            try {
                Field declaredField = Class.forName("androidx.compose.foundation.o").getDeclaredField("color");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(modifier);
                obj.getClass();
                long jLongValue = ((Long) obj).longValue();
                u uVar = v.b;
                int i2 = a0.f7016l;
                String hexString = Integer.toHexString(i0.o(jLongValue));
                return hexString.length() > 2 ? hexString.substring(2) : ComposeSessionReplayConstants.Defaults.DEFAULT_BACKGROUND_COLOR;
            } catch (IllegalAccessException e2) {
                e2.printStackTrace();
                return null;
            } catch (NoSuchFieldException e3) {
                e3.printStackTrace();
                return null;
            }
        }

        public final String getBackgroundColorFromNode(@NotNull p node) {
            node.getClass();
            try {
                if (!getBackgroundNodeGetter().isInstance(node)) {
                    return null;
                }
                long jM249getColorvNxB06k = getBackgroundNodeGetter().m249getColorvNxB06k(node);
                int i2 = a0.f7016l;
                if (!a0.d(jM249getColorvNxB06k, a0.f7015k)) {
                    String hexString = Integer.toHexString(i0.o(jM249getColorvNxB06k));
                    return hexString.length() > 2 ? hexString.substring(2) : ComposeSessionReplayConstants.Defaults.DEFAULT_BACKGROUND_COLOR;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            return null;
        }

        @NotNull
        public final BackgroundNodeGetter getBackgroundGetter() {
            return getBackgroundNodeGetter();
        }

        public final z0 getBackgroundShape(@NotNull p node) {
            node.getClass();
            try {
                if (getBackgroundNodeGetter().isInstance(node)) {
                    return getBackgroundNodeGetter().getShape(node);
                }
                return null;
            } catch (Exception e2) {
                e2.printStackTrace();
                return null;
            }
        }

        public final boolean hasGradientBackground(@NotNull p node) {
            node.getClass();
            try {
                return getBackgroundNodeGetter().isInstance(node) && getBackgroundNodeGetter().getBrush(node) != null;
            } catch (Exception e2) {
                e2.printStackTrace();
                return false;
            }
        }

        public final boolean hasVisibleBackground(@NotNull p node) {
            node.getClass();
            try {
                if (!getBackgroundNodeGetter().isInstance(node) || getBackgroundNodeGetter().getAlpha(node) == b.DEFAULT_ASPECT_RATIO) {
                    return false;
                }
                if (getBackgroundNodeGetter().getBrush(node) != null) {
                    return true;
                }
                long jM249getColorvNxB06k = getBackgroundNodeGetter().m249getColorvNxB06k(node);
                int i2 = a0.f7016l;
                return (a0.d(jM249getColorvNxB06k, a0.f7015k) || a0.d(jM249getColorvNxB06k, a0.f7014j)) ? false : true;
            } catch (Exception e2) {
                e2.printStackTrace();
                return false;
            }
        }

        public final boolean isNodePositionUnAvailable(@NotNull t node) {
            node.getClass();
            return androidx.compose.ui.geometry.b.b(node.m(), 0L) && t.j(7, node).isEmpty();
        }

        private Companion() {
        }
    }
}
