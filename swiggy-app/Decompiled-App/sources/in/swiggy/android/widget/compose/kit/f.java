package in.swiggy.android.widget.compose.kit;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public interface f {
    Set a();

    default int b(ListingCardEntity listingCardEntity) {
        return 1;
    }

    h0 c(ListingCardEntity listingCardEntity, h hVar);

    default List d(ListingCardEntity listingCardEntity, h hVar) {
        listingCardEntity.getClass();
        return kotlin.collections.a0.k(c(listingCardEntity, hVar));
    }
}
