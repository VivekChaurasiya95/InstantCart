package com.swiggy.android.dw.schema.properties;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class o1 extends p1 {

    @NotNull
    public static final n1 Companion = new n1();
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f26233c;

    public /* synthetic */ o1(int i2, String str, String str2) {
        if (3 != (i2 & 3)) {
            kotlinx.serialization.internal.a2.b(i2, 3, m1.f26220a.getDescriptor());
            throw null;
        }
        this.b = str;
        this.f26233c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o1)) {
            return false;
        }
        o1 o1Var = (o1) obj;
        return Intrinsics.e(this.b, o1Var.b) && Intrinsics.e(this.f26233c, o1Var.f26233c);
    }

    public final int hashCode() {
        return this.f26233c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("TextData(id=", this.b, ", text=", this.f26233c, ")");
    }

    public o1(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.b = str;
        this.f26233c = str2;
    }
}
