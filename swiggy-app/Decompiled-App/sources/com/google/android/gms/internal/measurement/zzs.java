package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes4.dex */
public enum zzs {
    DEBUG(3),
    ERROR(6),
    INFO(4),
    VERBOSE(2),
    WARN(5);

    zzs(int i2) {
    }

    public static zzs zza(int i2) {
        if (i2 == 2) {
            return VERBOSE;
        }
        if (i2 == 3) {
            return DEBUG;
        }
        if (i2 != 5) {
            return i2 != 6 ? INFO : ERROR;
        }
        return WARN;
    }
}
