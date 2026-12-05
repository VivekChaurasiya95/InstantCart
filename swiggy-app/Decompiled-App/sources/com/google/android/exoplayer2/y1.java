package com.google.android.exoplayer2;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class y1 extends t1 {
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f19938c;

    public y1() {
        this.b = false;
        this.f19938c = false;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof y1)) {
            return false;
        }
        y1 y1Var = (y1) obj;
        return this.f19938c == y1Var.f19938c && this.b == y1Var.b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.b), Boolean.valueOf(this.f19938c)});
    }

    public y1(boolean z) {
        this.b = true;
        this.f19938c = z;
    }
}
