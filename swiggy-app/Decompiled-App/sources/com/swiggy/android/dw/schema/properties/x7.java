package com.swiggy.android.dw.schema.properties;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class x7 extends c8 {

    @NotNull
    public static final w7 Companion = new w7();
    public final float b;

    public /* synthetic */ x7(float f2, int i2) {
        if (1 == (i2 & 1)) {
            this.b = f2;
        } else {
            kotlinx.serialization.internal.a2.b(i2, 1, v7.f26275a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x7) && Float.compare(this.b, ((x7) obj).b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b);
    }

    public final String toString() {
        return androidx.appcompat.widget.a1.j("Absolute(value=", this.b, ")");
    }

    public x7(float f2) {
        this.b = f2;
    }
}
