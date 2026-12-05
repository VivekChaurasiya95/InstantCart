package com.google.android.gms.analytics;

import android.text.TextUtils;
import com.google.android.gms.internal.gtm.zzbu;
import com.google.android.gms.internal.gtm.zzbx;
import com.google.android.gms.internal.gtm.zzfb;
import com.google.android.gms.internal.gtm.zzft;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.payu.threedsui.constants.UIConstant;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends zzbu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f20290a;
    public final HashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final zzfb f20291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f20292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f20293e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public zzft f20294f;

    public e(zzbx zzbxVar) {
        super(zzbxVar);
        HashMap map = new HashMap();
        this.f20290a = map;
        this.b = new HashMap();
        map.put("useSecure", "1");
        map.put("&a", Integer.toString(new Random().nextInt(Integer.MAX_VALUE) + 1));
        this.f20291c = new zzfb(60, UIConstant.DOUBLE_CLICK_TIME_INTERVAL, "tracking", zzC());
        this.f20292d = new q(this, zzbxVar);
    }

    public static void k(HashMap map, HashMap map2) {
        if (map == null) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            String strR = r(entry);
            if (strR != null) {
                map2.put(strR, (String) entry.getValue());
            }
        }
    }

    public static String r(Map.Entry entry) {
        String str = (String) entry.getKey();
        if (!str.startsWith("&") || str.length() < 2) {
            return null;
        }
        return ((String) entry.getKey()).substring(1);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00e5 A[Catch: all -> 0x011d, TRY_ENTER, TryCatch #2 {all -> 0x011d, blocks: (B:33:0x00c2, B:49:0x0109, B:44:0x00e5, B:48:0x00fe), top: B:65:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fd  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:57:0x0122
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public final void d(java.util.HashMap r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.analytics.e.d(java.util.HashMap):void");
    }

    public final void e(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f20290a.put(str, str2);
    }

    public final void q(zzft zzftVar) {
        zzN("Loading Tracker config values");
        this.f20294f = zzftVar;
        String str = zzftVar.zza;
        if (str != null) {
            e("&tid", str);
            zzO("trackingId loaded", str);
        }
        double d2 = zzftVar.zzb;
        if (d2 >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            String string = Double.toString(d2);
            e("&sf", string);
            zzO("Sample frequency loaded", string);
        }
        int i2 = zzftVar.zzc;
        if (i2 >= 0) {
            q qVar = this.f20292d;
            qVar.f20321c = ((long) i2) * 1000;
            qVar.d();
            zzO("Session timeout loaded", Integer.valueOf(i2));
        }
        int i3 = zzftVar.zzd;
        boolean z = false;
        if (i3 != -1) {
            boolean z2 = 1 == i3;
            q qVar2 = this.f20292d;
            qVar2.f20320a = z2;
            qVar2.d();
            zzO("Auto activity tracking loaded", Boolean.valueOf(z2));
        }
        int i4 = zzftVar.zze;
        if (i4 != -1) {
            if (i4 != 0) {
                e("&aip", "1");
            }
            zzO("Anonymize ip loaded", Boolean.valueOf(1 == i4));
        }
        boolean z3 = zzftVar.zzf == 1;
        synchronized (this) {
            try {
                a aVar = this.f20293e;
                if (aVar != null) {
                    z = true;
                }
                if (z == z3) {
                    return;
                }
                if (z3) {
                    a aVar2 = new a(this, Thread.getDefaultUncaughtExceptionHandler(), zzo());
                    this.f20293e = aVar2;
                    Thread.setDefaultUncaughtExceptionHandler(aVar2);
                    zzN("Uncaught exceptions will be reported to Google Analytics");
                } else {
                    Thread.setDefaultUncaughtExceptionHandler(aVar.f20278a);
                    zzN("Uncaught exceptions will not be reported to Google Analytics");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzbu
    public final void zzd() {
        this.f20292d.zzW();
        String strZza = zzB().zza();
        if (strZza != null) {
            e("&an", strZza);
        }
        String strZzb = zzB().zzb();
        if (strZzb != null) {
            e("&av", strZzb);
        }
    }
}
