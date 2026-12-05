package in.swiggy.android.tejas.feature.menu.swiggyone;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends ListingCardEntity {

    @NotNull
    private final SwiggyOneInfo data;

    @NotNull
    private final String widgetId;

    public a(SwiggyOneInfo swiggyOneInfo) {
        super(null, null, false, null, 15, null);
        this.data = swiggyOneInfo;
        this.widgetId = "null";
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }
}
