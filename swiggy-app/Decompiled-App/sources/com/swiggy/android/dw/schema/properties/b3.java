package com.swiggy.android.dw.schema.properties;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class b3 extends c3 {

    @NotNull
    public static final a3 Companion = new a3();
    public final String b;

    public /* synthetic */ b3(int i2, String str) {
        if (1 == (i2 & 1)) {
            this.b = str;
        } else {
            kotlinx.serialization.internal.a2.b(i2, 1, z2.f26296a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b3) && Intrinsics.e(this.b, ((b3) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("Solid(color=", this.b, ")");
    }

    public b3(String str) {
        str.getClass();
        this.b = str;
    }
}
