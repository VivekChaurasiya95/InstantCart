package com.swiggy.android.dw.schema.properties;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class b6 extends c6 {

    @NotNull
    public static final a6 Companion = new a6();
    public final String b;

    public /* synthetic */ b6(int i2, String str) {
        if (1 == (i2 & 1)) {
            this.b = str;
        } else {
            kotlinx.serialization.internal.a2.b(i2, 1, z5.f26297a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b6) && Intrinsics.e(this.b, ((b6) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("Plain(text=", this.b, ")");
    }

    public b6(String str) {
        str.getClass();
        this.b = str;
    }
}
