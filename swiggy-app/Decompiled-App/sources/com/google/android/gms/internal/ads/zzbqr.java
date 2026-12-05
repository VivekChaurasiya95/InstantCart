package com.google.android.gms.internal.ads;

import android.location.Location;
import android.os.Parcelable;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.i0;
import com.google.android.gms.ads.formats.c;
import com.google.android.gms.ads.internal.client.a1;
import com.google.android.gms.ads.internal.client.d2;
import com.google.android.gms.ads.internal.client.zzfw;
import com.google.android.gms.ads.internal.util.client.e;
import com.google.android.gms.ads.mediation.s;
import com.google.android.gms.ads.nativead.g;
import com.google.android.gms.ads.x;
import in.swiggy.android.feature.featureFlags.impl.LaunchSafeFeatureFlags;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbqr implements s {
    private final Date zza;
    private final int zzb;
    private final Set zzc;
    private final boolean zzd;
    private final Location zze;
    private final int zzf;
    private final zzbfv zzg;
    private final boolean zzi;
    private final List zzh = new ArrayList();
    private final Map zzj = new HashMap();

    public zzbqr(Date date, int i2, Set set, Location location, boolean z, int i3, zzbfv zzbfvVar, List list, boolean z2, int i4, String str) {
        this.zza = date;
        this.zzb = i2;
        this.zzc = set;
        this.zze = location;
        this.zzd = z;
        this.zzf = i3;
        this.zzg = zzbfvVar;
        this.zzi = z2;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (str2.startsWith("custom:")) {
                    String[] strArrSplit = str2.split(":", 3);
                    if (strArrSplit.length == 3) {
                        if ("true".equals(strArrSplit[2])) {
                            this.zzj.put(strArrSplit[1], Boolean.TRUE);
                        } else if (v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT.equals(strArrSplit[2])) {
                            this.zzj.put(strArrSplit[1], Boolean.FALSE);
                        }
                    }
                } else {
                    this.zzh.add(str2);
                }
            }
        }
    }

    public final float getAdVolume() {
        d2 d2VarE = d2.e();
        synchronized (d2VarE.f20079e) {
            a1 a1Var = d2VarE.f20080f;
            float fZze = 1.0f;
            if (a1Var == null) {
                return 1.0f;
            }
            try {
                fZze = a1Var.zze();
            } catch (RemoteException e2) {
                e.d("Unable to get app volume.", e2);
            }
            return fZze;
        }
    }

    @Deprecated
    public final Date getBirthday() {
        return this.zza;
    }

    @Deprecated
    public final int getGender() {
        return this.zzb;
    }

    @Override // com.google.android.gms.ads.mediation.d
    public final Set<String> getKeywords() {
        return this.zzc;
    }

    public final Location getLocation() {
        return this.zze;
    }

    @Override // com.google.android.gms.ads.mediation.s
    public final c getNativeAdOptions() {
        Parcelable.Creator<zzbfv> creator = zzbfv.CREATOR;
        i0 i0Var = new i0();
        i0Var.f17842a = false;
        i0Var.b = -1;
        i0Var.f17843c = 0;
        i0Var.f17844d = false;
        i0Var.f17845e = 1;
        i0Var.f17846f = false;
        zzbfv zzbfvVar = this.zzg;
        if (zzbfvVar == null) {
            return new c(i0Var);
        }
        int i2 = zzbfvVar.zza;
        if (i2 == 2) {
            i0Var.f17845e = zzbfvVar.zze;
        } else {
            if (i2 != 3) {
                if (i2 == 4) {
                    i0Var.f17846f = zzbfvVar.zzg;
                    i0Var.f17843c = zzbfvVar.zzh;
                }
            }
            zzfw zzfwVar = zzbfvVar.zzf;
            if (zzfwVar != null) {
                i0Var.f17847g = new x(zzfwVar);
            }
            i0Var.f17845e = zzbfvVar.zze;
        }
        i0Var.f17842a = zzbfvVar.zzb;
        i0Var.b = zzbfvVar.zzc;
        i0Var.f17844d = zzbfvVar.zzd;
        return new c(i0Var);
    }

    @Override // com.google.android.gms.ads.mediation.s
    @NonNull
    public final g getNativeAdRequestOptions() {
        return zzbfv.zza(this.zzg);
    }

    public final boolean isAdMuted() {
        d2 d2VarE = d2.e();
        synchronized (d2VarE.f20079e) {
            a1 a1Var = d2VarE.f20080f;
            boolean zZzv = false;
            if (a1Var == null) {
                return false;
            }
            try {
                zZzv = a1Var.zzv();
            } catch (RemoteException e2) {
                e.d("Unable to get app mute state.", e2);
            }
            return zZzv;
        }
    }

    @Override // com.google.android.gms.ads.mediation.d
    @Deprecated
    public final boolean isDesignedForFamilies() {
        return this.zzi;
    }

    @Override // com.google.android.gms.ads.mediation.d
    public final boolean isTesting() {
        return this.zzd;
    }

    @Override // com.google.android.gms.ads.mediation.s
    public final boolean isUnifiedNativeAdRequested() {
        return this.zzh.contains(CLConstants.CREDTYPE_DEBIT_DLENGTH);
    }

    @Override // com.google.android.gms.ads.mediation.d
    public final int taggedForChildDirectedTreatment() {
        return this.zzf;
    }

    @Override // com.google.android.gms.ads.mediation.s
    public final Map zza() {
        return this.zzj;
    }

    @Override // com.google.android.gms.ads.mediation.s
    public final boolean zzb() {
        return this.zzh.contains(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT);
    }
}
