package com.swiggy.android.dw.schema.properties;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class z1 extends a2 {

    @NotNull
    public static final y1 Companion = new y1();
    public final l6 b;

    public /* synthetic */ z1(int i2, l6 l6Var) {
        if (1 == (i2 & 1)) {
            this.b = l6Var;
        } else {
            kotlinx.serialization.internal.a2.b(i2, 1, x1.f26286a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z1) && Intrinsics.e(this.b, ((z1) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Text(style=" + this.b + ")";
    }
}
