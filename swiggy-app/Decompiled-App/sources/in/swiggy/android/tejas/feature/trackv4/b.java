package in.swiggy.android.tejas.feature.trackv4;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends ListingCardEntity {

    @NotNull
    private final a data;

    public b(a aVar) {
        super(null, null, false, null, 15, null);
        this.data = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }
}
