package in.swiggy.android.tejas.feature.listing.grid;

import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.feature.search.suggestions.model.f;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends GridWidgetItem {

    @NotNull
    private final FavouriteItemStyle style;

    @NotNull
    private final List<f> suggestionList;

    public a(ArrayList arrayList, FavouriteItemStyle favouriteItemStyle) {
        this.suggestionList = arrayList;
        this.style = favouriteItemStyle;
    }

    public final List a() {
        return this.suggestionList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.suggestionList, aVar.suggestionList) && Intrinsics.e(this.style, aVar.style);
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem
    public final int getItemsCount() {
        return this.suggestionList.size();
    }

    public final FavouriteItemStyle getStyle() {
        return this.style;
    }

    public final int hashCode() {
        return this.style.hashCode() + (this.suggestionList.hashCode() * 31);
    }

    public final String toString() {
        return "GridGenericGlobalAutoSuggestionSection(suggestionList=" + this.suggestionList + ", style=" + this.style + ")";
    }
}
