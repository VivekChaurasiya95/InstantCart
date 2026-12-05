package in.swiggy.android.widget.rxcards.viewmodels.item;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.LayoutAlignment;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;

/* JADX INFO: loaded from: classes8.dex */
public abstract class f extends k {
    public final int A0;
    public final int C0;
    public final boolean c1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(RestaurantEntity restaurantEntity, Integer num, Integer num2, LayoutAlignment layoutAlignment, WidgetType widgetType, String str, int i2, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, String str2, kotlin.jvm.functions.c cVar2, boolean z, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar, String str3, String str4) {
        super(restaurantEntity, num, num2, layoutAlignment, widgetType, str, i2, cVar, kVar, aVar, str2, cVar2, null, z, bVar, str3, str4, 4096);
        restaurantEntity.getClass();
        str.getClass();
        cVar.getClass();
        kVar.getClass();
        aVar.getClass();
        str2.getClass();
        kVar.n(in.swiggy.android.commonsui.ui.g.dimen_112dp);
        this.A0 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_68dp) + T0();
        this.C0 = TextColor.TEXT_COLOR_LOW_EMPHASIS.getColorAttr();
        this.c1 = (this.G.f69611h.length() > 0 || this.v) && restaurantEntity.getData().q();
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.item.k, in.swiggy.android.widget.rxcards.viewmodels.q
    public abstract int T0();

    @Override // in.swiggy.android.widget.rxcards.viewmodels.item.k
    public final int Y0() {
        return this.A0;
    }

    public abstract in.swiggy.android.dls.onelabel.e f1();

    public final in.swiggy.android.dls.span.e h1() {
        boolean z = this.v;
        String str = this.q;
        if (!z) {
            str.getClass();
            return new in.swiggy.android.dls.span.e(str);
        }
        char[] cArr = in.swiggy.android.dls.span.a.f45189a;
        str.getClass();
        return in.swiggy.android.dls.span.a.b(str, TextStyle.BODY3_REGULAR);
    }
}
