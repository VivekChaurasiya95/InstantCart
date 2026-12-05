package com.newrelic.agent.android.instrumentation;

import androidx.compose.runtime.c0;
import androidx.compose.runtime.d0;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.navigation.e0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Landroidx/navigation/e0;", "withNewRelicNavigationListener", "(Landroidx/navigation/e0;Landroidx/compose/runtime/m;I)Landroidx/navigation/e0;", "android-agent_release"}, k = 2, mv = {1, 7, 1}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ComposeNavigationInstrumentationKt {
    @NotNull
    public static final e0 withNewRelicNavigationListener(@NotNull final e0 e0Var, m mVar, int i2) {
        e0Var.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.k0(1879226485);
        final Lifecycle lifecycle = ((LifecycleOwner) i0Var.k(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner())).getLifecycle();
        lifecycle.getClass();
        j.d(lifecycle, e0Var, new Function1<d0, c0>() { // from class: com.newrelic.agent.android.instrumentation.ComposeNavigationInstrumentationKt.withNewRelicNavigationListener.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final c0 invoke(@NotNull d0 d0Var) {
                d0Var.getClass();
                final MeasureNavigationObserver measureNavigationObserver = new MeasureNavigationObserver(e0Var);
                lifecycle.addObserver(measureNavigationObserver);
                final Lifecycle lifecycle2 = lifecycle;
                return new c0() { // from class: com.newrelic.agent.android.instrumentation.ComposeNavigationInstrumentationKt$withNewRelicNavigationListener$1$invoke$$inlined$onDispose$1
                    @Override // androidx.compose.runtime.c0
                    public void dispose() {
                        measureNavigationObserver.dispose();
                        lifecycle2.removeObserver(measureNavigationObserver);
                    }
                };
            }
        }, i0Var);
        i0Var.s(false);
        return e0Var;
    }
}
