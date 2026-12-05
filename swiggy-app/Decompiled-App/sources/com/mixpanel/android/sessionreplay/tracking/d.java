package com.mixpanel.android.sessionreplay.tracking;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23803a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f23804c;

    public d(float f2, int i2, int i3) {
        this.f23803a = i2;
        this.b = i3;
        this.f23804c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f23803a == dVar.f23803a && this.b == dVar.b && Float.compare(this.f23804c, dVar.f23804c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f23804c) + l.b(this.b, Integer.hashCode(this.f23803a) * 31, 31);
    }

    public final String toString() {
        return androidx.activity.a.h(this.f23804c, ")", w.u("BitmapScale(width=", ", height=", this.f23803a, this.b, ", scale="));
    }
}
