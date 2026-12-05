package com.swiggy.android.dw.expression;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements l {
    public final l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f25444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f25445d;

    public g(l lVar, l lVar2, l lVar3) {
        lVar.getClass();
        lVar2.getClass();
        lVar3.getClass();
        this.b = lVar;
        this.f25444c = lVar2;
        this.f25445d = lVar3;
    }

    @Override // com.swiggy.android.dw.expression.l
    public final u a(u uVar) {
        return (in.swiggy.android.feature.fingerprint.e.B(this.b.a(uVar), false) ? this.f25444c : this.f25445d).a(uVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.b, gVar.b) && Intrinsics.e(this.f25444c, gVar.f25444c) && Intrinsics.e(this.f25445d, gVar.f25445d);
    }

    public final int hashCode() {
        return this.f25445d.hashCode() + ((this.f25444c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Conditional(condition=" + this.b + ", whenTrue=" + this.f25444c + ", whenFalse=" + this.f25445d + ")";
    }
}
