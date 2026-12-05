package com.swiggy.android.dw.schema.properties;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class u0 extends v0 {

    @NotNull
    public static final t0 Companion = new t0();
    public final String b;

    public /* synthetic */ u0(int i2, String str) {
        if (1 == (i2 & 1)) {
            this.b = str;
        } else {
            kotlinx.serialization.internal.a2.b(i2, 1, s0.f26252a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u0) && Intrinsics.e(this.b, ((u0) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("Deeplink(link=", this.b, ")");
    }

    public u0(String str) {
        str.getClass();
        this.b = str;
    }
}
