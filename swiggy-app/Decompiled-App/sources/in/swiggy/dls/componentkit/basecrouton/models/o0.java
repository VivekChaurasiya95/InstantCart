package in.swiggy.dls.componentkit.basecrouton.models;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80107a;
    public final p0 b;

    public o0(String str, p0 p0Var) {
        str.getClass();
        this.f80107a = str;
        this.b = p0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        return Intrinsics.e(this.f80107a, o0Var.f80107a) && Intrinsics.e(this.b, o0Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.f80107a.hashCode() * 31;
        p0 p0Var = this.b;
        return iHashCode + (p0Var == null ? 0 : p0Var.hashCode());
    }

    public final String toString() {
        return "TextConfig(text=" + this.f80107a + ", style=" + this.b + ")";
    }

    public /* synthetic */ o0(String str) {
        this(str, null);
    }
}
