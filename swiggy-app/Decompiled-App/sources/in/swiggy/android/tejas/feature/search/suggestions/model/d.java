package in.swiggy.android.tejas.feature.search.suggestions.model;

import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d {
    private final GridLayout layout;

    @NotNull
    private final List<c> suggestions;

    public d(ArrayList arrayList, GridLayout gridLayout) {
        this.suggestions = arrayList;
        this.layout = gridLayout;
    }

    public final GridLayout a() {
        return this.layout;
    }

    public final List b() {
        return this.suggestions;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.suggestions, dVar.suggestions) && Intrinsics.e(this.layout, dVar.layout);
    }

    public final int hashCode() {
        int iHashCode = this.suggestions.hashCode() * 31;
        GridLayout gridLayout = this.layout;
        return iHashCode + (gridLayout == null ? 0 : gridLayout.hashCode());
    }

    public final String toString() {
        return "InlineSuggestionContainer(suggestions=" + this.suggestions + ", layout=" + this.layout + ")";
    }
}
