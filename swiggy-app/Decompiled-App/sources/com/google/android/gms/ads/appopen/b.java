package com.google.android.gms.ads.appopen;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.core.provider.j;
import com.google.android.gms.ads.f;
import com.google.android.gms.ads.internal.client.n0;
import com.google.android.gms.ads.internal.client.v;
import com.google.android.gms.ads.internal.util.client.e;
import com.google.android.gms.ads.y;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.internal.ads.zzaym;
import com.google.android.gms.internal.ads.zzbaj;
import com.google.android.gms.internal.ads.zzbam;
import com.google.android.gms.internal.ads.zzban;
import com.google.android.gms.internal.ads.zzbav;
import com.google.android.gms.internal.ads.zzbcv;
import com.google.android.gms.internal.ads.zzbet;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b {
    public static boolean isAdAvailable(@NonNull Context context, @NonNull String str) {
        try {
            n0 n0VarY = y.Y(context);
            Parcel parcelZza = n0VarY.zza();
            parcelZza.writeString(str);
            Parcel parcelZzda = n0VarY.zzda(4, parcelZza);
            boolean zZzg = zzaym.zzg(parcelZzda);
            parcelZzda.recycle();
            return zZzg;
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
            return false;
        }
    }

    public static void load(@NonNull Context context, @NonNull String str, @NonNull f fVar, @NonNull a aVar) {
        c0.j(context, "Context cannot be null.");
        c0.j(str, "adUnitId cannot be null.");
        c0.j(fVar, "AdRequest cannot be null.");
        c0.e("#008 Must be called on the main UI thread.");
        zzbcv.zza(context);
        if (((Boolean) zzbet.zzd.zze()).booleanValue()) {
            if (((Boolean) v.f20136d.f20138c.zzb(zzbcv.zzlw)).booleanValue()) {
                com.google.android.gms.ads.internal.util.client.b.b.execute(new j(3, context, str, fVar));
                return;
            }
        }
        new zzbav(context, str, fVar.f20023a, aVar).zza();
    }

    public static b pollAd(@NonNull Context context, @NonNull String str) {
        try {
            n0 n0VarY = y.Y(context);
            Parcel parcelZza = n0VarY.zza();
            parcelZza.writeString(str);
            Parcel parcelZzda = n0VarY.zzda(5, parcelZza);
            zzban zzbanVarZzb = zzbam.zzb(parcelZzda.readStrongBinder());
            parcelZzda.recycle();
            if (zzbanVarZzb != null) {
                return new zzbaj(zzbanVarZzb, str);
            }
            e.g("Failed to obtain an App Open ad from the preloader.", null);
            return null;
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
            return null;
        }
    }
}
