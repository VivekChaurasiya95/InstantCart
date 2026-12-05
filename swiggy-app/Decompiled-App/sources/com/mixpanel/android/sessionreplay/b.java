package com.mixpanel.android.sessionreplay;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.mixpanel.android.sessionreplay.logging.LogLevel;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.Unit;
import kotlin.k;
import kotlinx.coroutines.m;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f23623a;

    public b(m mVar) {
        this.f23623a = mVar;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(LifecycleOwner lifecycleOwner) {
        lifecycleOwner.getClass();
        ProcessLifecycleOwner.INSTANCE.get().getLifecycle().removeObserver(this);
        ArrayList arrayList = com.mixpanel.android.sessionreplay.logging.a.f23646a;
        com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.INFO, "App entered foreground, continuing initialization");
        k kVar = Result.b;
        this.f23623a.resumeWith(Unit.f87273a);
    }
}
