package com.google.android.gms.internal.time;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zzcp extends zzco {
    static final zzco zza = new zzcp(new Object[0], 0);
    final transient Object[] zzb;
    private final transient int zzc;

    public zzcp(Object[] objArr, int i2) {
        this.zzb = objArr;
        this.zzc = i2;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        zzci.zza(i2, this.zzc, FirebaseAnalytics.Param.INDEX);
        Object obj = this.zzb[i2];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.time.zzco, com.google.android.gms.internal.time.zzcl
    public final int zza(Object[] objArr, int i2) {
        System.arraycopy(this.zzb, 0, objArr, 0, this.zzc);
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.time.zzcl
    public final int zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.time.zzcl
    public final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.time.zzcl
    public final boolean zzf() {
        return false;
    }

    @Override // com.google.android.gms.internal.time.zzcl
    public final Object[] zzg() {
        return this.zzb;
    }
}
