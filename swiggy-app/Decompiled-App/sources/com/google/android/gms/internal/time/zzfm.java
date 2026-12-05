package com.google.android.gms.internal.time;

import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzfm {
    private static final zzfm zza = new zzff();

    public /* synthetic */ zzfm(zzfl zzflVar) {
    }

    public static zzfm zzh(zzet zzetVar, zzet zzetVar2) {
        int iZza = zzetVar2.zza();
        if (iZza == 0) {
            return zza;
        }
        zzfl zzflVar = null;
        return iZza <= 28 ? new zzfj(zzetVar, zzetVar2, zzflVar) : new zzfk(zzetVar, zzetVar2, zzflVar);
    }

    public abstract int zza();

    public abstract Set zzb();

    public abstract void zzc(zzfb zzfbVar, Object obj);
}
