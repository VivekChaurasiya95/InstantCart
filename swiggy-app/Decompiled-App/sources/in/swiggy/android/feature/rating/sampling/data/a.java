package in.swiggy.android.feature.rating.sampling.data;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RefreshPageType f49908a;
    public final String b;

    public a(RefreshPageType refreshPageType, String str) {
        refreshPageType.getClass();
        this.f49908a = refreshPageType;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f49908a == aVar.f49908a && Intrinsics.e(this.b, aVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f49908a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "RatingRefreshPayload(pageType=" + this.f49908a + ", refreshType=" + this.b + ")";
    }
}
