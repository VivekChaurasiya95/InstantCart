package com.google.android.gms.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.c2;
import com.google.android.gms.ads.internal.client.d2;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.internal.ads.zzbcv;
import com.google.android.gms.internal.ads.zzbet;
import com.google.android.gms.internal.ads.zzbph;

/* JADX INFO: loaded from: classes4.dex */
public class MobileAds {
    /* JADX WARN: Code duplicated, block: B:32:0x0098 A[Catch: all -> 0x005c, TryCatch #2 {, blocks: (B:21:0x003a, B:27:0x0064, B:29:0x0075, B:31:0x0087, B:38:0x00cc, B:32:0x0098, B:34:0x00a6, B:36:0x00b8, B:37:0x00c4, B:26:0x005f), top: B:47:0x003a, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00a6 A[Catch: all -> 0x005c, TryCatch #2 {, blocks: (B:21:0x003a, B:27:0x0064, B:29:0x0075, B:31:0x0087, B:38:0x00cc, B:32:0x0098, B:34:0x00a6, B:36:0x00b8, B:37:0x00c4, B:26:0x005f), top: B:47:0x003a, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b8 A[Catch: all -> 0x005c, TryCatch #2 {, blocks: (B:21:0x003a, B:27:0x0064, B:29:0x0075, B:31:0x0087, B:38:0x00cc, B:32:0x0098, B:34:0x00a6, B:36:0x00b8, B:37:0x00c4, B:26:0x005f), top: B:47:0x003a, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00c4 A[Catch: all -> 0x005c, TryCatch #2 {, blocks: (B:21:0x003a, B:27:0x0064, B:29:0x0075, B:31:0x0087, B:38:0x00cc, B:32:0x0098, B:34:0x00a6, B:36:0x00b8, B:37:0x00c4, B:26:0x005f), top: B:47:0x003a, inners: #1 }] */
    public static void a(Context context, in.swiggy.android.mxn.ads.a aVar) {
        d2 d2VarE = d2.e();
        synchronized (d2VarE.f20076a) {
            try {
                if (d2VarE.f20077c) {
                    d2VarE.b.add(aVar);
                    return;
                }
                if (d2VarE.f20078d) {
                    d2VarE.d();
                    in.swiggy.android.mxn.ads.c cVar = aVar.f58262a;
                    in.swiggy.android.commons.utils.w.e("GoogleAdsManagerV2", "Google Ads SDK initialized successfully");
                    cVar.f58267d = true;
                    cVar.f58268e = false;
                    return;
                }
                d2VarE.f20077c = true;
                d2VarE.b.add(aVar);
                if (context == null) {
                    com.google.gson.internal.c.t("Context cannot be null.");
                    return;
                }
                synchronized (d2VarE.f20079e) {
                    try {
                        d2VarE.c(context);
                        d2VarE.f20080f.h(new c2(d2VarE));
                        d2VarE.f20080f.t0(new zzbph());
                        d2VarE.f20081g.getClass();
                        d2VarE.f20081g.getClass();
                    } catch (RemoteException e2) {
                        com.google.android.gms.ads.internal.util.client.e.f("MobileAdsSettingManager initialization failed", e2);
                    }
                    zzbcv.zza(context);
                    if (((Boolean) zzbet.zza.zze()).booleanValue()) {
                        if (((Boolean) com.google.android.gms.ads.internal.client.v.f20136d.f20138c.zzb(zzbcv.zzlv)).booleanValue()) {
                            com.google.android.gms.ads.internal.util.client.e.b("Initializing on bg thread");
                            com.google.android.gms.ads.internal.util.client.b.f20217a.execute(new com.google.common.util.concurrent.h(6, d2VarE, context));
                        } else if (((Boolean) zzbet.zzb.zze()).booleanValue()) {
                            if (((Boolean) com.google.android.gms.ads.internal.client.v.f20136d.f20138c.zzb(zzbcv.zzlv)).booleanValue()) {
                                com.google.android.gms.ads.internal.util.client.b.b.execute(new androidx.camera.core.impl.utils.futures.j(7, d2VarE, context));
                            } else {
                                com.google.android.gms.ads.internal.util.client.e.b("Initializing on calling thread");
                                d2VarE.b(context);
                            }
                        } else {
                            com.google.android.gms.ads.internal.util.client.e.b("Initializing on calling thread");
                            d2VarE.b(context);
                        }
                    } else if (((Boolean) zzbet.zzb.zze()).booleanValue()) {
                        if (((Boolean) com.google.android.gms.ads.internal.client.v.f20136d.f20138c.zzb(zzbcv.zzlv)).booleanValue()) {
                            com.google.android.gms.ads.internal.util.client.b.b.execute(new androidx.camera.core.impl.utils.futures.j(7, d2VarE, context));
                        } else {
                            com.google.android.gms.ads.internal.util.client.e.b("Initializing on calling thread");
                            d2VarE.b(context);
                        }
                    } else {
                        com.google.android.gms.ads.internal.util.client.e.b("Initializing on calling thread");
                        d2VarE.b(context);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void setPlugin(String str) {
        d2 d2VarE = d2.e();
        synchronized (d2VarE.f20079e) {
            c0.l(d2VarE.f20080f != null, "MobileAds.initialize() must be called prior to setting the plugin.");
            try {
                d2VarE.f20080f.B(str);
            } catch (RemoteException e2) {
                com.google.android.gms.ads.internal.util.client.e.d("Unable to set plugin.", e2);
            }
        }
    }
}
