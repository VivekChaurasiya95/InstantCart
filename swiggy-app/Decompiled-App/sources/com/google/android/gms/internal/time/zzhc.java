package com.google.android.gms.internal.time;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class zzhc extends RuntimeException {
    private zzhc(String str, String str2) {
        super(str);
    }

    public static zzhc zza(String str, String str2, int i2) {
        return new zzhc(zze(str, str2, i2, i2 + 1), str2);
    }

    public static zzhc zzb(String str, String str2) {
        return new zzhc(str, str2);
    }

    public static zzhc zzc(String str, String str2, int i2, int i3) {
        return new zzhc(zze(str, str2, i2, i3), str2);
    }

    public static zzhc zzd(String str, String str2, int i2) {
        return new zzhc(zze(str, str2, i2, -1), str2);
    }

    private static String zze(String str, String str2, int i2, int i3) {
        if (i3 < 0) {
            i3 = str2.length();
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append(ComposeSessionReplayConstants.Formats.COLON_SPACE);
        if (i2 > 8) {
            sb.append("...");
            sb.append((CharSequence) str2, i2 - 5, i2);
        } else {
            sb.append((CharSequence) str2, 0, i2);
        }
        sb.append('[');
        sb.append(str2.substring(i2, i3));
        sb.append(']');
        if (str2.length() - i3 > 8) {
            sb.append((CharSequence) str2, i3, i3 + 5);
            sb.append("...");
        } else {
            sb.append((CharSequence) str2, i3, str2.length());
        }
        return sb.toString();
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        return this;
    }
}
