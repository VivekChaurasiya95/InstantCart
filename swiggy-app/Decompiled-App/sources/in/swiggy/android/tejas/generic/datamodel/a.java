package in.swiggy.android.tejas.generic.datamodel;

import defpackage.w;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final long priceInPaise;

    public a(long j2) {
        this.priceInPaise = j2;
    }

    public final long a() {
        return this.priceInPaise;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.priceInPaise == ((a) obj).priceInPaise;
    }

    public final int hashCode() {
        return Long.hashCode(this.priceInPaise);
    }

    public final String toString() {
        return w.h(this.priceInPaise, "MoneyDataModel(priceInPaise=", ")");
    }
}
