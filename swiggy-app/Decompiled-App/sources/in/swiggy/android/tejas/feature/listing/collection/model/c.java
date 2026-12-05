package in.swiggy.android.tejas.feature.listing.collection.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {
    private ArrayList<ListingCardEntity<?>> items = null;

    @NotNull
    private final LabelEntity label;
    private final int maxRestaurantsToDisplay;

    public c(int i2, LabelEntity labelEntity) {
        this.maxRestaurantsToDisplay = i2;
        this.label = labelEntity;
    }

    public final ArrayList a() {
        return this.items;
    }

    public final LabelEntity b() {
        return this.label;
    }

    public final int c() {
        return this.maxRestaurantsToDisplay;
    }

    public final void d(ArrayList arrayList) {
        this.items = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.maxRestaurantsToDisplay == cVar.maxRestaurantsToDisplay && Intrinsics.e(this.label, cVar.label) && Intrinsics.e(this.items, cVar.items);
    }

    public final int hashCode() {
        int iHashCode = (this.label.hashCode() + (Integer.hashCode(this.maxRestaurantsToDisplay) * 31)) * 31;
        ArrayList<ListingCardEntity<?>> arrayList = this.items;
        return iHashCode + (arrayList == null ? 0 : arrayList.hashCode());
    }

    public final String toString() {
        int i2 = this.maxRestaurantsToDisplay;
        LabelEntity labelEntity = this.label;
        ArrayList<ListingCardEntity<?>> arrayList = this.items;
        StringBuilder sb = new StringBuilder("ExpandableCta(maxRestaurantsToDisplay=");
        sb.append(i2);
        sb.append(", label=");
        sb.append(labelEntity);
        sb.append(", items=");
        return androidx.activity.a.l(")", sb, arrayList);
    }
}
