package com.swiggy.android.dw.schema.properties;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class w1 extends a2 {

    @NotNull
    public static final v1 Companion = new v1();
    public final j2 b;

    public /* synthetic */ w1(int i2, j2 j2Var) {
        if (1 == (i2 & 1)) {
            this.b = j2Var;
        } else {
            kotlinx.serialization.internal.a2.b(i2, 1, u1.f26268a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w1) && Intrinsics.e(this.b, ((w1) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Image(style=" + this.b + ")";
    }
}
