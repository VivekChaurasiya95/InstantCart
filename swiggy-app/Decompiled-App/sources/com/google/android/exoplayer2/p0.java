package com.google.android.exoplayer2;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class p0 extends t1 {
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f18101c;

    public p0() {
        this.b = false;
        this.f18101c = false;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) obj;
        return this.f18101c == p0Var.f18101c && this.b == p0Var.b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.b), Boolean.valueOf(this.f18101c)});
    }

    public p0(boolean z) {
        this.b = true;
        this.f18101c = z;
    }
}
