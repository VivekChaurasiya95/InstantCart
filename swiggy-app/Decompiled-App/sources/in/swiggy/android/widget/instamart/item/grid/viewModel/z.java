package in.swiggy.android.widget.instamart.item.grid.viewModel;

import android.view.View;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.instamart_base.product.ListingVariantDisplayStyle;
import in.swiggy.android.instamart_base.product.ListingVariantInfo;
import in.swiggy.android.instamart_base.product.ListingVariantOption;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.widget.instamart.item.component.FestiveYGTIComponentV2PriceFirst;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class z extends x {
    public final in.swiggy.dls.im.componentkit.items.l P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(IMProductWithAnalytics iMProductWithAnalytics, AnalyticsData analyticsData, Function1 function1, kotlin.jvm.functions.d dVar, in.swiggy.android.imCart.listeners.k kVar, int i2, int i3, in.swiggy.android.analytics.interfaces.a aVar, String str, Map map, BusinessLine businessLine, in.swiggy.android.widget.instamart.item.kit.b bVar, Function0 function0, in.swiggy.android.imCart.y yVar, in.swiggy.android.listingkit.interfaces.k kVar2, Function1 function2, in.swiggy.dls.im.componentkit.items.l lVar, ObservableInt observableInt, boolean z, boolean z2, boolean z3, in.swiggy.android.widget.instamart.item.dependencies.a aVar2) {
        super(iMProductWithAnalytics, analyticsData, function1, dVar, kVar, i2, i3, aVar, str, map, businessLine, bVar, function0, yVar, kVar2, function2, lVar, observableInt, z, z2, z3, aVar2);
        j4.t(iMProductWithAnalytics, kVar, aVar, str, businessLine);
        kVar2.getClass();
        observableInt.getClass();
        aVar2.getClass();
        this.P = lVar;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.x
    public final in.swiggy.dls.im.componentkit.models.j M1(ListingVariantInfo listingVariantInfo, String str) {
        in.swiggy.dls.im.componentkit.models.d dVar;
        in.swiggy.dls.common_component_kit.model.l lVar;
        Float f2;
        List<ListingVariantOption> options;
        this.O = false;
        if (str != null && (listingVariantInfo == null || (options = listingVariantInfo.getOptions()) == null || !options.isEmpty())) {
            if ((listingVariantInfo != null ? listingVariantInfo.getDisplayStyle() : null) != ListingVariantDisplayStyle.DISPLAY_STYLE_INVALID) {
                in.swiggy.dls.im.componentkit.items.l lVar2 = this.P;
                int iW = in.swiggy.android.dish.dishviewmodels.h0.W(in.swiggy.android.dish.dishviewmodels.h0.W(-16777216, lVar2 != null ? lVar2.f83882a : null), lVar2 != null ? lVar2.o : null);
                int iE = androidx.core.graphics.b.e(iW, 102);
                int iE2 = androidx.core.graphics.b.e(iW, 178);
                int iE3 = androidx.core.graphics.b.e(iW, 51);
                in.swiggy.android.widget.instamart.item.dependencies.a aVar = this.H;
                float fQ = (lVar2 == null || (f2 = lVar2.r) == null) ? 4.0f : com.google.android.play.core.appupdate.b.Q(f2.floatValue(), ((in.swiggy.android.commons.utils.contextservice.b) aVar.b).f31949a);
                CornerRadius cornerRadius = new CornerRadius(Float.valueOf(fQ), Float.valueOf(fQ), Float.valueOf(fQ), Float.valueOf(fQ));
                in.swiggy.android.mvvm.services.k kVar = aVar.f74130h;
                in.swiggy.android.mvvm.services.k kVar2 = aVar.f74130h;
                int iN = kVar.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_1dp);
                in.swiggy.dls.common_component_kit.model.l lVarL1 = L1(listingVariantInfo != null ? listingVariantInfo.getDisplayStyle() : null);
                in.swiggy.dls.im.componentkit.models.d dVar2 = new in.swiggy.dls.im.componentkit.models.d(cornerRadius, new in.swiggy.dls.im.componentkit.models.e(iN, iE), in.swiggy.android.dish.dishviewmodels.h0.W(0, lVar2 != null ? lVar2.p : null), 8);
                in.swiggy.dls.im.componentkit.models.d dVar3 = new in.swiggy.dls.im.componentkit.models.d(cornerRadius, new in.swiggy.dls.im.componentkit.models.e(iN, iE3), in.swiggy.android.dish.dishviewmodels.h0.W(0, lVar2 != null ? lVar2.p : null), 8);
                ArrayList arrayList = new ArrayList();
                ListingVariantDisplayStyle displayStyle = listingVariantInfo != null ? listingVariantInfo.getDisplayStyle() : null;
                int i2 = displayStyle == null ? -1 : y.f74345a[displayStyle.ordinal()];
                if (i2 == 1) {
                    for (ListingVariantOption listingVariantOption : listingVariantInfo.getOptions()) {
                        if (StringsKt.u0(listingVariantOption.getValue()).toString().length() == 0) {
                            lVar = lVarL1;
                            dVar = dVar2;
                        } else {
                            boolean zEquals = str.equals(listingVariantOption.getId());
                            dVar = dVar2;
                            in.swiggy.dls.common_component_kit.model.l lVar3 = lVarL1;
                            lVar = lVar3;
                            N1(arrayList, new in.swiggy.dls.im.componentkit.models.h(TextStyleV2.CAPTION_NEUTRAL_MEDIUM, lVar3, new in.swiggy.dls.im.componentkit.models.a(zEquals ? iW : iE2), zEquals ? dVar : dVar3, listingVariantOption.getValue()), zEquals);
                        }
                        lVarL1 = lVar;
                        dVar2 = dVar;
                    }
                } else {
                    if (i2 != 2) {
                        return null;
                    }
                    for (ListingVariantOption listingVariantOption2 : listingVariantInfo.getOptions()) {
                        if (StringsKt.u0(listingVariantOption2.getValue()).toString().length() != 0) {
                            boolean zEquals2 = str.equals(listingVariantOption2.getId());
                            N1(arrayList, new in.swiggy.dls.im.componentkit.models.g(listingVariantOption2.getValue(), kVar2.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp), zEquals2 ? dVar2 : dVar3, lVarL1), zEquals2);
                        }
                    }
                }
                in.swiggy.dls.common_component_kit.model.l lVar4 = lVarL1;
                if (arrayList.isEmpty()) {
                    return null;
                }
                if (arrayList.size() > 1) {
                    this.O = true;
                }
                return new in.swiggy.dls.im.componentkit.models.j(arrayList, new in.swiggy.dls.im.componentkit.models.f(dVar3, lVar4, TextStyleV2.CAPTION_NEUTRAL_MEDIUM, new in.swiggy.dls.im.componentkit.models.a(iE2)), lVar2 != null ? lVar2.s.intValue() : this.E, kVar2.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp), 48);
            }
        }
        return null;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.x, in.swiggy.android.widget.instamart.item.grid.viewModel.u, in.swiggy.android.widget.instamart.item.grid.viewModel.q2, in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final List f1(View view) {
        view.getClass();
        ArrayList arrayList = new ArrayList();
        FestiveYGTIComponentV2PriceFirst festiveYGTIComponentV2PriceFirst = view instanceof FestiveYGTIComponentV2PriceFirst ? (FestiveYGTIComponentV2PriceFirst) view : null;
        if (festiveYGTIComponentV2PriceFirst == null) {
            return arrayList;
        }
        arrayList.add(new in.swiggy.android.mndutils.model.j(festiveYGTIComponentV2PriceFirst.getEntryView(), "IM_PDP_QUICK_OVERLAY_ENTRY_VIEW"));
        return arrayList;
    }
}
