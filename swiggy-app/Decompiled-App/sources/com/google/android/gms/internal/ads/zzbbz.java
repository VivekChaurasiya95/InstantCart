package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.v;
import com.google.android.gms.ads.internal.util.client.b;
import com.google.android.gms.ads.internal.util.client.f;
import com.google.android.gms.ads.internal.util.client.zzr;
import in.swiggy.android.feature.fingerprint.e;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbbz {
    zzayp zza;
    boolean zzb;
    private final ExecutorService zzc;

    public zzbbz(final Context context) {
        ExecutorService executorService = b.b;
        this.zzc = executorService;
        executorService.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbbu
            @Override // java.lang.Runnable
            public final void run() {
                boolean zBooleanValue = ((Boolean) v.f20136d.f20138c.zzb(zzbcv.zzfq)).booleanValue();
                zzbbz zzbbzVar = this.zza;
                Context context2 = context;
                if (zBooleanValue) {
                    try {
                        zzbbzVar.zza = (zzayp) e.y0(context2, "com.google.android.gms.ads.clearcut.DynamiteClearcutLogger", new f() { // from class: com.google.android.gms.internal.ads.zzbbv
                            @Override // com.google.android.gms.ads.internal.util.client.f
                            public final Object zza(Object obj) {
                                return zzayo.zzb((IBinder) obj);
                            }
                        });
                        zzbbzVar.zza.zze(new com.google.android.gms.dynamic.b(context2), "GMA_SDK");
                        zzbbzVar.zzb = true;
                    } catch (RemoteException | zzr | NullPointerException unused) {
                        com.google.android.gms.ads.internal.util.client.e.b("Cannot dynamite load clearcut");
                    }
                }
            }
        });
    }

    public zzbbz() {
        this.zzc = b.b;
    }
}
