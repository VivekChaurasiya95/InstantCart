package in.swiggy.android.mxn.grid.viewmodels.browsabililty.data;

import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends GridWidgetItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f59536a;
    public final FavouriteItemStyle b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f59537c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f59538d = "widget_menu_browsability";

    public b(ArrayList arrayList, FavouriteItemStyle favouriteItemStyle, String str) {
        this.f59536a = arrayList;
        this.b = favouriteItemStyle;
        this.f59537c = str;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem
    public final int getItemsCount() {
        return this.f59536a.size();
    }
}
