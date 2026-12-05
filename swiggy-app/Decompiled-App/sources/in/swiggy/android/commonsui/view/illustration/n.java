package in.swiggy.android.commonsui.view.illustration;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f32856a;
    public final m b;

    public n(m mVar, m mVar2) {
        this.f32856a = mVar;
        this.b = mVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.e(this.f32856a, nVar.f32856a) && Intrinsics.e(this.b, nVar.b);
    }

    public final int hashCode() {
        m mVar = this.f32856a;
        int iHashCode = (mVar == null ? 0 : mVar.hashCode()) * 31;
        m mVar2 = this.b;
        return iHashCode + (mVar2 != null ? mVar2.hashCode() : 0);
    }

    public final String toString() {
        return "ErrorUiData(loggedInStateTemplate=" + this.f32856a + ", loggedOutStateTemplate=" + this.b + ")";
    }
}
