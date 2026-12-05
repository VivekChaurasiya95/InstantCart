package com.google.android.gms.internal.measurement;

import android.net.Uri;
import com.google.common.base.j;
import defpackage.e;

/* JADX INFO: loaded from: classes4.dex */
public final class zziz {
    final String zza;
    final Uri zzb;
    final String zzc;
    final String zzd;
    final boolean zze;
    final boolean zzf;
    final boolean zzg;
    final j zzh;
    private final boolean zzi;

    private zziz(String str, Uri uri, String str2, String str3, boolean z, boolean z2, boolean z3, boolean z4, j jVar) {
        this.zza = str;
        this.zzb = uri;
        this.zzc = str2;
        this.zzd = str3;
        this.zze = z;
        this.zzf = z2;
        this.zzi = z3;
        this.zzg = z4;
        this.zzh = jVar;
    }

    public final zziz zza() {
        return new zziz(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, true, this.zzg, this.zzh);
    }

    public final zziz zzb() {
        if (!this.zzc.isEmpty()) {
            e.f("Cannot set GServices prefix and skip GServices");
            return null;
        }
        j jVar = this.zzh;
        if (jVar == null) {
            return new zziz(this.zza, this.zzb, this.zzc, this.zzd, true, this.zzf, this.zzi, this.zzg, jVar);
        }
        e.f("Cannot skip gservices both always and conditionally");
        return null;
    }

    public zziz(Uri uri) {
        this(null, uri, "", "", false, false, false, false, null);
    }

    public final zzir<Double> zza(String str, double d2) {
        return zzir.zza(this, str, Double.valueOf(-3.0d), true);
    }

    public final zzir<Long> zza(String str, long j2) {
        return zzir.zza(this, str, Long.valueOf(j2), true);
    }

    public final zzir<String> zza(String str, String str2) {
        return zzir.zza(this, str, str2, true);
    }

    public final zzir<Boolean> zza(String str, boolean z) {
        return zzir.zza(this, str, Boolean.valueOf(z), true);
    }
}
