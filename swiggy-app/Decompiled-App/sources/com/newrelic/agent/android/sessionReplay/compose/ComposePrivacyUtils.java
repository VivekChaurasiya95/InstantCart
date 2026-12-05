package com.newrelic.agent.android.sessionReplay.compose;

import androidx.compose.ui.semantics.o;
import androidx.compose.ui.semantics.t;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/compose/ComposePrivacyUtils;", "", "<init>", "()V", "Landroidx/compose/ui/semantics/t;", "node", "", "getEffectivePrivacyTag", "(Landroidx/compose/ui/semantics/t;)Ljava/lang/String;", "", "hasBlockedAncestor", "(Landroidx/compose/ui/semantics/t;)Z", "android-agent_release"}, k = 1, mv = {1, 7, 1}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ComposePrivacyUtils {
    public static final int $stable = 0;

    @NotNull
    public static final ComposePrivacyUtils INSTANCE = new ComposePrivacyUtils();

    private ComposePrivacyUtils() {
    }

    @NotNull
    public final String getEffectivePrivacyTag(@NotNull t node) {
        node.getClass();
        String str = (String) o.e(node.k(), NewRelicSemanticsPropertiesKt.NewRelicPrivacyKey);
        return (str == null || str.length() == 0) ? "" : str;
    }

    public final boolean hasBlockedAncestor(@NotNull t node) {
        node.getClass();
        while (node != null) {
            if (ComposeSessionReplayConstants.PrivacyTags.BLOCK.equals((String) o.e(node.k(), NewRelicSemanticsPropertiesKt.NewRelicPrivacyKey))) {
                return true;
            }
            node = node.l();
        }
        return false;
    }
}
