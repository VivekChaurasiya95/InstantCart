package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.RequestConfiguration$PublisherPrivacyPersonalizationState;
import com.google.android.gms.ads.initialization.AdapterStatus$State;
import com.google.android.gms.internal.ads.zzblu;
import com.google.android.gms.internal.ads.zzbmc;
import com.google.android.gms.internal.ads.zzbmd;
import com.google.android.gms.internal.ads.zzbpd;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class d2 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static d2 f20075h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a1 f20080f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f20076a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f20077c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f20078d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f20079e = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.gms.ads.t f20081g = new com.google.android.gms.ads.t(new ArrayList(), RequestConfiguration$PublisherPrivacyPersonalizationState.DEFAULT);
    public final ArrayList b = new ArrayList();

    static {
        new HashSet(Arrays.asList(AdFormat.APP_OPEN_AD, AdFormat.INTERSTITIAL, AdFormat.REWARDED));
    }

    public static zzbmd a(List list) {
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzblu zzbluVar = (zzblu) it.next();
            map.put(zzbluVar.zza, new zzbmc(zzbluVar.zzb ? AdapterStatus$State.READY : AdapterStatus$State.NOT_READY, zzbluVar.zzd, zzbluVar.zzc));
        }
        return new zzbmd(map);
    }

    public static d2 e() {
        d2 d2Var;
        synchronized (d2.class) {
            try {
                if (f20075h == null) {
                    f20075h = new d2();
                }
                d2Var = f20075h;
            } catch (Throwable th) {
                throw th;
            }
        }
        return d2Var;
    }

    public final void b(Context context) {
        try {
            zzbpd.zza().zzb(context, null);
            this.f20080f.zzk();
            this.f20080f.p(new com.google.android.gms.dynamic.b(null));
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.f("MobileAdsSettingManager initialization failed", e2);
        }
    }

    public final void c(Context context) {
        if (this.f20080f == null) {
            this.f20080f = (a1) new p(u.f20132e.b, context).d(context, false);
        }
    }

    public final com.google.android.gms.ads.initialization.a d() {
        zzbmd zzbmdVarA;
        synchronized (this.f20079e) {
            try {
                int i2 = 1;
                com.google.android.gms.common.internal.c0.l(this.f20080f != null, "MobileAds.initialize() must be called prior to getting initialization status.");
                try {
                    zzbmdVarA = a(this.f20080f.zzg());
                } catch (RemoteException unused) {
                    com.google.android.gms.ads.internal.util.client.e.c("Unable to get Initialization status.");
                    return new k(i2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbmdVarA;
    }
}
