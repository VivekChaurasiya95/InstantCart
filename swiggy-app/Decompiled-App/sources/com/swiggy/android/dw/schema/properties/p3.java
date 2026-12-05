package com.swiggy.android.dw.schema.properties;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class p3 extends x3 {

    @NotNull
    public static final o3 Companion = new o3();
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f26236c;

    public /* synthetic */ p3(int i2, float f2, float f3) {
        if (3 != (i2 & 3)) {
            kotlinx.serialization.internal.a2.b(i2, 3, n3.f26228a.getDescriptor());
            throw null;
        }
        this.b = f2;
        this.f26236c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p3)) {
            return false;
        }
        p3 p3Var = (p3) obj;
        return Float.compare(this.b, p3Var.b) == 0 && Float.compare(this.f26236c, p3Var.f26236c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f26236c) + (Float.hashCode(this.b) * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.n("DashDottedLine(lineGap=", this.b, ", dashLength=", this.f26236c, ")");
    }
}
