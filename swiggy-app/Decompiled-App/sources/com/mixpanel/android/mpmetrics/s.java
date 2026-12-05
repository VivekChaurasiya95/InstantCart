package com.mixpanel.android.mpmetrics;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: loaded from: classes4.dex */
public final class s implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Lifecycle f23555a;
    public final /* synthetic */ t b;

    public s(t tVar, Lifecycle lifecycle) {
        this.b = tVar;
        this.f23555a = lifecycle;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(LifecycleOwner lifecycleOwner) {
        this.f23555a.removeObserver(this);
        this.b.n.set(true);
    }
}
