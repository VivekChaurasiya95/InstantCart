package com.swiggy.android.dw.expression;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements l {
    public final u b;

    public h(u uVar) {
        this.b = uVar;
    }

    @Override // com.swiggy.android.dw.expression.l
    public final u a(u uVar) {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && this.b.equals(((h) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Literal(value=" + this.b + ")";
    }
}
