package com.swiggy.android.dw.expression;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements l {
    public final TokenType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f25447c;

    public j(TokenType tokenType, l lVar) {
        tokenType.getClass();
        lVar.getClass();
        this.b = tokenType;
        this.f25447c = lVar;
    }

    @Override // com.swiggy.android.dw.expression.l
    public final u a(u uVar) {
        u uVarA = this.f25447c.a(uVar);
        int[] iArr = i.f25446a;
        TokenType tokenType = this.b;
        int i2 = iArr[tokenType.ordinal()];
        if (i2 == 1) {
            return new o(!in.swiggy.android.feature.fingerprint.e.B(uVarA, false));
        }
        if (i2 != 2) {
            if (i2 == 3) {
                return in.swiggy.android.feature.fingerprint.e.g0(uVarA).a();
            }
            com.google.gson.internal.c.t(defpackage.w.k("Unsupported unary operator ", tokenType.getSymbol()));
            return null;
        }
        v vVarG0 = in.swiggy.android.feature.fingerprint.e.g0(uVarA);
        double d2 = vVarG0.f25458a;
        Long l2 = vVarG0.b;
        return ((l2 == null || l2.longValue() == Long.MIN_VALUE) ? new v(-d2, null) : new v(-d2, Long.valueOf(-l2.longValue()))).a();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.b == jVar.b && Intrinsics.e(this.f25447c, jVar.f25447c);
    }

    public final int hashCode() {
        return this.f25447c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "Unary(operator=" + this.b + ", operand=" + this.f25447c + ")";
    }
}
