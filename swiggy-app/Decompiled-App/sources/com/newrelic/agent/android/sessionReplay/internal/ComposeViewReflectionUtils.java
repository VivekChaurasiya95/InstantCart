package com.newrelic.agent.android.sessionReplay.internal;

import android.view.View;
import androidx.compose.ui.platform.u;
import androidx.compose.ui.semantics.t;
import androidx.compose.ui.semantics.v;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0012\u001a\n \u0011*\u0004\u0018\u00010\u00100\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/internal/ComposeViewReflectionUtils;", "", "<init>", "()V", "Landroid/view/View;", "view", "Landroidx/compose/ui/semantics/v;", "getSemanticsOwnerFromView", "(Landroid/view/View;)Landroidx/compose/ui/semantics/v;", "semanticsOwner", "Landroidx/compose/ui/semantics/t;", "getUnmergedRootSemanticsNode", "(Landroidx/compose/ui/semantics/v;)Landroidx/compose/ui/semantics/t;", "", "isAndroidComposeView", "(Landroid/view/View;)Z", "Lcom/newrelic/agent/android/logging/AgentLog;", "kotlin.jvm.PlatformType", "log", "Lcom/newrelic/agent/android/logging/AgentLog;", "android-agent_release"}, k = 1, mv = {1, 7, 1}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ComposeViewReflectionUtils {

    @NotNull
    public static final ComposeViewReflectionUtils INSTANCE = new ComposeViewReflectionUtils();
    private static final AgentLog log = AgentLogManager.getAgentLog();
    public static final int $stable = 8;

    private ComposeViewReflectionUtils() {
    }

    public final v getSemanticsOwnerFromView(@NotNull View view) {
        view.getClass();
        try {
            Class cls = u.u2;
            if (u.class.isInstance(view)) {
                Object objInvoke = u.class.getMethod("getSemanticsOwner", null).invoke(view, null);
                if (objInvoke instanceof v) {
                    return (v) objInvoke;
                }
            }
        } catch (ClassNotFoundException e2) {
            log.warn("AndroidComposeView class not found. Compose may not be available: " + e2.getMessage());
        } catch (NoSuchMethodException e3) {
            log.warn("getSemanticsOwner method not found on AndroidComposeView: " + e3.getMessage());
        } catch (Exception e4) {
            log.error("Error getting SemanticsOwner from AndroidComposeView", e4);
        }
        return null;
    }

    public final t getUnmergedRootSemanticsNode(@NotNull v semanticsOwner) {
        semanticsOwner.getClass();
        try {
            Object objInvoke = semanticsOwner.getClass().getMethod("getUnmergedRootSemanticsNode", null).invoke(semanticsOwner, null);
            if (objInvoke instanceof t) {
                return (t) objInvoke;
            }
        } catch (NoSuchMethodException e2) {
            log.warn("getUnmergedRootSemanticsNode method not found on SemanticsOwner: " + e2.getMessage());
        } catch (Exception e3) {
            log.error("Error getting unmerged root SemanticsNode", e3);
        }
        return null;
    }

    public final boolean isAndroidComposeView(@NotNull View view) {
        view.getClass();
        try {
            Class cls = u.u2;
            return u.class.isInstance(view);
        } catch (ClassNotFoundException unused) {
            return false;
        } catch (Exception e2) {
            log.error("Error checking if view is AndroidComposeView", e2);
            return false;
        }
    }
}
