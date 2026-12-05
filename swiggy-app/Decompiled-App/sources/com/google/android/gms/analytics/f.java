package com.google.android.gms.analytics;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.internal.gtm.zzax;
import com.google.android.gms.internal.gtm.zzay;
import com.google.android.gms.internal.gtm.zzaz;
import com.google.android.gms.internal.gtm.zzba;
import com.google.android.gms.internal.gtm.zzbb;
import com.google.android.gms.internal.gtm.zzbc;
import com.google.android.gms.internal.gtm.zzbd;
import com.google.android.gms.internal.gtm.zzbe;
import com.google.android.gms.internal.gtm.zzbf;
import com.google.android.gms.internal.gtm.zzbg;
import com.google.android.gms.internal.gtm.zzbh;
import com.google.android.gms.internal.gtm.zzbi;
import com.google.android.gms.internal.gtm.zzbj;
import com.google.android.gms.internal.gtm.zzbt;
import com.google.android.gms.internal.gtm.zzbv;
import com.google.android.gms.internal.gtm.zzbx;
import com.google.android.gms.internal.gtm.zzbz;
import com.google.android.gms.internal.gtm.zzez;
import com.google.android.gms.internal.gtm.zzfu;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends zzbt implements o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static DecimalFormat f20295d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zzbx f20296a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uri f20297c;

    public f(zzbx zzbxVar, String str) {
        super(zzbxVar);
        c0.f(str);
        this.f20296a = zzbxVar;
        this.b = str;
        c0.f(str);
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("uri");
        builder.authority("google-analytics.com");
        builder.path(str);
        this.f20297c = builder.build();
    }

    public static String d(double d2) {
        if (f20295d == null) {
            f20295d = new DecimalFormat("0.######");
        }
        return f20295d.format(d2);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0032  */
    public static HashMap e(i iVar) {
        String string;
        HashMap map = new HashMap();
        zzbb zzbbVar = (zzbb) iVar.b(zzbb.class);
        if (zzbbVar != null) {
            for (Map.Entry entry : zzbbVar.zzd().entrySet()) {
                Object value = entry.getValue();
                if (value == null) {
                    string = null;
                } else if (value instanceof String) {
                    string = (String) value;
                    if (TextUtils.isEmpty(string)) {
                        string = null;
                    }
                } else if (value instanceof Double) {
                    Double d2 = (Double) value;
                    if (d2.doubleValue() != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                        string = d(d2.doubleValue());
                    } else {
                        string = null;
                    }
                } else if (!(value instanceof Boolean)) {
                    string = value.toString();
                } else if (value != Boolean.FALSE) {
                    string = "1";
                } else {
                    string = null;
                }
                if (string != null) {
                    map.put((String) entry.getKey(), string);
                }
            }
        }
        zzbg zzbgVar = (zzbg) iVar.b(zzbg.class);
        if (zzbgVar != null) {
            k(map, "t", zzbgVar.zzf());
            k(map, "cid", zzbgVar.zze());
            k(map, "uid", zzbgVar.zzg());
            k(map, "sc", null);
            if (zzbgVar.zzo()) {
                map.put("ni", "1");
            }
            k(map, "adid", zzbgVar.zzd());
            if (zzbgVar.zzn()) {
                map.put("ate", "1");
            }
        }
        zzbh zzbhVar = (zzbh) iVar.b(zzbh.class);
        if (zzbhVar != null) {
            k(map, "cd", null);
            double dZzd = zzbhVar.zzd();
            if (dZzd != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                map.put("a", d(dZzd));
            }
            k(map, "dr", null);
        }
        if (((zzbe) iVar.b(zzbe.class)) != null) {
            k(map, "ec", null);
            k(map, "ea", null);
            k(map, "el", null);
        }
        zzay zzayVar = (zzay) iVar.b(zzay.class);
        if (zzayVar != null) {
            k(map, "cn", zzayVar.zzl());
            k(map, "cs", zzayVar.zzm());
            k(map, "cm", zzayVar.zzk());
            k(map, "ck", zzayVar.zzj());
            k(map, "cc", zzayVar.zzf());
            k(map, "ci", zzayVar.zzi());
            k(map, "anid", zzayVar.zze());
            k(map, "gclid", zzayVar.zzh());
            k(map, "dclid", zzayVar.zzg());
            k(map, FirebaseAnalytics.Param.ACLID, zzayVar.zzd());
        }
        if (((zzbf) iVar.b(zzbf.class)) != null) {
            k(map, "exd", null);
        }
        if (((zzbi) iVar.b(zzbi.class)) != null) {
            k(map, "sn", null);
            k(map, "sa", null);
            k(map, "st", null);
        }
        if (((zzbj) iVar.b(zzbj.class)) != null) {
            k(map, "utv", null);
            k(map, "utc", null);
            k(map, "utl", null);
        }
        zzaz zzazVar = (zzaz) iVar.b(zzaz.class);
        if (zzazVar != null) {
            for (Map.Entry entry2 : zzazVar.zzd().entrySet()) {
                String strJ0 = in.swiggy.android.feature.home.bookinghud.f.j0(((Integer) entry2.getKey()).intValue(), "cd");
                if (!TextUtils.isEmpty(strJ0)) {
                    map.put(strJ0, (String) entry2.getValue());
                }
            }
        }
        zzba zzbaVar = (zzba) iVar.b(zzba.class);
        if (zzbaVar != null) {
            for (Map.Entry entry3 : zzbaVar.zzd().entrySet()) {
                String strJ1 = in.swiggy.android.feature.home.bookinghud.f.j0(((Integer) entry3.getKey()).intValue(), "cm");
                if (!TextUtils.isEmpty(strJ1)) {
                    map.put(strJ1, d(((Double) entry3.getValue()).doubleValue()));
                }
            }
        }
        zzbd zzbdVar = (zzbd) iVar.b(zzbd.class);
        if (zzbdVar != null) {
            Iterator it = zzbdVar.zze().iterator();
            if (it.hasNext()) {
                if (it.next() != null) {
                    defpackage.e.c();
                    return null;
                }
                in.swiggy.android.feature.home.bookinghud.f.j0(1, "promo");
                throw null;
            }
            Iterator it2 = zzbdVar.zzd().iterator();
            if (it2.hasNext()) {
                if (it2.next() != null) {
                    defpackage.e.c();
                    return null;
                }
                in.swiggy.android.feature.home.bookinghud.f.j0(1, "pr");
                throw null;
            }
            int i2 = 1;
            for (Map.Entry entry4 : zzbdVar.zzf().entrySet()) {
                List list = (List) entry4.getValue();
                String strJ2 = in.swiggy.android.feature.home.bookinghud.f.j0(i2, "il");
                Iterator it3 = list.iterator();
                if (it3.hasNext()) {
                    if (it3.next() != null) {
                        defpackage.e.c();
                        return null;
                    }
                    strJ2.concat(in.swiggy.android.feature.home.bookinghud.f.j0(1, "pi"));
                    throw null;
                }
                if (!TextUtils.isEmpty((CharSequence) entry4.getKey())) {
                    map.put(strJ2.concat("nm"), (String) entry4.getKey());
                }
                i2++;
            }
        }
        zzbc zzbcVar = (zzbc) iVar.b(zzbc.class);
        if (zzbcVar != null) {
            k(map, "ul", zzbcVar.zzd());
            int i3 = zzbcVar.zza;
            int i4 = zzbcVar.zzb;
            if (i3 > 0 && i4 > 0) {
                map.put("sr", i3 + ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR + i4);
            }
        }
        zzax zzaxVar = (zzax) iVar.b(zzax.class);
        if (zzaxVar != null) {
            k(map, "an", zzaxVar.zzf());
            k(map, "aid", zzaxVar.zzd());
            k(map, "aiid", zzaxVar.zze());
            k(map, "av", zzaxVar.zzg());
        }
        return map;
    }

    public static void k(HashMap map, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        map.put(str, str2);
    }

    @Override // com.google.android.gms.analytics.o
    public final void a(i iVar) {
        c0.b(iVar.f20301c, "Can't deliver not submitted measurement");
        c0.h("deliver should be called on worker thread");
        i iVar2 = new i(iVar);
        zzbg zzbgVar = (zzbg) iVar2.a(zzbg.class);
        if (TextUtils.isEmpty(zzbgVar.zzf())) {
            zzz().zzc(e(iVar2), "Ignoring measurement without type");
            return;
        }
        if (TextUtils.isEmpty(zzbgVar.zze())) {
            zzz().zzc(e(iVar2), "Ignoring measurement without client id");
            return;
        }
        zzbx zzbxVar = this.f20296a;
        zzbxVar.zzc().getClass();
        if (zzfu.zzj(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, zzbgVar.zze())) {
            zzF("Sampling enabled. Hit sampled out. sampling rate", Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
            return;
        }
        HashMap mapE = e(iVar2);
        mapE.put("v", "1");
        mapE.put("_v", zzbv.zzb);
        mapE.put("tid", this.b);
        if (zzbxVar.zzc().f20286j) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry entry : mapE.entrySet()) {
                if (sb.length() != 0) {
                    sb.append(", ");
                }
                sb.append((String) entry.getKey());
                sb.append("=");
                sb.append((String) entry.getValue());
            }
            zzM("Dry run is enabled. GoogleAnalytics would have sent", sb.toString());
            return;
        }
        HashMap map = new HashMap();
        zzfu.zzg(map, "uid", zzbgVar.zzg());
        zzax zzaxVar = (zzax) iVar.b(zzax.class);
        if (zzaxVar != null) {
            zzfu.zzg(map, "an", zzaxVar.zzf());
            zzfu.zzg(map, "aid", zzaxVar.zzd());
            zzfu.zzg(map, "av", zzaxVar.zzg());
            zzfu.zzg(map, "aiid", zzaxVar.zze());
        }
        mapE.put("_s", String.valueOf(zzs().zza(new zzbz(0L, zzbgVar.zze(), this.b, !TextUtils.isEmpty(zzbgVar.zzd()), 0L, map))));
        zzs().zzh(new zzez(zzz(), mapE, iVar.f20302d, true));
    }

    @Override // com.google.android.gms.analytics.o
    public final Uri zzb() {
        return this.f20297c;
    }
}
