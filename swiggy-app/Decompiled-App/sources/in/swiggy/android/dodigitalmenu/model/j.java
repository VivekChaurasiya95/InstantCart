package in.swiggy.android.dodigitalmenu.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f45981a;
    public final String b;

    public j(int i2, String str) {
        str.getClass();
        this.f45981a = i2;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f45981a == jVar.f45981a && Intrinsics.e(this.b, jVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.f45981a) * 31);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.k(this.f45981a, "ShowingTimer(durationSeconds=", ", title=", this.b, ")");
    }
}
