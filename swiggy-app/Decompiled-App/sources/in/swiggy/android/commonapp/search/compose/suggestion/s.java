package in.swiggy.android.commonapp.search.compose.suggestion;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.widget.compose.kit.h0;

/* JADX INFO: loaded from: classes4.dex */
public interface s {
    kotlin.jvm.internal.f a();

    default r b(ListingCardEntity listingCardEntity, q qVar) {
        listingCardEntity.getClass();
        h0 h0VarC = c(listingCardEntity, qVar);
        if (h0VarC != null) {
            return new r(h0VarC, (in.swiggy.android.accounts.components.ui.header.m) null, 6);
        }
        return null;
    }

    h0 c(ListingCardEntity listingCardEntity, q qVar);
}
