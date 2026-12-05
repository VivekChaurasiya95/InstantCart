package com.google.android.gms.ads.rewarded;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.f;
import com.google.android.gms.ads.internal.client.n0;
import com.google.android.gms.ads.y;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.internal.ads.zzaym;
import com.google.android.gms.internal.ads.zzbwp;
import com.google.android.gms.internal.ads.zzbwq;
import com.google.android.gms.internal.ads.zzbwz;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c {
    public static boolean isAdAvailable(@NonNull Context context, @NonNull String str) {
        c0.j(context, "Context cannot be null.");
        c0.j(str, "AdUnitId cannot be null.");
        try {
            n0 n0VarY = y.Y(context);
            Parcel parcelZza = n0VarY.zza();
            parcelZza.writeString(str);
            Parcel parcelZzda = n0VarY.zzda(2, parcelZza);
            boolean zZzg = zzaym.zzg(parcelZzda);
            parcelZzda.recycle();
            return zZzg;
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
            return false;
        }
    }

    public static void load(@NonNull Context context, @NonNull String str, @NonNull f fVar, @NonNull d dVar) {
        c0.j(context, "Context cannot be null.");
        c0.j(str, "AdUnitId cannot be null.");
        c0.j(fVar, "AdRequest cannot be null.");
        c0.j(dVar, "LoadCallback cannot be null.");
        throw null;
    }

    public static c pollAd(@NonNull Context context, @NonNull String str) {
        c0.j(context, "Context cannot be null.");
        c0.j(str, "AdUnitId cannot be null.");
        try {
            n0 n0VarY = y.Y(context);
            Parcel parcelZza = n0VarY.zza();
            parcelZza.writeString(str);
            Parcel parcelZzda = n0VarY.zzda(3, parcelZza);
            zzbwq zzbwqVarZzr = zzbwp.zzr(parcelZzda.readStrongBinder());
            parcelZzda.recycle();
            if (zzbwqVarZzr != null) {
                return new zzbwz(context, str, zzbwqVarZzr);
            }
            com.google.android.gms.ads.internal.util.client.e.g("Failed to obtain a Rewarded Ad from the preloader.", null);
            return null;
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e2);
            return null;
        }
    }

    public static void load(@NonNull Context context, @NonNull String str, @NonNull com.google.android.gms.ads.admanager.a aVar, @NonNull d dVar) {
        c0.j(context, "Context cannot be null.");
        c0.j(str, "AdUnitId cannot be null.");
        c0.j(aVar, "AdManagerAdRequest cannot be null.");
        throw null;
    }
}
