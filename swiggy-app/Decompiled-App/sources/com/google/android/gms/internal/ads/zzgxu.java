package com.google.android.gms.internal.ads;

import defpackage.w;
import java.io.IOException;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class zzgxu extends IOException {
    /* JADX WARN: Illegal instructions before constructor call */
    public zzgxu(long j2, long j3, int i2, Throwable th) {
        Locale locale = Locale.US;
        StringBuilder sbS = w.s(j2, "Pos: ", ", limit: ");
        sbS.append(j3);
        sbS.append(", len: ");
        sbS.append(i2);
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(sbS.toString()), th);
    }

    public zzgxu() {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.");
    }

    public zzgxu(Throwable th) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
    }
}
