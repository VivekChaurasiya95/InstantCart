package com.swiggy.android.dw.schema.properties;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class e4 extends i4 {

    @NotNull
    public static final d4 Companion = new d4();
    public final int b;

    public /* synthetic */ e4(int i2, int i3) {
        if (1 == (i2 & 1)) {
            this.b = i3;
        } else {
            kotlinx.serialization.internal.a2.b(i2, 1, c4.f26144a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e4) && this.b == ((e4) obj).b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.j(this.b, "Fixed(repeatCount=", ")");
    }

    public e4(int i2) {
        this.b = i2;
    }
}
