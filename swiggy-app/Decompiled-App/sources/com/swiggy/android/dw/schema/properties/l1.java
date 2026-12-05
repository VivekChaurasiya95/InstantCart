package com.swiggy.android.dw.schema.properties;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class l1 extends p1 {

    @NotNull
    public static final k1 Companion = new k1();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Lazy[] f26212d = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new com.swiggy.android.dw.schema.model.v2.h1(18))};
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x2 f26213c;

    public /* synthetic */ l1(int i2, String str, x2 x2Var) {
        if (3 != (i2 & 3)) {
            kotlinx.serialization.internal.a2.b(i2, 3, j1.f26191a.getDescriptor());
            throw null;
        }
        this.b = str;
        this.f26213c = x2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l1)) {
            return false;
        }
        l1 l1Var = (l1) obj;
        return Intrinsics.e(this.b, l1Var.b) && Intrinsics.e(this.f26213c, l1Var.f26213c);
    }

    public final int hashCode() {
        return this.f26213c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "ImageData(id=" + this.b + ", src=" + this.f26213c + ")";
    }
}
