package in.swiggy.android.compose.search.result.filters;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class c0 implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36693a;
    public final a0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f36694c;

    public c0(String str, a0 a0Var, boolean z) {
        str.getClass();
        this.f36693a = str;
        this.b = a0Var;
        this.f36694c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return Intrinsics.e(this.f36693a, c0Var.f36693a) && Intrinsics.e(this.b, c0Var.b) && this.f36694c == c0Var.f36694c;
    }

    public final int hashCode() {
        int iHashCode = this.f36693a.hashCode() * 31;
        a0 a0Var = this.b;
        return Boolean.hashCode(this.f36694c) + ((iHashCode + (a0Var == null ? 0 : a0Var.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("QuickFacetSelected(chipId=");
        sb.append(this.f36693a);
        sb.append(", facet=");
        sb.append(this.b);
        sb.append(", hasChipAnchor=");
        return defpackage.w.q(sb, this.f36694c, ")");
    }
}
