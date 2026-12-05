package in.swiggy.android.track.v4.data;

import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends ListingCardEntity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f66415a;
    public final boolean b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(s sVar, boolean z) {
        super(null, null, false, null, 15, null);
        sVar.getClass();
        this.f66415a = sVar;
        this.b = z;
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.f66415a;
    }
}
