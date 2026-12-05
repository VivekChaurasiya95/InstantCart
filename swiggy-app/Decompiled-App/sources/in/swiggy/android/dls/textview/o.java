package in.swiggy.android.dls.textview;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f45220a;
    public final y b;

    public o(String str, y yVar) {
        str.getClass();
        this.f45220a = str;
        this.b = yVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.e(this.f45220a, oVar.f45220a) && Intrinsics.e(this.b, oVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f45220a.hashCode() * 31;
        y yVar = this.b;
        return iHashCode + (yVar == null ? 0 : yVar.hashCode());
    }

    public final String toString() {
        return "TextSpan(value=" + this.f45220a + ", style=" + this.b + ")";
    }
}
