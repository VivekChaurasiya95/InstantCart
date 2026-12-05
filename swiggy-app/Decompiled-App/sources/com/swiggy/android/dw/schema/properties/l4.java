package com.swiggy.android.dw.schema.properties;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class l4 extends s4 {

    @NotNull
    public static final k4 Companion = new k4();
    public final String b;

    public /* synthetic */ l4(int i2, String str) {
        if (1 == (i2 & 1)) {
            this.b = str;
        } else {
            kotlinx.serialization.internal.a2.b(i2, 1, j4.f26196a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l4) && Intrinsics.e(this.b, ((l4) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("Color(color=", this.b, ")");
    }
}
