package com.swiggy.android.dw.schema.model.v1;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class n0 extends x {

    @NotNull
    public static final m0 Companion = new m0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Lazy[] f25932d = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new s(25)), null};
    public final f1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q0 f25933c;

    public /* synthetic */ n0(int i2, f1 f1Var, q0 q0Var) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, l0.f25930a.getDescriptor());
            throw null;
        }
        this.b = f1Var;
        if ((i2 & 2) == 0) {
            this.f25933c = new q0();
        } else {
            this.f25933c = q0Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return Intrinsics.e(this.b, n0Var.b) && Intrinsics.e(this.f25933c, n0Var.f25933c);
    }

    public final int hashCode() {
        return Float.hashCode(this.f25933c.b) + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "StackChild(child=" + this.b + ", properties=" + this.f25933c + ")";
    }
}
