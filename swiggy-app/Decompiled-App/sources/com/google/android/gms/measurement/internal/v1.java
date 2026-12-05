package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzdt;

/* JADX INFO: loaded from: classes4.dex */
public final class v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f21681a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f21682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f21683d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Boolean f21684e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f21685f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final zzdt f21686g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f21687h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Long f21688i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f21689j;

    public v1(Context context, zzdt zzdtVar, Long l2) {
        this.f21687h = true;
        com.google.android.gms.common.internal.c0.i(context);
        Context applicationContext = context.getApplicationContext();
        com.google.android.gms.common.internal.c0.i(applicationContext);
        this.f21681a = applicationContext;
        this.f21688i = l2;
        if (zzdtVar != null) {
            this.f21686g = zzdtVar;
            this.b = zzdtVar.zzf;
            this.f21682c = zzdtVar.zze;
            this.f21683d = zzdtVar.zzd;
            this.f21687h = zzdtVar.zzc;
            this.f21685f = zzdtVar.zzb;
            this.f21689j = zzdtVar.zzh;
            Bundle bundle = zzdtVar.zzg;
            if (bundle != null) {
                this.f21684e = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
