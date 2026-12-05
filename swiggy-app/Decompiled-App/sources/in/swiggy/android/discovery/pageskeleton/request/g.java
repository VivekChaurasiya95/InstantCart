package in.swiggy.android.discovery.pageskeleton.request;

import in.swiggy.android.tejas.commons.error.s;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f42068a;
    public final String b;

    public /* synthetic */ g(String str, int i2) {
        this((s) null, (i2 & 2) != 0 ? null : str);
    }

    public final s a() {
        return this.f42068a;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f42068a, gVar.f42068a) && Intrinsics.e(this.b, gVar.b);
    }

    public final int hashCode() {
        s sVar = this.f42068a;
        int iHashCode = (sVar == null ? 0 : sVar.hashCode()) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "Failure(error=" + this.f42068a + ", errorMessage=" + this.b + ")";
    }

    public g(s sVar, String str) {
        this.f42068a = sVar;
        this.b = str;
    }
}
