package in.swiggy.android.tejas.feature.listing.mastheadsearch.model;

import com.swiggy.gandalf.widgets.v2.NavBarConfig;
import in.swiggy.android.tejas.commons.feature.listing.searchbar.model.SearchBarEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @NotNull
    private final NavBarConfig navBarConfig;
    private final SearchBarEntity searchBar;

    @NotNull
    private final GridEntity widget;

    public c(GridEntity gridEntity, SearchBarEntity searchBarEntity, NavBarConfig navBarConfig) {
        this.widget = gridEntity;
        this.searchBar = searchBarEntity;
        this.navBarConfig = navBarConfig;
    }

    public final NavBarConfig a() {
        return this.navBarConfig;
    }

    public final SearchBarEntity b() {
        return this.searchBar;
    }

    public final GridEntity c() {
        return this.widget;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.widget, cVar.widget) && Intrinsics.e(this.searchBar, cVar.searchBar) && Intrinsics.e(this.navBarConfig, cVar.navBarConfig);
    }

    public final int hashCode() {
        int iHashCode = this.widget.hashCode() * 31;
        SearchBarEntity searchBarEntity = this.searchBar;
        return this.navBarConfig.hashCode() + ((iHashCode + (searchBarEntity == null ? 0 : searchBarEntity.hashCode())) * 31);
    }

    public final String toString() {
        return "MastHeadSearchWidget(widget=" + this.widget + ", searchBar=" + this.searchBar + ", navBarConfig=" + this.navBarConfig + ")";
    }
}
