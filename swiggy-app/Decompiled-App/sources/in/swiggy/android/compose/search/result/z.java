package in.swiggy.android.compose.search.result;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37215a;
    public final String b;

    public z(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f37215a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return Intrinsics.e(this.f37215a, zVar.f37215a) && Intrinsics.e(this.b, zVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f37215a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("SearchResultMarketplace(marketplaceId=", this.f37215a, ", businessLineId=", this.b, ")");
    }
}
