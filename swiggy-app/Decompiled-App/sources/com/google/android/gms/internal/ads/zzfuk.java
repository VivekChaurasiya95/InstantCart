package com.google.android.gms.internal.ads;

import defpackage.w;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes4.dex */
final class zzfuk extends zzfuj {
    private final char zza;

    public zzfuk(char c2) {
        this.zza = c2;
    }

    public final String toString() {
        char[] cArr = new char[6];
        cArr[0] = IOUtils.DIR_SEPARATOR_WINDOWS;
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        int i2 = this.zza;
        for (int i3 = 0; i3 < 4; i3++) {
            cArr[5 - i3] = "0123456789ABCDEF".charAt(i2 & 15);
            i2 >>= 4;
        }
        return w.D("CharMatcher.is('", String.copyValueOf(cArr), "')");
    }

    @Override // com.google.android.gms.internal.ads.zzfun
    public final boolean zzb(char c2) {
        return c2 == this.zza;
    }
}
