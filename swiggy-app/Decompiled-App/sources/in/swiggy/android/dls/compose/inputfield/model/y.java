package in.swiggy.android.dls.compose.inputfield.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class y extends z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f44439a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v f44440c;

    public y(String str, boolean z, v vVar) {
        this.f44439a = str;
        this.b = z;
        this.f44440c = vVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return Intrinsics.e(this.f44439a, yVar.f44439a) && this.b == yVar.b && Intrinsics.e(this.f44440c, yVar.f44440c);
    }

    public final int hashCode() {
        String str = this.f44439a;
        int iC = defpackage.w.c((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
        v vVar = this.f44440c;
        return iC + (vVar != null ? vVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("Unfilled(hintText=", this.f44439a, ", isEnabled=", this.b, ", textFieldRHS=");
        sbR.append(this.f44440c);
        sbR.append(")");
        return sbR.toString();
    }
}
