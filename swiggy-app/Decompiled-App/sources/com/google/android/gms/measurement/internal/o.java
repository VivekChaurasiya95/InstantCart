package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final o f21538f = new o(100, (String) null, (Boolean) null, (Boolean) null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21539a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Boolean f21540c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f21541d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final EnumMap f21542e;

    public o(int i2, String str, Boolean bool, Boolean bool2) {
        EnumMap enumMap = new EnumMap(zzjc$zza.class);
        this.f21542e = enumMap;
        enumMap.put(zzjc$zza.AD_USER_DATA, bool == null ? zzjb.UNINITIALIZED : bool.booleanValue() ? zzjb.GRANTED : zzjb.DENIED);
        this.f21539a = i2;
        this.b = e();
        this.f21540c = bool2;
        this.f21541d = str;
    }

    public static o a(int i2, Bundle bundle) {
        if (bundle == null) {
            return new o(i2, (String) null, (Boolean) null, (Boolean) null);
        }
        EnumMap enumMap = new EnumMap(zzjc$zza.class);
        for (zzjc$zza zzjc_zza : zzjd.DMA.zza()) {
            enumMap.put(zzjc_zza, q1.c(bundle.getString(zzjc_zza.zze)));
        }
        return new o(enumMap, i2, bundle.containsKey("is_dma_region") ? Boolean.valueOf(bundle.getString("is_dma_region")) : null, bundle.getString("cps_display_str"));
    }

    public static o b(String str) {
        if (str == null || str.length() <= 0) {
            return f21538f;
        }
        String[] strArrSplit = str.split(":");
        int i2 = Integer.parseInt(strArrSplit[0]);
        EnumMap enumMap = new EnumMap(zzjc$zza.class);
        zzjc$zza[] zzjc_zzaArrZza = zzjd.DMA.zza();
        int length = zzjc_zzaArrZza.length;
        int i3 = 1;
        int i4 = 0;
        while (i4 < length) {
            enumMap.put(zzjc_zzaArrZza[i4], q1.b(strArrSplit[i3].charAt(0)));
            i4++;
            i3++;
        }
        return new o(enumMap, i2, (Boolean) null, (String) null);
    }

    public static Boolean c(Bundle bundle) {
        zzjb zzjbVarC;
        if (bundle == null || (zzjbVarC = q1.c(bundle.getString("ad_personalization"))) == null) {
            return null;
        }
        int i2 = n.f21533a[zzjbVarC.ordinal()];
        if (i2 == 3) {
            return Boolean.FALSE;
        }
        if (i2 != 4) {
            return null;
        }
        return Boolean.TRUE;
    }

    public final zzjb d() {
        zzjb zzjbVar = (zzjb) this.f21542e.get(zzjc$zza.AD_USER_DATA);
        return zzjbVar == null ? zzjb.UNINITIALIZED : zzjbVar;
    }

    public final String e() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f21539a);
        for (zzjc$zza zzjc_zza : zzjd.DMA.zza()) {
            sb.append(":");
            sb.append(q1.a((zzjb) this.f21542e.get(zzjc_zza)));
        }
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (this.b.equalsIgnoreCase(oVar.b) && Objects.equals(this.f21540c, oVar.f21540c)) {
            return Objects.equals(this.f21541d, oVar.f21541d);
        }
        return false;
    }

    public final int hashCode() {
        int i2;
        Boolean bool = this.f21540c;
        if (bool == null) {
            i2 = 3;
        } else {
            i2 = bool == Boolean.TRUE ? 7 : 13;
        }
        String str = this.f21541d;
        return ((str == null ? 17 : str.hashCode()) * 137) + (i2 * 29) + this.b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("source=");
        sb.append(q1.g(this.f21539a));
        for (zzjc$zza zzjc_zza : zzjd.DMA.zza()) {
            sb.append(",");
            sb.append(zzjc_zza.zze);
            sb.append("=");
            zzjb zzjbVar = (zzjb) this.f21542e.get(zzjc_zza);
            if (zzjbVar == null) {
                sb.append("uninitialized");
            } else {
                int i2 = n.f21533a[zzjbVar.ordinal()];
                if (i2 == 1) {
                    sb.append("uninitialized");
                } else if (i2 == 2) {
                    sb.append("eu_consent_policy");
                } else if (i2 == 3) {
                    sb.append("denied");
                } else if (i2 == 4) {
                    sb.append("granted");
                }
            }
        }
        Boolean bool = this.f21540c;
        if (bool != null) {
            sb.append(",isDmaRegion=");
            sb.append(bool);
        }
        String str = this.f21541d;
        if (str != null) {
            sb.append(",cpsDisplayStr=");
            sb.append(str);
        }
        return sb.toString();
    }

    public o(EnumMap enumMap, int i2, Boolean bool, String str) {
        EnumMap enumMap2 = new EnumMap(zzjc$zza.class);
        this.f21542e = enumMap2;
        enumMap2.putAll(enumMap);
        this.f21539a = i2;
        this.b = e();
        this.f21540c = bool;
        this.f21541d = str;
    }
}
