package com.swiggy.android.dw.expression;

/* JADX INFO: loaded from: classes4.dex */
public final class p implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f25453a;

    public p(double d2) {
        this.f25453a = d2;
        if (Math.abs(d2) <= Double.MAX_VALUE) {
            return;
        }
        com.google.gson.internal.c.t("Decimal value must be finite");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p) && Double.compare(this.f25453a, ((p) obj).f25453a) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f25453a);
    }

    public final String toString() {
        return "DecimalValue(value=" + this.f25453a + ")";
    }
}
