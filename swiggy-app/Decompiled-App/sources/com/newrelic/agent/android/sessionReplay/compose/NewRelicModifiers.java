package com.newrelic.agent.android.sessionReplay.compose;

import androidx.compose.ui.q;
import androidx.compose.ui.semantics.b0;
import androidx.compose.ui.semantics.r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\u0007\u001a\u00020\u0004*\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\u0011\u0010\b\u001a\u00020\u0004*\u00020\u0004¢\u0006\u0004\b\b\u0010\u0006J\u0019\u0010\u000b\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/compose/NewRelicModifiers;", "", "<init>", "()V", "Landroidx/compose/ui/q;", "newRelicMask", "(Landroidx/compose/ui/q;)Landroidx/compose/ui/q;", "newRelicUnmask", "newRelicBlock", "", "privacyValue", "newRelicPrivacy", "(Landroidx/compose/ui/q;Ljava/lang/String;)Landroidx/compose/ui/q;", "android-agent_release"}, k = 1, mv = {1, 7, 1}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NewRelicModifiers {
    public static final int $stable = 0;

    @NotNull
    public static final NewRelicModifiers INSTANCE = new NewRelicModifiers();

    private NewRelicModifiers() {
    }

    @NotNull
    public final q newRelicBlock(@NotNull q qVar) {
        qVar.getClass();
        return r.b(qVar, false, new Function1<b0, Unit>() { // from class: com.newrelic.agent.android.sessionReplay.compose.NewRelicModifiers.newRelicBlock.1
            public final void invoke(@NotNull b0 b0Var) {
                b0Var.getClass();
                NewRelicSemanticsPropertiesKt.setNewRelicPrivacy(b0Var, ComposeSessionReplayConstants.PrivacyTags.BLOCK);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((b0) obj);
                return Unit.f87273a;
            }
        });
    }

    @NotNull
    public final q newRelicMask(@NotNull q qVar) {
        qVar.getClass();
        return r.b(qVar, false, new Function1<b0, Unit>() { // from class: com.newrelic.agent.android.sessionReplay.compose.NewRelicModifiers.newRelicMask.1
            public final void invoke(@NotNull b0 b0Var) {
                b0Var.getClass();
                NewRelicSemanticsPropertiesKt.setNewRelicPrivacy(b0Var, ComposeSessionReplayConstants.PrivacyTags.MASK);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((b0) obj);
                return Unit.f87273a;
            }
        });
    }

    @NotNull
    public final q newRelicPrivacy(@NotNull q qVar, @NotNull final String str) {
        qVar.getClass();
        str.getClass();
        return r.b(qVar, false, new Function1<b0, Unit>() { // from class: com.newrelic.agent.android.sessionReplay.compose.NewRelicModifiers.newRelicPrivacy.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(@NotNull b0 b0Var) {
                b0Var.getClass();
                NewRelicSemanticsPropertiesKt.setNewRelicPrivacy(b0Var, str);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((b0) obj);
                return Unit.f87273a;
            }
        });
    }

    @NotNull
    public final q newRelicUnmask(@NotNull q qVar) {
        qVar.getClass();
        return r.b(qVar, false, new Function1<b0, Unit>() { // from class: com.newrelic.agent.android.sessionReplay.compose.NewRelicModifiers.newRelicUnmask.1
            public final void invoke(@NotNull b0 b0Var) {
                b0Var.getClass();
                NewRelicSemanticsPropertiesKt.setNewRelicPrivacy(b0Var, ComposeSessionReplayConstants.PrivacyTags.UNMASK);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((b0) obj);
                return Unit.f87273a;
            }
        });
    }
}
