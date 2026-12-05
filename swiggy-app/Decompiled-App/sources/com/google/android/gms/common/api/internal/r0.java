package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.api.Status;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public final class r0 extends com.google.android.gms.common.api.u implements com.google.android.gms.common.api.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r0 f20665a = null;
    public final Object b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakReference f20666c;

    public r0(WeakReference weakReference) {
        com.google.android.gms.common.internal.c0.j(weakReference, "GoogleApiClient reference must not be null");
        this.f20666c = weakReference;
        com.google.android.gms.common.api.n nVar = (com.google.android.gms.common.api.n) weakReference.get();
        new q0(this, nVar != null ? ((f0) nVar).b.getLooper() : Looper.getMainLooper());
    }

    public final void a(Status status) {
        synchronized (this.b) {
            synchronized (this.b) {
            }
        }
    }
}
