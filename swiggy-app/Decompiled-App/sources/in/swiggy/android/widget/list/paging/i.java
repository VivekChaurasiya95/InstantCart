package in.swiggy.android.widget.list.paging;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WidgetListLoadSource f74681a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f74682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ListingCardEntity f74683d;

    public i(WidgetListLoadSource widgetListLoadSource, int i2, String str, ListingCardEntity listingCardEntity) {
        widgetListLoadSource.getClass();
        this.f74681a = widgetListLoadSource;
        this.b = i2;
        this.f74682c = str;
        this.f74683d = listingCardEntity;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f74681a == iVar.f74681a && this.b == iVar.b && Intrinsics.e(this.f74682c, iVar.f74682c) && Intrinsics.e(this.f74683d, iVar.f74683d);
    }

    public final int hashCode() {
        int iB = androidx.camera.camera2.internal.l.b(this.b, this.f74681a.hashCode() * 31, 31);
        String str = this.f74682c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        ListingCardEntity listingCardEntity = this.f74683d;
        return iHashCode + (listingCardEntity != null ? listingCardEntity.hashCode() : 0);
    }

    public final String toString() {
        return "WidgetEntityContext(source=" + this.f74681a + ", position=" + this.b + ", pageOffset=" + this.f74682c + ", previousRenderedEntity=" + this.f74683d + ")";
    }
}
