package in.swiggy.android.tejas.im.clustercard.data;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.im.itemscard.data.ItemsCollectionCardEntity;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends g {

    @NotNull
    private final ListingCardEntity<?> entity;

    public c(ItemsCollectionCardEntity itemsCollectionCardEntity) {
        super(0);
        this.entity = itemsCollectionCardEntity;
    }

    public final ListingCardEntity a() {
        return this.entity;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.entity, ((c) obj).entity);
    }

    public final int hashCode() {
        return this.entity.hashCode();
    }

    public final String toString() {
        return "ItemCollectionCard(entity=" + this.entity + ")";
    }
}
