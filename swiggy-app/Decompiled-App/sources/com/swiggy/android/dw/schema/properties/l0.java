package com.swiggy.android.dw.schema.properties;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class l0 extends m0 {

    @NotNull
    public static final k0 Companion = new k0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f26211a;
    public final String b;

    public l0(String str, float f2, int i2) {
        this.f26211a = (i2 & 1) == 0 ? 1.0f : f2;
        if ((i2 & 2) == 0) {
            this.b = "#000000";
        } else {
            this.b = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) obj;
        return Float.compare(this.f26211a, l0Var.f26211a) == 0 && Intrinsics.e(this.b, l0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Float.hashCode(this.f26211a) * 31);
    }

    public final String toString() {
        return "Solid(width=" + this.f26211a + ", color=" + this.b + ")";
    }
}
