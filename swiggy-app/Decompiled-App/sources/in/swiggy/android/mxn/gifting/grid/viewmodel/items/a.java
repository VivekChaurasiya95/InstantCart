package in.swiggy.android.mxn.gifting.grid.viewmodel.items;

import android.view.View;
import com.google.android.exoplayer2.util.k;
import com.swiggy.presentation.food.v2.ThemeType;
import in.swiggy.android.giftingCart.d;
import in.swiggy.android.mndutils.model.j;
import in.swiggy.android.tejas.giftStore.ProductCardViewType;
import in.swiggy.android.tejas.giftStore.models.ProductCardWidgetDataModel;
import in.swiggy.dls.giftstore_component_kit.product_item.view.HamperCardView;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.z;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends b {
    public final int A;
    public final String B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(ProductCardWidgetDataModel productCardWidgetDataModel, int i2, int i3, String str, ThemeType themeType, ProductCardViewType productCardViewType, in.swiggy.android.tejas.commons.gradient.b bVar, k kVar, Function1 function1, d dVar, in.swiggy.android.commonsui.exoplayerpool.c cVar) {
        super(productCardWidgetDataModel, i2, i3, str, themeType, productCardViewType, bVar, kVar, function1, dVar, cVar);
        productCardWidgetDataModel.getClass();
        str.getClass();
        themeType.getClass();
        productCardViewType.getClass();
        this.A = i3;
        this.B = str;
    }

    @Override // in.swiggy.android.mxn.gifting.grid.viewmodel.items.b
    public final String I0() {
        return this.B;
    }

    @Override // in.swiggy.android.mxn.gifting.grid.viewmodel.items.b
    public final List K0(View view) {
        List listC;
        HamperCardView hamperCardView = view instanceof HamperCardView ? (HamperCardView) view : null;
        return (hamperCardView == null || (listC = z.c(new j(hamperCardView.getEntryView(), "IM_PDP_QUICK_OVERLAY_ENTRY_VIEW"))) == null) ? EmptyList.f87280a : listC;
    }

    @Override // in.swiggy.android.mxn.gifting.grid.viewmodel.items.b
    public final int M0() {
        return this.A;
    }
}
