package com.swiggy.android.dw.schema.properties;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class e1 {

    @NotNull
    public static final d1 Companion = new d1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26153a;
    public final String b;

    public /* synthetic */ e1(int i2, String str, String str2) {
        if (3 != (i2 & 3)) {
            kotlinx.serialization.internal.a2.b(i2, 3, c1.f26142a.getDescriptor());
            throw null;
        }
        this.f26153a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e1)) {
            return false;
        }
        e1 e1Var = (e1) obj;
        return Intrinsics.e(this.f26153a, e1Var.f26153a) && Intrinsics.e(this.b, e1Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f26153a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("DataBinding(property=", this.f26153a, ", expression=", this.b, ")");
    }
}
