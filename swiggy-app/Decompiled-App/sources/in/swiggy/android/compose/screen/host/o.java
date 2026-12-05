package in.swiggy.android.compose.screen.host;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f35317a;
    public final String b;

    public o(boolean z, String str) {
        this.f35317a = z;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f35317a == oVar.f35317a && Intrinsics.e(this.b, oVar.b);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f35317a) * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return com.appsflyer.internal.k.h("CollectionBackgroundUiState(useSecondaryBackground=", ", serverColor=", this.b, this.f35317a, ")");
    }
}
