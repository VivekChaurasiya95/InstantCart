package in.swiggy.android.dodigitalmenu.viewmodel;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f46511a;
    public final String b;

    public y(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f46511a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return Intrinsics.e(this.f46511a, yVar.f46511a) && Intrinsics.e(this.b, yVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f46511a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("NextCategoryInfo(id=", this.f46511a, ", name=", this.b, ")");
    }
}
