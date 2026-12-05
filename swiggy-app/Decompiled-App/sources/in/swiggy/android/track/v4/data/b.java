package in.swiggy.android.track.v4.data;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends ListingCardEntity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66435a;

    public b() {
        super(null, null, false, null, 15, null);
        this.f66435a = "Error while parsing track/mutating widgets";
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.f66435a;
    }
}
