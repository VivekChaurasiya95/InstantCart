package com.swiggy.android.dw.schema.properties;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class j extends q {

    @NotNull
    public static final i Companion = new i();
    public final int b;

    public /* synthetic */ j(int i2, int i3) {
        if (1 == (i2 & 1)) {
            this.b = i3;
        } else {
            kotlinx.serialization.internal.a2.b(i2, 1, h.f26173a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && this.b == ((j) obj).b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.j(this.b, "IntValue(value=", ")");
    }

    public j(int i2) {
        this.b = i2;
    }
}
