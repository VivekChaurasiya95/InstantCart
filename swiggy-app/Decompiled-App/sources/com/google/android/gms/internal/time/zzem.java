package com.google.android.gms.internal.time;

import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class zzem implements zzdp {
    private static final Set zza = new HashSet(Arrays.asList(Boolean.class, Byte.class, Short.class, Integer.class, Long.class, Float.class, Double.class));
    private final StringBuilder zzd;
    private boolean zze = false;
    private final String zzb = "[CONTEXT ";
    private final String zzc = " ]";

    public zzem(String str, String str2, StringBuilder sb) {
        this.zzd = sb;
    }

    private static int zzc(String str, int i2) {
        while (i2 < str.length()) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < ' ' || cCharAt == '\"' || cCharAt == '\\') {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.time.zzdp
    public final void zza(String str, Object obj) {
        boolean z = this.zze;
        StringBuilder sb = this.zzd;
        char c2 = SafeJsonPrimitive.NULL_CHAR;
        if (z) {
            sb.append(SafeJsonPrimitive.NULL_CHAR);
        } else {
            if (sb.length() > 0) {
                StringBuilder sb2 = this.zzd;
                if (sb2.length() > 1000 || this.zzd.indexOf("\n") != -1) {
                    c2 = '\n';
                }
                sb2.append(c2);
            }
            this.zzd.append(this.zzb);
            this.zze = true;
        }
        StringBuilder sb3 = this.zzd;
        sb3.append(str);
        sb3.append('=');
        if (obj == null) {
            sb3.append(true);
            return;
        }
        if (zza.contains(obj.getClass())) {
            sb3.append(obj);
            return;
        }
        sb3.append('\"');
        String string = obj.toString();
        int i2 = 0;
        while (true) {
            int iZzc = zzc(string, i2);
            if (iZzc == -1) {
                sb3.append((CharSequence) string, i2, string.length());
                sb3.append('\"');
                return;
            }
            sb3.append((CharSequence) string, i2, iZzc);
            i2 = iZzc + 1;
            char cCharAt = string.charAt(iZzc);
            if (cCharAt == '\t') {
                cCharAt = 't';
            } else if (cCharAt == '\n') {
                cCharAt = 'n';
            } else if (cCharAt == '\r') {
                cCharAt = 'r';
            } else if (cCharAt != '\"' && cCharAt != '\\') {
                sb3.append((char) 65533);
            }
            sb3.append("\\");
            sb3.append(cCharAt);
        }
    }

    public final void zzb() {
        if (this.zze) {
            this.zzd.append(this.zzc);
        }
    }
}
