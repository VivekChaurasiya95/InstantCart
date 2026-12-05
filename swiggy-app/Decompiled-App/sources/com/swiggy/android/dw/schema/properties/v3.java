package com.swiggy.android.dw.schema.properties;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class v3 extends x3 {

    @NotNull
    public static final u3 Companion = new u3();
    public final float b;

    public /* synthetic */ v3(float f2, int i2) {
        if (1 == (i2 & 1)) {
            this.b = f2;
        } else {
            kotlinx.serialization.internal.a2.b(i2, 1, t3.f26262a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v3) && Float.compare(this.b, ((v3) obj).b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b);
    }

    public final String toString() {
        return androidx.appcompat.widget.a1.j("DottedLine(lineGap=", this.b, ")");
    }

    public v3(float f2) {
        this.b = f2;
    }
}
