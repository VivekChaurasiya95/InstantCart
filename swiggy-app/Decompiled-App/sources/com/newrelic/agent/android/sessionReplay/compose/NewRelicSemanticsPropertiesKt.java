package com.newrelic.agent.android.sessionReplay.compose;

import androidx.compose.ui.semantics.a0;
import androidx.compose.ui.semantics.b0;
import androidx.compose.ui.semantics.y;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\"\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0003\"/\u0010\u000b\u001a\u00020\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00018F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Landroidx/compose/ui/semantics/a0;", "", "NewRelicPrivacyKey", "Landroidx/compose/ui/semantics/a0;", "Landroidx/compose/ui/semantics/b0;", "<set-?>", "newRelicPrivacy$delegate", "getNewRelicPrivacy", "(Landroidx/compose/ui/semantics/b0;)Ljava/lang/String;", "setNewRelicPrivacy", "(Landroidx/compose/ui/semantics/b0;Ljava/lang/String;)V", "newRelicPrivacy", "android-agent_release"}, k = 2, mv = {1, 7, 1}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NewRelicSemanticsPropertiesKt {
    static final /* synthetic */ k[] $$delegatedProperties;

    @NotNull
    public static final a0 NewRelicPrivacyKey;

    @NotNull
    private static final a0 newRelicPrivacy$delegate;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(NewRelicSemanticsPropertiesKt.class, "newRelicPrivacy", "getNewRelicPrivacy(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1);
        q.f87457a.getClass();
        $$delegatedProperties = new k[]{mutablePropertyReference1Impl};
        a0 a0Var = new a0(ComposeSessionReplayConstants.SemanticsKeys.NEW_RELIC_PRIVACY);
        NewRelicPrivacyKey = a0Var;
        newRelicPrivacy$delegate = a0Var;
    }

    @NotNull
    public static final String getNewRelicPrivacy(@NotNull b0 b0Var) {
        b0Var.getClass();
        a0 a0Var = newRelicPrivacy$delegate;
        k kVar = $$delegatedProperties[0];
        a0Var.getClass();
        k[] kVarArr = y.f8268a;
        throw new UnsupportedOperationException("You cannot retrieve a semantics property directly - use one of the SemanticsConfiguration.getOr* methods instead");
    }

    public static final void setNewRelicPrivacy(@NotNull b0 b0Var, @NotNull String str) {
        b0Var.getClass();
        str.getClass();
        a0 a0Var = newRelicPrivacy$delegate;
        k kVar = $$delegatedProperties[0];
        a0Var.getClass();
        b0Var.a(a0Var, str);
    }
}
