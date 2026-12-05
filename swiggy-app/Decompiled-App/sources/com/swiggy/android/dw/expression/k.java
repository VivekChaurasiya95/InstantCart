package com.swiggy.android.dw.expression;

/* JADX INFO: loaded from: classes4.dex */
public final class k implements l {
    public final String b;

    public k(String str) {
        this.b = str;
    }

    @Override // com.swiggy.android.dw.expression.l
    public final u a(u uVar) {
        String str = this.b;
        if (str.equals("data")) {
            return uVar;
        }
        kotlinx.io.a.q(defpackage.w.D("Unknown variable '", str, "'"));
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k) && this.b.equals(((k) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("Variable(name=", this.b, ")");
    }
}
