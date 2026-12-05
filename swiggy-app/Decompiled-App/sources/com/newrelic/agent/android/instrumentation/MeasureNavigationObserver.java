package com.newrelic.agent.android.instrumentation;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.navigation.a0;
import androidx.navigation.internal.h;
import androidx.navigation.l;
import androidx.navigation.p;
import androidx.navigation.q;
import com.newrelic.agent.android.analytics.AnalyticsControllerImpl;
import com.newrelic.agent.android.sessionReplay.SessionReplay;
import com.payu.threeDS2.constants.LoggingConstants;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.o0;
import kotlin.collections.r;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/newrelic/agent/android/instrumentation/MeasureNavigationObserver;", "Landroidx/lifecycle/LifecycleEventObserver;", "Landroidx/navigation/q;", "navController", "<init>", "(Landroidx/navigation/q;)V", "Landroidx/lifecycle/LifecycleOwner;", "source", "Landroidx/lifecycle/Lifecycle$Event;", LoggingConstants.THREE_DS_EVENT, "", "onStateChanged", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V", "dispose", "()V", "Landroidx/navigation/q;", "Landroidx/navigation/p;", "destinationChangedListener", "Landroidx/navigation/p;", "android-agent_release"}, k = 1, mv = {1, 7, 1}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class MeasureNavigationObserver implements LifecycleEventObserver {

    @NotNull
    private final p destinationChangedListener;

    @NotNull
    private final q navController;

    public MeasureNavigationObserver(@NotNull q qVar) {
        qVar.getClass();
        this.navController = qVar;
        this.destinationChangedListener = new p() { // from class: com.newrelic.agent.android.instrumentation.MeasureNavigationObserver$destinationChangedListener$1
            @Override // androidx.navigation.p
            public final void onDestinationChanged(@NotNull q qVar2, @NotNull a0 a0Var, Bundle bundle) {
                String str;
                qVar2.getClass();
                a0Var.getClass();
                a0 a0VarG = qVar2.b.g();
                if (a0VarG == null || (str = a0VarG.b.f11042f) == null) {
                    return;
                }
                SessionReplay.setTakeFullSnapshot(true);
                AnalyticsControllerImpl.getInstance().recordBreadcrumb("screen_name: ".concat(str), o0.b(new Pair("event_type", "navigation")));
            }
        };
    }

    public final void dispose() {
        q qVar = this.navController;
        p pVar = this.destinationChangedListener;
        qVar.getClass();
        pVar.getClass();
        h hVar = qVar.b;
        hVar.getClass();
        hVar.o.remove(pVar);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(@NotNull LifecycleOwner source, @NotNull Lifecycle.Event event) {
        source.getClass();
        event.getClass();
        if (event != Lifecycle.Event.ON_RESUME) {
            if (event == Lifecycle.Event.ON_PAUSE) {
                q qVar = this.navController;
                p pVar = this.destinationChangedListener;
                qVar.getClass();
                pVar.getClass();
                h hVar = qVar.b;
                hVar.getClass();
                hVar.o.remove(pVar);
                return;
            }
            return;
        }
        q qVar2 = this.navController;
        p pVar2 = this.destinationChangedListener;
        qVar2.getClass();
        pVar2.getClass();
        h hVar2 = qVar2.b;
        hVar2.getClass();
        hVar2.o.add(pVar2);
        r rVar = hVar2.f11029f;
        if (rVar.isEmpty()) {
            return;
        }
        l lVar = (l) rVar.last();
        pVar2.onDestinationChanged(hVar2.f11025a, lVar.b, lVar.f11055h.a());
    }
}
