package com.swiggy.android.dw.schema.properties;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class p4 extends s4 {

    @NotNull
    public static final o4 Companion = new o4();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Lazy[] f26237c = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new l3(9))};
    public final x2 b;

    public /* synthetic */ p4(int i2, x2 x2Var) {
        if (1 == (i2 & 1)) {
            this.b = x2Var;
        } else {
            kotlinx.serialization.internal.a2.b(i2, 1, n4.f26229a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p4) && Intrinsics.e(this.b, ((p4) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Network(src=" + this.b + ")";
    }

    public p4(x2 x2Var) {
        this.b = x2Var;
    }
}
