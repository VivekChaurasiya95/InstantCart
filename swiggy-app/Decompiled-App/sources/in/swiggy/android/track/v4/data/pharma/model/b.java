package in.swiggy.android.track.v4.data.pharma.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends ListingCardEntity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f66573a;

    public b(a aVar) {
        super(null, null, false, null, 15, null);
        this.f66573a = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.e(this.f66573a, ((b) obj).f66573a);
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.f66573a;
    }

    public final int hashCode() {
        return this.f66573a.hashCode();
    }

    public final String toString() {
        return "CalloutWidgetEntity(data=" + this.f66573a + ")";
    }
}
