package com.google.android.exoplayer2.trackselection;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p[] f19286a;
    public int b;

    public s(p... pVarArr) {
        this.f19286a = pVarArr;
        int length = pVarArr.length;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || s.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f19286a, ((s) obj).f19286a);
    }

    public final int hashCode() {
        if (this.b == 0) {
            this.b = 527 + Arrays.hashCode(this.f19286a);
        }
        return this.b;
    }
}
