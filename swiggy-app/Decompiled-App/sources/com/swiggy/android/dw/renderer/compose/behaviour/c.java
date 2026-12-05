package com.swiggy.android.dw.renderer.compose.behaviour;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f25481a;
    public final long b;

    public c(long j2, long j3) {
        this.f25481a = j2;
        this.b = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return androidx.compose.ui.geometry.b.b(this.f25481a, cVar.f25481a) && androidx.compose.ui.geometry.b.b(this.b, cVar.b);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.f25481a) * 31);
    }

    public final String toString() {
        return l.q("LinearGradientOffsets(start=", androidx.compose.ui.geometry.b.i(this.f25481a), ", end=", androidx.compose.ui.geometry.b.i(this.b), ")");
    }
}
