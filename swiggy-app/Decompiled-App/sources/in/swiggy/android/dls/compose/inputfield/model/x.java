package in.swiggy.android.dls.compose.inputfield.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class x extends z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f44436a;
    public final v b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f44437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.facebook.appevents.cloudbridge.c f44438d;

    public x(String str, v vVar, boolean z, com.facebook.appevents.cloudbridge.c cVar, int i2) {
        vVar = (i2 & 2) != 0 ? null : vVar;
        z = (i2 & 4) != 0 ? false : z;
        cVar = (i2 & 8) != 0 ? null : cVar;
        this.f44436a = str;
        this.b = vVar;
        this.f44437c = z;
        this.f44438d = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return Intrinsics.e(this.f44436a, xVar.f44436a) && Intrinsics.e(this.b, xVar.b) && this.f44437c == xVar.f44437c && Intrinsics.e(this.f44438d, xVar.f44438d);
    }

    public final int hashCode() {
        String str = this.f44436a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        v vVar = this.b;
        int iC = defpackage.w.c((iHashCode + (vVar == null ? 0 : vVar.hashCode())) * 31, 31, this.f44437c);
        com.facebook.appevents.cloudbridge.c cVar = this.f44438d;
        return iC + (cVar != null ? cVar.hashCode() : 0);
    }

    public final String toString() {
        return "Typing(hintText=" + this.f44436a + ", textFieldRHS=" + this.b + ", isError=" + this.f44437c + ", textFieldLHS=" + this.f44438d + ")";
    }
}
