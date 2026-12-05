package com.swiggy.android.dw.schema.properties;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class i0 extends m0 {

    @NotNull
    public static final h0 Companion = new h0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Lazy[] f26179d = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new com.swiggy.android.dw.schema.model.v2.h1(14)), null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f26180a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f26181c;

    public i0(float f2, int i2, int i3, List list) {
        if (2 != (i2 & 2)) {
            kotlinx.serialization.internal.a2.b(i2, 2, g0.f26163a.getDescriptor());
            throw null;
        }
        this.f26180a = (i2 & 1) == 0 ? 1.0f : f2;
        this.b = list;
        if ((i2 & 4) == 0) {
            this.f26181c = 0;
        } else {
            this.f26181c = i3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return Float.compare(this.f26180a, i0Var.f26180a) == 0 && Intrinsics.e(this.b, i0Var.b) && this.f26181c == i0Var.f26181c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f26181c) + androidx.camera.camera2.internal.l.d(Float.hashCode(this.f26180a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LinearGradient(width=");
        sb.append(this.f26180a);
        sb.append(", colors=");
        sb.append(this.b);
        sb.append(", angle=");
        return androidx.camera.camera2.internal.l.r(sb, this.f26181c, ")");
    }
}
