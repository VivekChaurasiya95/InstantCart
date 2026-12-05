package in.swiggy.android.widget.restaurant.collection.header.compose.factory;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RestaurantCollectionHeaderV1Style f77165a;
    public final RestaurantCollectionHeaderPreviousRow b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f77166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f77167d;

    public c(RestaurantCollectionHeaderV1Style restaurantCollectionHeaderV1Style, RestaurantCollectionHeaderPreviousRow restaurantCollectionHeaderPreviousRow, Integer num, String str) {
        restaurantCollectionHeaderV1Style.getClass();
        restaurantCollectionHeaderPreviousRow.getClass();
        this.f77165a = restaurantCollectionHeaderV1Style;
        this.b = restaurantCollectionHeaderPreviousRow;
        this.f77166c = num;
        this.f77167d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f77165a == cVar.f77165a && this.b == cVar.b && Intrinsics.e(this.f77166c, cVar.f77166c) && Intrinsics.e(this.f77167d, cVar.f77167d);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f77165a.hashCode() * 31)) * 31;
        Integer num = this.f77166c;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.f77167d;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "RestaurantCollectionHeaderHostContext(v1Style=" + this.f77165a + ", previousProducedRow=" + this.b + ", analyticsPosition=" + this.f77166c + ", occurrenceId=" + this.f77167d + ")";
    }
}
