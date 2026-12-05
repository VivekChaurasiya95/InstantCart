package in.swiggy.android.tejas.feature.home.transformers;

import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g extends HomeConfig {

    @NotNull
    private final List<ListingCardEntity<?>> listingCardEntity;

    public g(ArrayList arrayList) {
        super((String) null, 1, (DefaultConstructorMarker) null);
        this.listingCardEntity = arrayList;
    }

    public final List b() {
        return this.listingCardEntity;
    }
}
