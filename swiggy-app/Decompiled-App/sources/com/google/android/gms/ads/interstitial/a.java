package com.google.android.gms.ads.interstitial;

import android.app.Activity;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.f;
import com.google.android.gms.ads.internal.client.i0;
import com.google.android.gms.ads.internal.client.j0;
import com.google.android.gms.ads.internal.client.n0;
import com.google.android.gms.ads.internal.client.v;
import com.google.android.gms.ads.internal.util.client.e;
import com.google.android.gms.ads.k;
import com.google.android.gms.ads.y;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.internal.ads.zzaym;
import com.google.android.gms.internal.ads.zzbcv;
import com.google.android.gms.internal.ads.zzbet;
import com.google.android.gms.internal.ads.zzbmq;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {
    public static boolean isAdAvailable(@NonNull Context context, @NonNull String str) {
        try {
            n0 n0VarY = y.Y(context);
            Parcel parcelZza = n0VarY.zza();
            parcelZza.writeString(str);
            Parcel parcelZzda = n0VarY.zzda(6, parcelZza);
            boolean zZzg = zzaym.zzg(parcelZzda);
            parcelZzda.recycle();
            return zZzg;
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
            return false;
        }
    }

    public static void load(@NonNull Context context, @NonNull String str, @NonNull f fVar, @NonNull b bVar) {
        c0.j(context, "Context cannot be null.");
        c0.j(str, "AdUnitId cannot be null.");
        c0.j(fVar, "AdRequest cannot be null.");
        c0.j(bVar, "LoadCallback cannot be null.");
        c0.e("#008 Must be called on the main UI thread.");
        zzbcv.zza(context);
        if (((Boolean) zzbet.zzi.zze()).booleanValue()) {
            if (((Boolean) v.f20136d.f20138c.zzb(zzbcv.zzlw)).booleanValue()) {
                com.google.android.gms.ads.internal.util.client.b.b.execute(new androidx.appcompat.view.menu.f(context, str, fVar, bVar, false, 3));
                return;
            }
        }
        new zzbmq(context, str).zza(fVar.f20023a, bVar);
    }

    public static a pollAd(@NonNull Context context, @NonNull String str) {
        j0 i0Var;
        try {
            n0 n0VarY = y.Y(context);
            Parcel parcelZza = n0VarY.zza();
            parcelZza.writeString(str);
            Parcel parcelZzda = n0VarY.zzda(7, parcelZza);
            IBinder strongBinder = parcelZzda.readStrongBinder();
            if (strongBinder == null) {
                i0Var = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
                i0Var = iInterfaceQueryLocalInterface instanceof j0 ? (j0) iInterfaceQueryLocalInterface : new i0(strongBinder);
            }
            parcelZzda.recycle();
            if (i0Var != null) {
                return new zzbmq(context, str, i0Var);
            }
            e.g("Failed to obtain an Interstitial Ad from the preloader.", null);
            return null;
        } catch (RemoteException e2) {
            e.g("#007 Could not call remote method.", e2);
            return null;
        }
    }

    public abstract void setFullScreenContentCallback(k kVar);

    public abstract void setImmersiveMode(boolean z);

    public abstract void show(Activity activity);
}
