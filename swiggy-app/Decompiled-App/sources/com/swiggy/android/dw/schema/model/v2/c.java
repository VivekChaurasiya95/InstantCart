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
public final class c extends u {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Lazy[] f26009d = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new com.swiggy.android.dw.schema.model.v1.r0(22)), null};
    public final m1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f26010c;

    public /* synthetic */ c(int i2, m1 m1Var, f fVar) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, a.f25991a.getDescriptor());
            throw null;
        }
        this.b = m1Var;
        if ((i2 & 2) == 0) {
            this.f26010c = new f();
        } else {
            this.f26010c = fVar;
        }
    }

    public static c c(c cVar, m1 m1Var) {
        f fVar = cVar.f26010c;
        m1Var.getClass();
        fVar.getClass();
        return new c(m1Var, fVar);
    }

    @Override // com.swiggy.android.dw.schema.model.v2.u
    public final m1 a() {
        return this.b;
    }

    @Override // com.swiggy.android.dw.schema.model.v2.u
    public final w b() {
        return this.f26010c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f26010c, cVar.f26010c);
    }

    public final int hashCode() {
        return Integer.hashCode(this.f26010c.b) + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "BoxChild(child=" + this.b + ", properties=" + this.f26010c + ")";
    }

    public c(m1 m1Var, f fVar) {
        m1Var.getClass();
        fVar.getClass();
        this.b = m1Var;
        this.f26010c = fVar;
    }
}
