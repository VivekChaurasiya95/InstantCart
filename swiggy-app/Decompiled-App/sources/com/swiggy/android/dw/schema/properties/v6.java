package com.swiggy.android.dw.schema.properties;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class v6 extends y6 {

    @NotNull
    public static final u6 Companion = new u6();
    public final int b;

    public /* synthetic */ v6(int i2, int i3) {
        if (1 == (i2 & 1)) {
            this.b = i3;
        } else {
            kotlinx.serialization.internal.a2.b(i2, 1, t6.f26264a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v6) && this.b == ((v6) obj).b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.j(this.b, "Fixed(repeatCount=", ")");
    }
}
