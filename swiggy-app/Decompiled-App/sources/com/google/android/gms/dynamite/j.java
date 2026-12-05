package com.google.android.gms.dynamite;

import android.os.Parcel;
import com.google.android.gms.internal.common.zza;
import com.google.android.gms.internal.common.zzc;

/* JADX INFO: loaded from: classes.dex */
public final class j extends zza {
    public final com.google.android.gms.dynamic.a d(com.google.android.gms.dynamic.b bVar, String str, int i2, com.google.android.gms.dynamic.b bVar2) {
        Parcel parcelZza = zza();
        zzc.zze(parcelZza, bVar);
        parcelZza.writeString(str);
        parcelZza.writeInt(i2);
        zzc.zze(parcelZza, bVar2);
        return androidx.compose.ui.unit.a.d(zzB(2, parcelZza));
    }

    public final com.google.android.gms.dynamic.a k(com.google.android.gms.dynamic.b bVar, String str, int i2, com.google.android.gms.dynamic.b bVar2) {
        Parcel parcelZza = zza();
        zzc.zze(parcelZza, bVar);
        parcelZza.writeString(str);
        parcelZza.writeInt(i2);
        zzc.zze(parcelZza, bVar2);
        return androidx.compose.ui.unit.a.d(zzB(3, parcelZza));
    }
}
