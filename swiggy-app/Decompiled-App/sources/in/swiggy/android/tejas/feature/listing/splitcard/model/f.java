package in.swiggy.android.tejas.feature.listing.splitcard.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f extends ListingCardEntity {

    @NotNull
    private final ArrayList<ListingCardEntity<?>> cards;

    @NotNull
    private final g data;

    public f(g gVar, ArrayList arrayList) {
        super(null, null, false, null, 15, null);
        this.data = gVar;
        this.cards = arrayList;
    }

    public final ArrayList a() {
        return this.cards;
    }

    public final g b() {
        return this.data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.data, fVar.data) && Intrinsics.e(this.cards, fVar.cards);
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.data;
    }

    public final int hashCode() {
        return this.cards.hashCode() + (this.data.hashCode() * 31);
    }

    public final String toString() {
        return "SplitCardTabEntity(data=" + this.data + ", cards=" + this.cards + ")";
    }
}
