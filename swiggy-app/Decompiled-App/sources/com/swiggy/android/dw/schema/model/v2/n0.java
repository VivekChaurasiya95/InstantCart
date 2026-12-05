package com.swiggy.android.dw.schema.model.v2;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class n0 extends u {

    @NotNull
    public static final m0 Companion = new m0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Lazy[] f26072d = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new s(8)), null};
    public final m1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q0 f26073c;

    public /* synthetic */ n0(int i2, m1 m1Var, q0 q0Var) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, l0.f26069a.getDescriptor());
            throw null;
        }
        this.b = m1Var;
        if ((i2 & 2) == 0) {
            this.f26073c = new q0();
        } else {
            this.f26073c = q0Var;
        }
    }

    public static n0 c(n0 n0Var, m1 m1Var) {
        q0 q0Var = n0Var.f26073c;
        m1Var.getClass();
        q0Var.getClass();
        return new n0(m1Var, q0Var);
    }

    @Override // com.swiggy.android.dw.schema.model.v2.u
    public final m1 a() {
        return this.b;
    }

    @Override // com.swiggy.android.dw.schema.model.v2.u
    public final w b() {
        return this.f26073c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return Intrinsics.e(this.b, n0Var.b) && Intrinsics.e(this.f26073c, n0Var.f26073c);
    }

    public final int hashCode() {
        return Float.hashCode(this.f26073c.b) + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "StackChild(child=" + this.b + ", properties=" + this.f26073c + ")";
    }

    public n0(m1 m1Var, q0 q0Var) {
        m1Var.getClass();
        q0Var.getClass();
        this.b = m1Var;
        this.f26073c = q0Var;
    }
}
