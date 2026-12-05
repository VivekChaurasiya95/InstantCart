package in.swiggy.android.clusterwidget.masthead;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f31250a;
    public final String b;

    public f(boolean z, String str) {
        str.getClass();
        this.f31250a = z;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f31250a == fVar.f31250a && Intrinsics.e(this.b, fVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.f31250a) * 31);
    }

    public final String toString() {
        return com.appsflyer.internal.k.h("MastheadAssetFetchResponse(status=", ", url=", this.b, this.f31250a, ")");
    }
}
