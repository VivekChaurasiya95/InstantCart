package in.swiggy.android.tejas.feature.home.transformers;

import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends HomeConfig {

    @NotNull
    private final List<ListingCardEntity<?>> listingCardEntity;

    public d(ArrayList arrayList) {
        super((String) null, 1, (DefaultConstructorMarker) null);
        this.listingCardEntity = arrayList;
    }

    public final List b() {
        return this.listingCardEntity;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Intrinsics.e(this.listingCardEntity, ((d) obj).listingCardEntity);
    }

    public final int hashCode() {
        return this.listingCardEntity.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("FooterLayout(listingCardEntity=", ")", this.listingCardEntity);
    }
}
