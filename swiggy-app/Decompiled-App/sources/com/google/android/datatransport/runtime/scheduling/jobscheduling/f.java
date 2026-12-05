package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import androidx.camera.camera2.internal.r0;
import androidx.camera.core.b0;
import androidx.work.impl.model.z;
import com.google.android.datatransport.cct.internal.t;
import com.google.android.datatransport.runtime.j;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f16795a;
    public final /* synthetic */ j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f16796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f16797d;

    public /* synthetic */ f(t tVar, j jVar, int i2, Runnable runnable) {
        this.f16795a = tVar;
        this.b = jVar;
        this.f16796c = i2;
        this.f16797d = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j jVar = this.b;
        int i2 = this.f16796c;
        Runnable runnable = this.f16797d;
        t tVar = this.f16795a;
        com.google.android.datatransport.runtime.scheduling.persistence.j jVar2 = (com.google.android.datatransport.runtime.scheduling.persistence.j) tVar.f16685f;
        int i3 = 1;
        try {
            com.google.android.datatransport.runtime.scheduling.persistence.j jVar3 = (com.google.android.datatransport.runtime.scheduling.persistence.j) tVar.f16682c;
            Objects.requireNonNull(jVar3);
            jVar2.r(new b0(jVar3, 14));
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) tVar.f16681a).getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                jVar2.r(new r0(tVar, jVar, i2, i3));
            } else {
                tVar.a(jVar, i2);
            }
        } catch (SynchronizationException unused) {
            ((z) tVar.f16683d).L(jVar, i2 + 1, false);
        } finally {
            runnable.run();
        }
    }
}
