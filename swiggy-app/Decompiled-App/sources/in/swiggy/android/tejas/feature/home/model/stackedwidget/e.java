package in.swiggy.android.tejas.feature.home.model.stackedwidget;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends ListingCardEntity {

    @NotNull
    private final f data;

    public e(f fVar) {
        super(null, null, false, null, 15, null);
        this.data = fVar;
    }

    public final f a() {
        return this.data;
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }
}
