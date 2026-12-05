package in.swiggy.dls.componentkit.orderitemcard.models;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81364a;

    public a(String str) {
        this.f81364a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f81364a.equals(((a) obj).f81364a);
    }

    public final int hashCode() {
        return this.f81364a.hashCode() + (Boolean.hashCode(true) * 31);
    }

    public final String toString() {
        return w.D("AlreadyRated(fullWidth=true, label=", this.f81364a, ")");
    }
}
