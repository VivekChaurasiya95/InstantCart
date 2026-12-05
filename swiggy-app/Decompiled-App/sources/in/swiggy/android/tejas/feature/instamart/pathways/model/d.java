package in.swiggy.android.tejas.feature.instamart.pathways.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends ListingCardEntity {

    @NotNull
    private final c data;

    @NotNull
    private final String id;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(c cVar, String str) {
        super(null, null, false, null, 15, null);
        str.getClass();
        this.data = cVar;
        this.id = str;
    }

    public final c a() {
        return this.data;
    }

    public final String b() {
        return this.id;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.data, dVar.data) && Intrinsics.e(this.id, dVar.id);
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }

    public final int hashCode() {
        return this.id.hashCode() + (this.data.hashCode() * 31);
    }

    public final String toString() {
        return "PathwayWidgetEntity(data=" + this.data + ", id=" + this.id + ")";
    }
}
