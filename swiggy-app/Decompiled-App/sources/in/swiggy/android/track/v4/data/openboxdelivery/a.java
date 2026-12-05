package in.swiggy.android.track.v4.data.openboxdelivery;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.feature.openboxdelivery.models.c;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends ListingCardEntity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f66526a;

    public a(c cVar) {
        super(null, null, false, null, 15, null);
        this.f66526a = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.f66526a;
    }
}
