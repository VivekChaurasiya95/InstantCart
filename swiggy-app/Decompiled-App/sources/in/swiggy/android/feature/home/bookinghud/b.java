package in.swiggy.android.feature.home.bookinghud;

import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorderStyle;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends GridWidgetItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f48984a;
    public final Padding b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WidgetBorderStyle f48985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f48986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f48987e;

    public b(ArrayList arrayList, Padding padding, WidgetBorderStyle widgetBorderStyle, String str, boolean z) {
        this.f48984a = arrayList;
        this.b = padding;
        this.f48985c = widgetBorderStyle;
        this.f48986d = str;
        this.f48987e = z;
    }

    @Override // in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem
    public final int getItemsCount() {
        return this.f48984a.size();
    }
}
