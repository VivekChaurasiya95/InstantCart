package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.RequestConfiguration$PublisherPrivacyPersonalizationState;
import com.google.android.gms.ads.internal.client.d;
import com.google.android.gms.ads.internal.client.r;
import com.google.android.gms.ads.internal.client.r2;
import com.google.android.gms.ads.internal.client.u;
import com.google.android.gms.ads.internal.client.z1;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.dynamic.b;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbuc {
    private static zzbyv zza;
    private final Context zzb;
    private final AdFormat zzc;
    private final z1 zzd;
    private final String zze;

    public zzbuc(Context context, AdFormat adFormat, z1 z1Var, String str) {
        this.zzb = context;
        this.zzc = adFormat;
        this.zzd = z1Var;
        this.zze = str;
    }

    public static zzbyv zza(Context context) {
        zzbyv zzbyvVar;
        synchronized (zzbuc.class) {
            try {
                if (zza == null) {
                    r rVar = u.f20132e.b;
                    zzbph zzbphVar = new zzbph();
                    rVar.getClass();
                    zza = (zzbyv) new d(context, zzbphVar).d(context, false);
                }
                zzbyvVar = zza;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbyvVar;
    }

    public final void zzb(com.google.android.gms.ads.query.a aVar) {
        zzbyv zzbyvVar;
        b bVar;
        zzm zzmVarA;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Context context = this.zzb;
        zzbyv zzbyvVarZza = zza(context);
        zzbyvVarZza.getClass();
        b bVar2 = new b(context);
        z1 z1Var = this.zzd;
        if (z1Var == null) {
            zzbyvVar = zzbyvVarZza;
            bVar = bVar2;
            zzmVarA = new zzm(8, -1L, new Bundle(), -1, new ArrayList(), false, -1, false, null, null, null, null, new Bundle(), new Bundle(), new ArrayList(), null, null, false, null, -1, null, new ArrayList(), 60000, null, RequestConfiguration$PublisherPrivacyPersonalizationState.DEFAULT.getValue(), jCurrentTimeMillis);
        } else {
            zzbyvVar = zzbyvVarZza;
            bVar = bVar2;
            z1Var.f20157j = jCurrentTimeMillis;
            zzmVarA = r2.a(context, z1Var);
        }
        try {
            zzbyvVar.zzf(bVar, new zzbyz(this.zze, this.zzc.name(), null, zzmVarA, 0, null), new zzbub(this, aVar));
        } catch (RemoteException unused) {
            throw null;
        }
    }
}
