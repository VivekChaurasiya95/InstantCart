package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.e2;
import com.google.android.gms.ads.internal.util.client.e;
import com.google.android.gms.ads.m;
import com.google.android.gms.ads.nativead.c;
import com.google.android.gms.ads.nativead.h;
import com.google.android.gms.ads.nativead.k;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbsz implements k {
    private final zzbha zza;
    private h zzb;

    public zzbsz(zzbha zzbhaVar) {
        this.zza = zzbhaVar;
    }

    public final void destroy() {
        try {
            this.zza.zzl();
        } catch (RemoteException e2) {
            e.d("", e2);
        }
    }

    public final List<String> getAvailableAssetNames() {
        try {
            return this.zza.zzk();
        } catch (RemoteException e2) {
            e.d("", e2);
            return null;
        }
    }

    public final String getCustomFormatId() {
        try {
            return this.zza.zzi();
        } catch (RemoteException e2) {
            e.d("", e2);
            return null;
        }
    }

    public final h getDisplayOpenMeasurement() {
        try {
            if (this.zzb == null) {
                zzbha zzbhaVar = this.zza;
                if (zzbhaVar.zzq()) {
                    this.zzb = new zzbss(zzbhaVar);
                }
            }
        } catch (RemoteException e2) {
            e.d("", e2);
        }
        return this.zzb;
    }

    public final c getImage(String str) {
        try {
            zzbgg zzbggVarZzg = this.zza.zzg(str);
            if (zzbggVarZzg != null) {
                return new zzbst(zzbggVarZzg);
            }
            return null;
        } catch (RemoteException e2) {
            e.d("", e2);
            return null;
        }
    }

    public final m getMediaContent() {
        try {
            zzbha zzbhaVar = this.zza;
            if (zzbhaVar.zzf() != null) {
                return new e2(zzbhaVar.zzf(), zzbhaVar);
            }
            return null;
        } catch (RemoteException e2) {
            e.d("", e2);
            return null;
        }
    }

    public final CharSequence getText(String str) {
        try {
            return this.zza.zzj(str);
        } catch (RemoteException e2) {
            e.d("", e2);
            return null;
        }
    }

    public final void performClick(String str) {
        try {
            this.zza.zzn(str);
        } catch (RemoteException e2) {
            e.d("", e2);
        }
    }

    public final void recordImpression() {
        try {
            this.zza.zzo();
        } catch (RemoteException e2) {
            e.d("", e2);
        }
    }
}
