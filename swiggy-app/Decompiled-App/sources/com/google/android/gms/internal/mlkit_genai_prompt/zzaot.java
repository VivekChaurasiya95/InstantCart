package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.gson.internal.c;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class zzaot {
    public static final byte[] zza;

    static {
        byte[] bArr = new byte[0];
        zza = bArr;
        ByteBuffer.wrap(bArr);
        try {
            new zzanr(bArr, 0, 0, false, null).zza(0);
        } catch (zzaou e2) {
            c.q(e2);
        }
    }

    public static int zza(boolean z) {
        return z ? 1231 : 1237;
    }

    public static int zzb(int i2, byte[] bArr, int i3, int i4) {
        for (int i5 = i3; i5 < i3 + i4; i5++) {
            i2 = (i2 * 31) + bArr[i5];
        }
        return i2;
    }
}
