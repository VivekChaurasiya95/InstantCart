package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.client.e;
import com.google.android.gms.ads.nativead.b;
import com.google.android.gms.ads.nativead.c;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbsr extends b {
    private final List zza = new ArrayList();
    private String zzb;

    public zzbsr(zzbfz zzbfzVar) {
        try {
            this.zzb = zzbfzVar.zzg();
        } catch (RemoteException e2) {
            e.d("", e2);
            this.zzb = "";
        }
        try {
            for (Object obj : zzbfzVar.zzh()) {
                zzbgg zzbggVarZzg = obj instanceof IBinder ? zzbgf.zzg((IBinder) obj) : null;
                if (zzbggVarZzg != null) {
                    this.zza.add(new zzbst(zzbggVarZzg));
                }
            }
        } catch (RemoteException e3) {
            e.d("", e3);
        }
    }

    public final List<c> getImages() {
        return this.zza;
    }

    public final CharSequence getText() {
        return this.zzb;
    }
}
