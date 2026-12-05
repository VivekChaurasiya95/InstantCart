package com.swiggy.android.dw.schema.properties;

import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class q0 extends v0 {

    @NotNull
    public static final p0 Companion = new p0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Lazy[] f26242d = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new com.swiggy.android.dw.schema.model.v2.h1(16))};
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f26243c;

    public /* synthetic */ q0(int i2, String str, Map map) {
        if (1 != (i2 & 1)) {
            kotlinx.serialization.internal.a2.b(i2, 1, o0.f26232a.getDescriptor());
            throw null;
        }
        this.b = str;
        if ((i2 & 2) == 0) {
            this.f26243c = kotlin.collections.p0.c();
        } else {
            this.f26243c = map;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) obj;
        return Intrinsics.e(this.b, q0Var.b) && Intrinsics.e(this.f26243c, q0Var.f26243c);
    }

    public final int hashCode() {
        return this.f26243c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "Action(actionId=" + this.b + ", metadata=" + this.f26243c + ")";
    }
}
