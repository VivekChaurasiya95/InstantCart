package com.google.android.gms.analytics;

import android.text.TextUtils;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.internal.gtm.zzax;
import com.google.android.gms.internal.gtm.zzbv;
import com.google.android.gms.internal.gtm.zzbx;
import com.google.android.gms.internal.gtm.zzbz;
import com.google.android.gms.internal.gtm.zzez;
import com.google.android.gms.internal.gtm.zzfu;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HashMap f20314a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f20315c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f20316d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f20317e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f20318f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e f20319g;

    public p(e eVar, HashMap map, String str, long j2, boolean z, boolean z2, String str2) {
        this.f20319g = eVar;
        this.f20314a = map;
        this.b = str;
        this.f20315c = j2;
        this.f20316d = z;
        this.f20317e = z2;
        this.f20318f = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        double d2;
        q qVar = this.f20319g.f20292d;
        synchronized (qVar) {
            z = qVar.f20322d;
            qVar.f20322d = false;
        }
        if (z) {
            this.f20314a.put("sc", "start");
        }
        HashMap map = this.f20314a;
        b bVarZzp = this.f20319g.zzp();
        c0.h("getClientId can not be called from the main thread");
        String strZzb = ((zzbx) bVarZzp.f899f).zzi().zzb();
        if (strZzb != null && TextUtils.isEmpty((CharSequence) map.get("cid"))) {
            map.put("cid", strZzb);
        }
        String str = (String) this.f20314a.get("sf");
        if (str != null) {
            try {
                d2 = Double.parseDouble(str);
            } catch (NumberFormatException unused) {
                d2 = 100.0d;
            }
            if (zzfu.zzj(d2, (String) this.f20314a.get("cid"))) {
                this.f20319g.zzF("Sampling enabled. Hit sampled out. sample rate", Double.valueOf(d2));
                return;
            }
        }
        this.f20319g.zzr();
        this.f20314a.remove("ate");
        this.f20314a.remove("adid");
        zzax zzaxVarZza = this.f20319g.zzu().zza();
        zzfu.zzg(this.f20314a, "an", zzaxVarZza.zzf());
        zzfu.zzg(this.f20314a, "av", zzaxVarZza.zzg());
        zzfu.zzg(this.f20314a, "aid", zzaxVarZza.zzd());
        zzfu.zzg(this.f20314a, "aiid", zzaxVarZza.zze());
        this.f20314a.put("v", "1");
        this.f20314a.put("_v", zzbv.zzb);
        zzfu.zzg(this.f20314a, "ul", this.f20319g.zzx().zza().zzd());
        zzfu.zzg(this.f20314a, "sr", this.f20319g.zzx().zzb());
        if (!this.b.equals("transaction") && !this.b.equals("item") && !this.f20319g.f20291c.zza()) {
            this.f20319g.zzz().zzc(this.f20314a, "Too many hits sent too quickly, rate limiting invoked");
            return;
        }
        long jZza = zzfu.zza((String) this.f20314a.get("ht"));
        if (jZza == 0) {
            jZza = this.f20315c;
        }
        long j2 = jZza;
        if (this.f20316d) {
            this.f20319g.zzz().zzM("Dry run enabled. Would have sent hit", new zzez(this.f20319g, this.f20314a, j2, this.f20317e));
            return;
        }
        String str2 = (String) this.f20314a.get("cid");
        HashMap map2 = new HashMap();
        zzfu.zzh(map2, "uid", this.f20314a);
        zzfu.zzh(map2, "an", this.f20314a);
        zzfu.zzh(map2, "aid", this.f20314a);
        zzfu.zzh(map2, "av", this.f20314a);
        zzfu.zzh(map2, "aiid", this.f20314a);
        c0.i(str2);
        this.f20314a.put("_s", String.valueOf(this.f20319g.zzs().zza(new zzbz(0L, str2, this.f20318f, !TextUtils.isEmpty((CharSequence) this.f20314a.get("adid")), 0L, map2))));
        this.f20319g.zzs().zzh(new zzez(this.f20319g, this.f20314a, j2, this.f20317e));
    }
}
