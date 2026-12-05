package in.swiggy.android.tejas.feature.listing.grid.transformer.v2.textbox;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridTextBox;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h extends ListingCardEntity {

    @NotNull
    private final GridTextBox data;

    @NotNull
    private final String widgetId;

    public h(GridTextBox gridTextBox) {
        super(null, null, false, null, 15, null);
        this.data = gridTextBox;
        this.widgetId = "null";
    }

    public final GridTextBox a() {
        return this.data;
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }
}
