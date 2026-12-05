package com.swiggy.android.dw.schema.model.v2;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class f extends w {

    @NotNull
    public static final e Companion = new e();
    public final int b;

    public /* synthetic */ f(int i2, com.swiggy.android.dw.schema.properties.f fVar) {
        if ((i2 & 1) != 0) {
            this.b = fVar.f26159a;
        } else {
            com.swiggy.android.dw.schema.properties.f.Companion.getClass();
            this.b = 1;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.b == ((f) obj).b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b);
    }

    public final String toString() {
        return defpackage.w.D("BoxChildProperties(layoutAlignment=", com.swiggy.android.dw.schema.properties.f.a(this.b), ")");
    }

    public f(int i2) {
        this.b = i2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f() {
        this(1);
        com.swiggy.android.dw.schema.properties.f.Companion.getClass();
    }
}
