package in.swiggy.android.mvvm.home;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class l extends c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57590a;
    public final androidx.compose.foundation.lazy.b0 b;

    public l(String str, androidx.compose.foundation.lazy.b0 b0Var) {
        str.getClass();
        this.f57590a = str;
        this.b = b0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l) {
            l lVar = (l) obj;
            return Intrinsics.e(this.f57590a, lVar.f57590a) && this.b == lVar.b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f57590a.hashCode() * 31);
    }

    public final String toString() {
        return "GlobalBottomBarDeeplinkHandling(deeplink=" + this.f57590a + ", canHandleDeeplink=" + this.b + ")";
    }
}
