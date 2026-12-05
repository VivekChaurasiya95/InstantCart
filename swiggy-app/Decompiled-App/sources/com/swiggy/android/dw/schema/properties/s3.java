package com.swiggy.android.dw.schema.properties;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class s3 extends x3 {

    @NotNull
    public static final r3 Companion = new r3();
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f26254c;

    public /* synthetic */ s3(int i2, float f2, float f3) {
        if (3 != (i2 & 3)) {
            kotlinx.serialization.internal.a2.b(i2, 3, q3.f26245a.getDescriptor());
            throw null;
        }
        this.b = f2;
        this.f26254c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s3)) {
            return false;
        }
        s3 s3Var = (s3) obj;
        return Float.compare(this.b, s3Var.b) == 0 && Float.compare(this.f26254c, s3Var.f26254c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f26254c) + (Float.hashCode(this.b) * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.n("DashLine(lineGap=", this.b, ", dashLength=", this.f26254c, ")");
    }

    public s3(float f2, float f3) {
        this.b = f2;
        this.f26254c = f3;
    }
}
