package com.swiggy.android.dw.schema.properties;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class a5 extends b5 {

    @NotNull
    public static final z4 Companion = new z4();
    public final int b;

    public /* synthetic */ a5(int i2, int i3) {
        if (1 == (i2 & 1)) {
            this.b = i3;
        } else {
            kotlinx.serialization.internal.a2.b(i2, 1, y4.f26293a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a5) && this.b == ((a5) obj).b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.j(this.b, "PartialVisible(percentage=", ")");
    }
}
