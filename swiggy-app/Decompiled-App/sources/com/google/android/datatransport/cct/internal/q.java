package com.google.android.datatransport.cct.internal;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class q extends b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f16678a;
    public final byte[] b;

    public q(byte[] bArr, byte[] bArr2) {
        this.f16678a = bArr;
        this.b = bArr2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b0) {
            b0 b0Var = (b0) obj;
            boolean z = b0Var instanceof q;
            q qVar = (q) b0Var;
            if (Arrays.equals(this.f16678a, z ? qVar.f16678a : qVar.f16678a)) {
                q qVar2 = (q) b0Var;
                if (Arrays.equals(this.b, z ? qVar2.b : qVar2.b)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) ^ ((Arrays.hashCode(this.f16678a) ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "ExperimentIds{clearBlob=" + Arrays.toString(this.f16678a) + ", encryptedBlob=" + Arrays.toString(this.b) + "}";
    }
}
