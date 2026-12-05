package in.swiggy.android.tejas.im.clustercard.data;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends g {

    @NotNull
    private final ListingCardEntity<?> entity;

    public d(in.swiggy.android.tejas.feature.home.model.staggeredgrid.d dVar) {
        super(0);
        this.entity = dVar;
    }

    public final ListingCardEntity a() {
        return this.entity;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Intrinsics.e(this.entity, ((d) obj).entity);
    }

    public final int hashCode() {
        return this.entity.hashCode();
    }

    public final String toString() {
        return "StaggeredGrid(entity=" + this.entity + ")";
    }
}
