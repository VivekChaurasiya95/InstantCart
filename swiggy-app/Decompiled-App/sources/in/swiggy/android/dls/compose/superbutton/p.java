package in.swiggy.android.dls.compose.superbutton;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class p extends _COROUTINE.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f44513e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f44514f;

    public p(float f2, String str) {
        this.f44513e = f2;
        this.f44514f = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return androidx.compose.ui.unit.g.c(this.f44513e, pVar.f44513e) && Intrinsics.e(this.f44514f, pVar.f44514f);
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.f44513e) * 31;
        String str = this.f44514f;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("ManualWidth(width=", androidx.compose.ui.unit.g.d(this.f44513e), ", subLabel=", this.f44514f, ")");
    }
}
