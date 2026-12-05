package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzdq;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zzdq f21317a;
    public final /* synthetic */ AppMeasurementDynamiteService b;

    public a(AppMeasurementDynamiteService appMeasurementDynamiteService, zzdq zzdqVar) {
        this.b = appMeasurementDynamiteService;
        this.f21317a = zzdqVar;
    }

    @Override // com.google.android.gms.measurement.internal.w1
    public final void onEvent(String str, String str2, Bundle bundle, long j2) {
        try {
            this.f21317a.zza(str, str2, bundle, j2);
        } catch (RemoteException e2) {
            f1 f1Var = this.b.f21316a;
            if (f1Var != null) {
                h0 h0Var = f1Var.f21418i;
                f1.d(h0Var);
                h0Var.f21446j.c("Event listener threw exception", e2);
            }
        }
    }
}
