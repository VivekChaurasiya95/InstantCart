package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class q1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q1 f21574c = new q1(null, null, 100);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumMap f21575a;
    public final int b;

    public q1(Boolean bool, Boolean bool2, int i2) {
        EnumMap enumMap = new EnumMap(zzjc$zza.class);
        this.f21575a = enumMap;
        enumMap.put(zzjc$zza.AD_STORAGE, bool == null ? zzjb.UNINITIALIZED : bool.booleanValue() ? zzjb.GRANTED : zzjb.DENIED);
        enumMap.put(zzjc$zza.ANALYTICS_STORAGE, bool2 == null ? zzjb.UNINITIALIZED : bool2.booleanValue() ? zzjb.GRANTED : zzjb.DENIED);
        this.b = i2;
    }

    public static char a(zzjb zzjbVar) {
        if (zzjbVar == null) {
            return '-';
        }
        int iOrdinal = zzjbVar.ordinal();
        if (iOrdinal == 1) {
            return '+';
        }
        if (iOrdinal != 2) {
            return iOrdinal != 3 ? '-' : '1';
        }
        return '0';
    }

    public static zzjb b(char c2) {
        if (c2 == '+') {
            return zzjb.POLICY;
        }
        if (c2 != '0') {
            return c2 != '1' ? zzjb.UNINITIALIZED : zzjb.GRANTED;
        }
        return zzjb.DENIED;
    }

    public static zzjb c(String str) {
        if (str == null) {
            return zzjb.UNINITIALIZED;
        }
        if (str.equals("granted")) {
            return zzjb.GRANTED;
        }
        return str.equals("denied") ? zzjb.DENIED : zzjb.UNINITIALIZED;
    }

    public static q1 d(int i2, Bundle bundle) {
        if (bundle == null) {
            return new q1(null, null, i2);
        }
        EnumMap enumMap = new EnumMap(zzjc$zza.class);
        for (zzjc$zza zzjc_zza : zzjd.STORAGE.zzd) {
            enumMap.put(zzjc_zza, c(bundle.getString(zzjc_zza.zze)));
        }
        return new q1(enumMap, i2);
    }

    public static q1 e(int i2, String str) {
        EnumMap enumMap = new EnumMap(zzjc$zza.class);
        if (str == null) {
            str = "";
        }
        zzjc$zza[] zzjc_zzaArrZza = zzjd.STORAGE.zza();
        for (int i3 = 0; i3 < zzjc_zzaArrZza.length; i3++) {
            zzjc$zza zzjc_zza = zzjc_zzaArrZza[i3];
            int i4 = i3 + 2;
            if (i4 < str.length()) {
                enumMap.put(zzjc_zza, b(str.charAt(i4)));
            } else {
                enumMap.put(zzjc_zza, zzjb.UNINITIALIZED);
            }
        }
        return new q1(enumMap, i2);
    }

    public static String g(int i2) {
        if (i2 == -30) {
            return "TCF";
        }
        if (i2 == -20) {
            return "API";
        }
        if (i2 == -10) {
            return "MANIFEST";
        }
        if (i2 == 0) {
            return "1P_API";
        }
        if (i2 == 30) {
            return "1P_INIT";
        }
        if (i2 != 90) {
            return i2 != 100 ? in.swiggy.android.tejas.feature.home.model.k.OTHER : "UNKNOWN";
        }
        return "REMOTE_CONFIG";
    }

    public static boolean h(int i2, int i3) {
        if (i2 == -20 && i3 == -30) {
            return true;
        }
        return (i2 == -30 && i3 == -20) || i2 == i3 || i2 < i3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof q1)) {
            return false;
        }
        q1 q1Var = (q1) obj;
        for (zzjc$zza zzjc_zza : zzjd.STORAGE.zzd) {
            if (this.f21575a.get(zzjc_zza) != q1Var.f21575a.get(zzjc_zza)) {
                return false;
            }
        }
        return this.b == q1Var.b;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0035  */
    public final q1 f(q1 q1Var) {
        EnumMap enumMap = new EnumMap(zzjc$zza.class);
        for (zzjc$zza zzjc_zza : zzjd.STORAGE.zzd) {
            zzjb zzjbVar = (zzjb) this.f21575a.get(zzjc_zza);
            zzjb zzjbVar2 = (zzjb) q1Var.f21575a.get(zzjc_zza);
            if (zzjbVar == null) {
                zzjbVar = zzjbVar2;
            } else if (zzjbVar2 != null) {
                zzjb zzjbVar3 = zzjb.UNINITIALIZED;
                if (zzjbVar == zzjbVar3) {
                    zzjbVar = zzjbVar2;
                } else if (zzjbVar2 != zzjbVar3) {
                    zzjb zzjbVar4 = zzjb.POLICY;
                    if (zzjbVar == zzjbVar4) {
                        zzjbVar = zzjbVar2;
                    } else if (zzjbVar2 != zzjbVar4) {
                        zzjb zzjbVar5 = zzjb.DENIED;
                        zzjbVar = (zzjbVar == zzjbVar5 || zzjbVar2 == zzjbVar5) ? zzjbVar5 : zzjb.GRANTED;
                    }
                }
            }
            if (zzjbVar != null) {
                enumMap.put(zzjc_zza, zzjbVar);
            }
        }
        return new q1(enumMap, 100);
    }

    public final int hashCode() {
        int iHashCode = this.b * 17;
        Iterator it = this.f21575a.values().iterator();
        while (it.hasNext()) {
            iHashCode = (iHashCode * 31) + ((zzjb) it.next()).hashCode();
        }
        return iHashCode;
    }

    public final boolean i(zzjc$zza zzjc_zza) {
        return ((zzjb) this.f21575a.get(zzjc_zza)) != zzjb.DENIED;
    }

    public final q1 j(q1 q1Var) {
        EnumMap enumMap = new EnumMap(zzjc$zza.class);
        for (zzjc$zza zzjc_zza : zzjd.STORAGE.zzd) {
            zzjb zzjbVar = (zzjb) this.f21575a.get(zzjc_zza);
            if (zzjbVar == zzjb.UNINITIALIZED) {
                zzjbVar = (zzjb) q1Var.f21575a.get(zzjc_zza);
            }
            if (zzjbVar != null) {
                enumMap.put(zzjc_zza, zzjbVar);
            }
        }
        return new q1(enumMap, this.b);
    }

    public final boolean k(q1 q1Var, zzjc$zza... zzjc_zzaArr) {
        for (zzjc$zza zzjc_zza : zzjc_zzaArr) {
            zzjb zzjbVar = (zzjb) this.f21575a.get(zzjc_zza);
            zzjb zzjbVar2 = (zzjb) q1Var.f21575a.get(zzjc_zza);
            zzjb zzjbVar3 = zzjb.DENIED;
            if (zzjbVar == zzjbVar3 && zzjbVar2 != zzjbVar3) {
                return true;
            }
        }
        return false;
    }

    public final Boolean l() {
        zzjb zzjbVar = (zzjb) this.f21575a.get(zzjc$zza.AD_STORAGE);
        if (zzjbVar == null) {
            return null;
        }
        int iOrdinal = zzjbVar.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return Boolean.FALSE;
            }
            if (iOrdinal != 3) {
                return null;
            }
        }
        return Boolean.TRUE;
    }

    public final Boolean m() {
        zzjb zzjbVar = (zzjb) this.f21575a.get(zzjc$zza.ANALYTICS_STORAGE);
        if (zzjbVar == null) {
            return null;
        }
        int iOrdinal = zzjbVar.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return Boolean.FALSE;
            }
            if (iOrdinal != 3) {
                return null;
            }
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    public final String n() {
        int iOrdinal;
        StringBuilder sb = new StringBuilder("G1");
        for (zzjc$zza zzjc_zza : zzjd.STORAGE.zza()) {
            zzjb zzjbVar = (zzjb) this.f21575a.get(zzjc_zza);
            char c2 = '-';
            if (zzjbVar != null && (iOrdinal = zzjbVar.ordinal()) != 0) {
                if (iOrdinal == 1) {
                    c2 = '1';
                } else if (iOrdinal == 2) {
                    c2 = '0';
                } else if (iOrdinal == 3) {
                    c2 = '1';
                }
            }
            sb.append(c2);
        }
        return sb.toString();
    }

    public final String o() {
        StringBuilder sb = new StringBuilder("G1");
        for (zzjc$zza zzjc_zza : zzjd.STORAGE.zza()) {
            sb.append(a((zzjb) this.f21575a.get(zzjc_zza)));
        }
        return sb.toString();
    }

    public final boolean p() {
        return i(zzjc$zza.ANALYTICS_STORAGE);
    }

    public final boolean q() {
        Iterator it = this.f21575a.values().iterator();
        while (it.hasNext()) {
            if (((zzjb) it.next()) != zzjb.UNINITIALIZED) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("source=");
        sb.append(g(this.b));
        for (zzjc$zza zzjc_zza : zzjd.STORAGE.zzd) {
            sb.append(",");
            sb.append(zzjc_zza.zze);
            sb.append("=");
            zzjb zzjbVar = (zzjb) this.f21575a.get(zzjc_zza);
            if (zzjbVar == null) {
                zzjbVar = zzjb.UNINITIALIZED;
            }
            sb.append(zzjbVar);
        }
        return sb.toString();
    }

    public q1(EnumMap enumMap, int i2) {
        EnumMap enumMap2 = new EnumMap(zzjc$zza.class);
        this.f21575a = enumMap2;
        enumMap2.putAll(enumMap);
        this.b = i2;
    }
}
