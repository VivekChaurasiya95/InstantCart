package in.swiggy.android.tejas.feature.listing.collection.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h extends ListingCardEntity {

    @NotNull
    private final g data;

    public h(g gVar) {
        super(null, null, false, null, 15, null);
        this.data = gVar;
    }

    public final g a() {
        return this.data;
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }
}
