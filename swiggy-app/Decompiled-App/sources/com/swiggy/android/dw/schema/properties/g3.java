package com.swiggy.android.dw.schema.properties;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class g3 extends h3 {

    @NotNull
    public static final f3 Companion = new f3();
    public final String b;

    public /* synthetic */ g3(int i2, String str) {
        if (1 == (i2 & 1)) {
            this.b = str;
        } else {
            kotlinx.serialization.internal.a2.b(i2, 1, e3.f26154a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g3) && Intrinsics.e(this.b, ((g3) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("Solid(color=", this.b, ")");
    }

    public g3(String str) {
        str.getClass();
        this.b = str;
    }
}
