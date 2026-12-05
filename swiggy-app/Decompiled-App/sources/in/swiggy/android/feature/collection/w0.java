package in.swiggy.android.feature.collection;

import in.swiggy.android.discovery.models.ApiSource;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.l f48268a;
    public final in.swiggy.koordinates.core.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ApiSource f48269c;

    public w0(in.swiggy.android.tejas.feature.listing.l lVar, in.swiggy.koordinates.core.e eVar, ApiSource apiSource) {
        eVar.getClass();
        apiSource.getClass();
        this.f48268a = lVar;
        this.b = eVar;
        this.f48269c = apiSource;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof w0) {
            w0 w0Var = (w0) obj;
            if (this.f48268a == w0Var.f48268a && Intrinsics.e(this.b, w0Var.b) && this.f48269c == w0Var.f48269c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f48269c.hashCode() + ((this.b.hashCode() + (this.f48268a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PendingListingAfterFtue(collectionResponse=" + this.f48268a + ", location=" + this.b + ", apiSource=" + this.f48269c + ")";
    }
}
