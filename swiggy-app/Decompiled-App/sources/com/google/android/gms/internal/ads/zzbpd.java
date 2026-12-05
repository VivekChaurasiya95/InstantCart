package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.v;
import com.google.android.gms.ads.internal.util.client.f;
import com.google.android.gms.ads.internal.util.client.zzr;
import com.google.android.gms.dynamic.b;
import com.google.android.gms.internal.measurement.zzdv;
import in.swiggy.android.feature.fingerprint.e;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class zzbpd {
    private static zzbpd zza;
    private final AtomicBoolean zzb = new AtomicBoolean(false);

    public static zzbpd zza() {
        if (zza == null) {
            zza = new zzbpd();
        }
        return zza;
    }

    public final Thread zzb(final Context context, final String str) {
        if (!this.zzb.compareAndSet(false, true)) {
            return null;
        }
        Thread thread = new Thread(new Runnable(this) { // from class: com.google.android.gms.internal.ads.zzbpc
            @Override // java.lang.Runnable
            public final void run() {
                Context context2 = context;
                zzbcv.zza(context2);
                zzbcm zzbcmVar = zzbcv.zzaK;
                v vVar = v.f20136d;
                zzbct zzbctVar = vVar.f20138c;
                zzbct zzbctVar2 = vVar.f20138c;
                if (((Boolean) zzbctVar.zzb(zzbcmVar)).booleanValue()) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("measurementEnabled", ((Boolean) zzbctVar2.zzb(zzbcv.zzaz)).booleanValue());
                if (((Boolean) zzbctVar2.zzb(zzbcv.zzaG)).booleanValue()) {
                    bundle.putString("ad_storage", "denied");
                    bundle.putString("analytics_storage", "denied");
                }
                com.google.android.gms.measurement.api.a aVarZzb = zzdv.zza(context2, "FA-Ads", "am", str, bundle).zzb();
                try {
                    try {
                        ((zzcha) e.y0(context2, "com.google.android.gms.ads.measurement.DynamiteMeasurementManager", new f() { // from class: com.google.android.gms.internal.ads.zzbpb
                            @Override // com.google.android.gms.ads.internal.util.client.f
                            public final Object zza(Object obj) {
                                return zzcgz.zzb((IBinder) obj);
                            }
                        })).zze(new b(context2), new zzbpa(aVarZzb));
                    } catch (RemoteException e2) {
                        e = e2;
                        com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e);
                    } catch (NullPointerException e3) {
                        e = e3;
                        com.google.android.gms.ads.internal.util.client.e.g("#007 Could not call remote method.", e);
                    }
                } catch (RemoteException | zzr | NullPointerException e4) {
                    e = e4;
                }
            }
        });
        thread.start();
        return thread;
    }
}
