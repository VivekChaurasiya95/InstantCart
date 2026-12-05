package in.swiggy.android.mxn.gifting.grid.viewmodel;

import androidx.work.impl.model.p;
import com.swiggy.presentation.food.v2.ThemeType;
import in.swiggy.android.deeplinks.processor.DiscoveryScreenLinkProcessor;
import in.swiggy.android.giftingCartKit.models.GiftingItemType;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.giftStore.ProductCardViewType;
import in.swiggy.android.tejas.giftStore.models.ProductCardWidgetDataModel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ProductCardViewType f59312a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f59313c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f59314d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlin.jvm.functions.d f59315e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f59316f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f59317g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final GridItemOrdering f59318h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ThemeType f59319i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.gradient.b f59320j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f59321k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.commonsui.exoplayerpool.c f59322l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public dagger.b f59323m;
    public in.swiggy.android.giftingCart.d n;

    public b(ProductCardViewType productCardViewType, int i2, int i3, int i4, String str, kotlin.jvm.functions.d dVar, int i5, int i6, GridItemOrdering gridItemOrdering, ThemeType themeType, in.swiggy.android.tejas.commons.gradient.b bVar) {
        productCardViewType.getClass();
        str.getClass();
        themeType.getClass();
        this.f59312a = productCardViewType;
        this.b = i2;
        this.f59313c = i4;
        this.f59314d = str;
        this.f59315e = dVar;
        this.f59316f = i5;
        this.f59317g = i6;
        this.f59318h = gridItemOrdering;
        this.f59319i = themeType;
        this.f59320j = bVar;
    }

    public final int a(ProductCardWidgetDataModel productCardWidgetDataModel) {
        if (productCardWidgetDataModel instanceof ProductCardWidgetDataModel.MartItem) {
            in.swiggy.android.giftingCart.d dVar = this.n;
            if (dVar != null) {
                return dVar.c(((ProductCardWidgetDataModel.MartItem) productCardWidgetDataModel).getProduct().getItem().getProductId(), GiftingItemType.INSTAMART);
            }
            Intrinsics.l(DiscoveryScreenLinkProcessor.QUERY_PARAM_OPEN_GIFTING_CART);
            throw null;
        }
        if (!(productCardWidgetDataModel instanceof ProductCardWidgetDataModel.FoodItem)) {
            p.j();
            return 0;
        }
        in.swiggy.android.giftingCart.d dVar2 = this.n;
        if (dVar2 == null) {
            Intrinsics.l(DiscoveryScreenLinkProcessor.QUERY_PARAM_OPEN_GIFTING_CART);
            throw null;
        }
        String str = ((ProductCardWidgetDataModel.FoodItem) productCardWidgetDataModel).getDishItem().getData().getMenuItem().mId;
        str.getClass();
        return dVar2.c(str, GiftingItemType.FOOD);
    }
}
