package in.swiggy.android.tejas.feature.listing.navigation.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e {

    @NotNull
    private final List<ListingCardEntity<?>> cards;

    @NotNull
    private final d navigation;

    public e(d dVar, List list) {
        dVar.getClass();
        this.navigation = dVar;
        this.cards = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.navigation, eVar.navigation) && Intrinsics.e(this.cards, eVar.cards);
    }

    public final int hashCode() {
        return this.cards.hashCode() + (this.navigation.hashCode() * 31);
    }

    public final String toString() {
        return "NestedNavigation(navigation=" + this.navigation + ", cards=" + this.cards + ")";
    }
}
