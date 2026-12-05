package in.swiggy.android.compose.screen.host;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class ub {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35717a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f35718c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f35719d;

    public ub(int i2, String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        this.f35717a = i2;
        this.b = str;
        this.f35718c = str2;
        this.f35719d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ub)) {
            return false;
        }
        ub ubVar = (ub) obj;
        return this.f35717a == ubVar.f35717a && Intrinsics.e(this.b, ubVar.b) && Intrinsics.e(this.f35718c, ubVar.f35718c) && Intrinsics.e(this.f35719d, ubVar.f35719d);
    }

    public final int hashCode() {
        int iB = defpackage.w.b(defpackage.w.b(Integer.hashCode(this.f35717a) * 31, 31, this.b), 31, this.f35718c);
        String str = this.f35719d;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.w(androidx.compose.ui.unit.a.n(this.f35717a, "MenuErrorUiData(illustrationResId=", ", title=", this.b, ", description="), this.f35718c, ", actionButtonText=", this.f35719d, ")");
    }
}
