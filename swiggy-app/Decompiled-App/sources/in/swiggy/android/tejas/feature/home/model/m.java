package in.swiggy.android.tejas.feature.home.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class m {
    private final boolean isNextPageAvailable;
    private final String nextEnrichedEndPoint;
    private final String nextPageId;
    private final Long nextPageOffset;
    private final in.swiggy.android.tejas.feature.listing.pagination.model.a pageOffset;
    private final int paginationPosition;

    public /* synthetic */ m(boolean z, String str, int i2, in.swiggy.android.tejas.feature.listing.pagination.model.a aVar, String str2, int i3) {
        this(z, str, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? null : aVar, (i3 & 16) != 0 ? null : str2, (Long) null);
    }

    public final String a() {
        return this.nextEnrichedEndPoint;
    }

    public final String b() {
        return this.nextPageId;
    }

    public final Long c() {
        return this.nextPageOffset;
    }

    public final in.swiggy.android.tejas.feature.listing.pagination.model.a d() {
        return this.pageOffset;
    }

    public final int e() {
        return this.paginationPosition;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.isNextPageAvailable == mVar.isNextPageAvailable && Intrinsics.e(this.nextPageId, mVar.nextPageId) && this.paginationPosition == mVar.paginationPosition && Intrinsics.e(this.pageOffset, mVar.pageOffset) && Intrinsics.e(this.nextEnrichedEndPoint, mVar.nextEnrichedEndPoint) && Intrinsics.e(this.nextPageOffset, mVar.nextPageOffset);
    }

    public final boolean f() {
        return this.isNextPageAvailable;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.isNextPageAvailable) * 31;
        String str = this.nextPageId;
        int iB = androidx.camera.camera2.internal.l.b(this.paginationPosition, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
        in.swiggy.android.tejas.feature.listing.pagination.model.a aVar = this.pageOffset;
        int iHashCode2 = (iB + (aVar == null ? 0 : aVar.hashCode())) * 31;
        String str2 = this.nextEnrichedEndPoint;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l2 = this.nextPageOffset;
        return iHashCode3 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        boolean z = this.isNextPageAvailable;
        String str = this.nextPageId;
        int i2 = this.paginationPosition;
        in.swiggy.android.tejas.feature.listing.pagination.model.a aVar = this.pageOffset;
        String str2 = this.nextEnrichedEndPoint;
        Long l2 = this.nextPageOffset;
        StringBuilder sbH = com.google.android.gms.internal.mlkit_genai_prompt.a.h("PaginationResponse(isNextPageAvailable=", ", nextPageId=", str, z, ", paginationPosition=");
        sbH.append(i2);
        sbH.append(", pageOffset=");
        sbH.append(aVar);
        sbH.append(", nextEnrichedEndPoint=");
        sbH.append(str2);
        sbH.append(", nextPageOffset=");
        sbH.append(l2);
        sbH.append(")");
        return sbH.toString();
    }

    public m(boolean z, String str, int i2, in.swiggy.android.tejas.feature.listing.pagination.model.a aVar, String str2, Long l2) {
        this.isNextPageAvailable = z;
        this.nextPageId = str;
        this.paginationPosition = i2;
        this.pageOffset = aVar;
        this.nextEnrichedEndPoint = str2;
        this.nextPageOffset = l2;
    }
}
