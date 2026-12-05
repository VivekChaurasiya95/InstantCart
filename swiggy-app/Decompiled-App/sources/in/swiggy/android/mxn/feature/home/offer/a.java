package in.swiggy.android.mxn.feature.home.offer;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends d {
    public final String A1;
    public final int y1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(in.swiggy.android.analytics.interfaces.a aVar, p pVar, int i2, in.swiggy.android.tejas.feature.menu.offer.model.c cVar, int i3, io.reactivex.internal.disposables.a aVar2, WidgetVariant widgetVariant, String str, String str2, BusinessLine businessLine, in.swiggy.android.widget.instamart.item.kit.b bVar, GridItemOrdering gridItemOrdering) {
        super(aVar, pVar, i2, cVar, 0, 0, i3, "menu", aVar2, widgetVariant, str, str2, businessLine, bVar, gridItemOrdering, null);
        aVar.getClass();
        pVar.getClass();
        cVar.getClass();
        str.getClass();
        businessLine.getClass();
        this.y1 = i2;
        this.A1 = "menu";
    }

    @Override // in.swiggy.android.mxn.feature.home.offer.d, in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b, in.swiggy.android.listingkit.interfaces.r
    public final Integer getPosition() {
        return Integer.valueOf(this.y1);
    }

    @Override // in.swiggy.android.mxn.feature.home.offer.d, in.swiggy.android.listingkit.interfaces.r
    public final String j() {
        return this.A1;
    }
}
