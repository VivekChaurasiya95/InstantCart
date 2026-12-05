package in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    @NotNull
    private final List<ListingCardEntity<?>> cardListStateActive;

    @NotNull
    private final List<ListingCardEntity<?>> cardListStateInActive;

    public f(ArrayList arrayList, ArrayList arrayList2) {
        this.cardListStateActive = arrayList;
        this.cardListStateInActive = arrayList2;
    }

    public final List a() {
        return this.cardListStateActive;
    }

    public final List b() {
        return this.cardListStateInActive;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.cardListStateActive, fVar.cardListStateActive) && Intrinsics.e(this.cardListStateInActive, fVar.cardListStateInActive);
    }

    public final int hashCode() {
        return this.cardListStateInActive.hashCode() + (this.cardListStateActive.hashCode() * 31);
    }

    public final String toString() {
        return "ClusterWidgetToggledStatesInfo(cardListStateActive=" + this.cardListStateActive + ", cardListStateInActive=" + this.cardListStateInActive + ")";
    }
}
