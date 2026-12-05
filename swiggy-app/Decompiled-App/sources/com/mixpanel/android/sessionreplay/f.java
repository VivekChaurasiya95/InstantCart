package com.mixpanel.android.sessionreplay;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.mixpanel.android.sessionreplay.logging.LogLevel;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f23627a;

    public f(h hVar) {
        this.f23627a = hVar;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(LifecycleOwner lifecycleOwner) {
        lifecycleOwner.getClass();
        h hVar = this.f23627a;
        com.mixpanel.android.sessionreplay.models.d dVar = hVar.f23630c;
        boolean z = dVar.f23656c;
        double d2 = dVar.f23657d;
        if (!z) {
            ArrayList arrayList = com.mixpanel.android.sessionreplay.logging.a.f23646a;
            com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.INFO, "Session replay auto-start recording is disabled.");
            return;
        }
        ArrayList arrayList2 = com.mixpanel.android.sessionreplay.logging.a.f23646a;
        com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.INFO, "Session replay auto-start recording is enabled. Sampling rate: " + d2 + "%");
        Double dValueOf = Double.valueOf(d2);
        if (d2 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            dValueOf = null;
        }
        if (dValueOf != null) {
            hVar.e(dValueOf.doubleValue());
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(LifecycleOwner lifecycleOwner) {
        lifecycleOwner.getClass();
        h hVar = this.f23627a;
        hVar.f();
        hVar.f23634g.b(new androidx.navigationevent.compose.c(13));
    }
}
