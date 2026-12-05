package com.swiggy.android.dw.renderer.commons;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f25466a;
    public final float b;

    public c(float f2, float f3) {
        this.f25466a = f2;
        this.b = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Float.compare(this.f25466a, cVar.f25466a) == 0 && Float.compare(this.b, cVar.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.f25466a) * 31);
    }

    public final String toString() {
        return l.n("Point(x=", this.f25466a, ", y=", this.b, ")");
    }
}
