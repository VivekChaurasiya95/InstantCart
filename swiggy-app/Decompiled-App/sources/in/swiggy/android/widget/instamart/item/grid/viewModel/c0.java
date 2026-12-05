package in.swiggy.android.widget.instamart.item.grid.viewModel;

import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.addbutton.AddItemButtonV2Variant;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.instamart_base.product.FlashSalePrice;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.ListingVariantDisplayStyle;
import in.swiggy.android.instamart_base.product.ListingVariantInfo;
import in.swiggy.android.instamart_base.product.ListingVariantOption;
import in.swiggy.android.instamart_base.product.Offer;
import in.swiggy.android.instamart_base.product.OfferHighlights;
import in.swiggy.android.instamart_base.product.Price;
import in.swiggy.android.instamart_base.product.SalePrice;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import in.swiggy.android.widget.instamart.item.component.FullWidthHorizontalComponent;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class c0 extends w1 implements in.swiggy.android.widget.instamart.item.component.v0, in.swiggy.android.widget.instamart.item.kit.c {
    public final Lazy A0;
    public int A1;
    public final Lazy C0;
    public Boolean C1;
    public final ObservableField T1;
    public in.swiggy.android.widget.instamart.item.kit.interfaces.c U1;
    public final IMProductWithAnalytics Z;
    public final WidgetVariant c0;
    public final Lazy c1;
    public final Lazy e1;
    public final Lazy g1;
    public final in.swiggy.android.widget.instamart.item.dependencies.a p0;
    public final Lazy p1;
    public final Lazy x1;
    public in.swiggy.dls.im.componentkit.items.n0 y1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(IMProductWithAnalytics iMProductWithAnalytics, AnalyticsData analyticsData, Function1 function1, kotlin.jvm.functions.d dVar, in.swiggy.android.imCart.listeners.k kVar, int i2, int i3, in.swiggy.android.analytics.interfaces.a aVar, String str, Map map, BusinessLine businessLine, in.swiggy.android.widget.instamart.item.kit.b bVar, Function1 function2, in.swiggy.android.widget.instamart.item.kit.model.a aVar2, in.swiggy.android.commonsui.exoplayerpool.c cVar, in.swiggy.android.imCart.y yVar, in.swiggy.android.listingkit.interfaces.k kVar2, Function1 function3, ObservableInt observableInt, boolean z, WidgetVariant widgetVariant, boolean z2, in.swiggy.android.widget.instamart.item.dependencies.a aVar3, boolean z3) {
        super(iMProductWithAnalytics, analyticsData, function1, dVar, kVar, i2, i3, aVar, str, map, businessLine, bVar, null, function2, aVar2, null, cVar, yVar, kVar2, function3, observableInt, z, z2, aVar3, 6422528);
        j4.t(iMProductWithAnalytics, kVar, aVar, str, businessLine);
        cVar.getClass();
        kVar2.getClass();
        observableInt.getClass();
        widgetVariant.getClass();
        aVar3.getClass();
        this.Z = iMProductWithAnalytics;
        this.c0 = widgetVariant;
        this.p0 = aVar3;
        this.A0 = LazyKt.lazy(new in.swiggy.android.widget.deal.and.offer.compose.h(z3, i3, this));
        final int i4 = 0;
        this.C0 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.a0
            public final /* synthetic */ c0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                c0 c0Var = this.b;
                switch (i5) {
                    case 0:
                        int iIntValue = (int) (((Number) c0Var.A0.getF87262a()).intValue() * 0.4f);
                        int iN = c0Var.p0.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_108dp);
                        if (iIntValue < iN) {
                            iIntValue = iN;
                        }
                        return Integer.valueOf(iIntValue);
                    case 1:
                        return Integer.valueOf(c0Var.p0.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp));
                    case 2:
                        int iIntValue2 = (((Number) c0Var.A0.getF87262a()).intValue() - ((Number) c0Var.C0.getF87262a()).intValue()) - ((Number) c0Var.c1.getF87262a()).intValue();
                        return Integer.valueOf(iIntValue2 >= 0 ? iIntValue2 : 0);
                    case 3:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar4 = c0Var.p0;
                        return Boolean.valueOf(in.swiggy.android.utils.k.o((float) ((in.swiggy.android.commons.utils.contextservice.b) aVar4.b).b.d(), aVar4.b) > 410.0f);
                    case 4:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar5 = c0Var.p0;
                        return new in.swiggy.dls.common_component_kit.model.l(aVar5.f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp), aVar5.f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp), 10);
                    default:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar6 = c0Var.p0;
                        return new Pair(Integer.valueOf(aVar6.f74130h.a(in.swiggy.android.widget_instamart_item.b.light_blue_30)), Integer.valueOf(aVar6.f74130h.a(in.swiggy.android.widget_instamart_item.b.color_1A02060C)));
                }
            }
        });
        final int i5 = 1;
        this.c1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.a0
            public final /* synthetic */ c0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                c0 c0Var = this.b;
                switch (i6) {
                    case 0:
                        int iIntValue = (int) (((Number) c0Var.A0.getF87262a()).intValue() * 0.4f);
                        int iN = c0Var.p0.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_108dp);
                        if (iIntValue < iN) {
                            iIntValue = iN;
                        }
                        return Integer.valueOf(iIntValue);
                    case 1:
                        return Integer.valueOf(c0Var.p0.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp));
                    case 2:
                        int iIntValue2 = (((Number) c0Var.A0.getF87262a()).intValue() - ((Number) c0Var.C0.getF87262a()).intValue()) - ((Number) c0Var.c1.getF87262a()).intValue();
                        return Integer.valueOf(iIntValue2 >= 0 ? iIntValue2 : 0);
                    case 3:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar4 = c0Var.p0;
                        return Boolean.valueOf(in.swiggy.android.utils.k.o((float) ((in.swiggy.android.commons.utils.contextservice.b) aVar4.b).b.d(), aVar4.b) > 410.0f);
                    case 4:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar5 = c0Var.p0;
                        return new in.swiggy.dls.common_component_kit.model.l(aVar5.f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp), aVar5.f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp), 10);
                    default:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar6 = c0Var.p0;
                        return new Pair(Integer.valueOf(aVar6.f74130h.a(in.swiggy.android.widget_instamart_item.b.light_blue_30)), Integer.valueOf(aVar6.f74130h.a(in.swiggy.android.widget_instamart_item.b.color_1A02060C)));
                }
            }
        });
        final int i6 = 2;
        this.e1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.a0
            public final /* synthetic */ c0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                c0 c0Var = this.b;
                switch (i7) {
                    case 0:
                        int iIntValue = (int) (((Number) c0Var.A0.getF87262a()).intValue() * 0.4f);
                        int iN = c0Var.p0.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_108dp);
                        if (iIntValue < iN) {
                            iIntValue = iN;
                        }
                        return Integer.valueOf(iIntValue);
                    case 1:
                        return Integer.valueOf(c0Var.p0.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp));
                    case 2:
                        int iIntValue2 = (((Number) c0Var.A0.getF87262a()).intValue() - ((Number) c0Var.C0.getF87262a()).intValue()) - ((Number) c0Var.c1.getF87262a()).intValue();
                        return Integer.valueOf(iIntValue2 >= 0 ? iIntValue2 : 0);
                    case 3:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar4 = c0Var.p0;
                        return Boolean.valueOf(in.swiggy.android.utils.k.o((float) ((in.swiggy.android.commons.utils.contextservice.b) aVar4.b).b.d(), aVar4.b) > 410.0f);
                    case 4:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar5 = c0Var.p0;
                        return new in.swiggy.dls.common_component_kit.model.l(aVar5.f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp), aVar5.f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp), 10);
                    default:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar6 = c0Var.p0;
                        return new Pair(Integer.valueOf(aVar6.f74130h.a(in.swiggy.android.widget_instamart_item.b.light_blue_30)), Integer.valueOf(aVar6.f74130h.a(in.swiggy.android.widget_instamart_item.b.color_1A02060C)));
                }
            }
        });
        final int i7 = 3;
        this.g1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.a0
            public final /* synthetic */ c0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = i7;
                c0 c0Var = this.b;
                switch (i8) {
                    case 0:
                        int iIntValue = (int) (((Number) c0Var.A0.getF87262a()).intValue() * 0.4f);
                        int iN = c0Var.p0.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_108dp);
                        if (iIntValue < iN) {
                            iIntValue = iN;
                        }
                        return Integer.valueOf(iIntValue);
                    case 1:
                        return Integer.valueOf(c0Var.p0.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp));
                    case 2:
                        int iIntValue2 = (((Number) c0Var.A0.getF87262a()).intValue() - ((Number) c0Var.C0.getF87262a()).intValue()) - ((Number) c0Var.c1.getF87262a()).intValue();
                        return Integer.valueOf(iIntValue2 >= 0 ? iIntValue2 : 0);
                    case 3:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar4 = c0Var.p0;
                        return Boolean.valueOf(in.swiggy.android.utils.k.o((float) ((in.swiggy.android.commons.utils.contextservice.b) aVar4.b).b.d(), aVar4.b) > 410.0f);
                    case 4:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar5 = c0Var.p0;
                        return new in.swiggy.dls.common_component_kit.model.l(aVar5.f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp), aVar5.f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp), 10);
                    default:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar6 = c0Var.p0;
                        return new Pair(Integer.valueOf(aVar6.f74130h.a(in.swiggy.android.widget_instamart_item.b.light_blue_30)), Integer.valueOf(aVar6.f74130h.a(in.swiggy.android.widget_instamart_item.b.color_1A02060C)));
                }
            }
        });
        final int i8 = 4;
        this.p1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.a0
            public final /* synthetic */ c0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i9 = i8;
                c0 c0Var = this.b;
                switch (i9) {
                    case 0:
                        int iIntValue = (int) (((Number) c0Var.A0.getF87262a()).intValue() * 0.4f);
                        int iN = c0Var.p0.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_108dp);
                        if (iIntValue < iN) {
                            iIntValue = iN;
                        }
                        return Integer.valueOf(iIntValue);
                    case 1:
                        return Integer.valueOf(c0Var.p0.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp));
                    case 2:
                        int iIntValue2 = (((Number) c0Var.A0.getF87262a()).intValue() - ((Number) c0Var.C0.getF87262a()).intValue()) - ((Number) c0Var.c1.getF87262a()).intValue();
                        return Integer.valueOf(iIntValue2 >= 0 ? iIntValue2 : 0);
                    case 3:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar4 = c0Var.p0;
                        return Boolean.valueOf(in.swiggy.android.utils.k.o((float) ((in.swiggy.android.commons.utils.contextservice.b) aVar4.b).b.d(), aVar4.b) > 410.0f);
                    case 4:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar5 = c0Var.p0;
                        return new in.swiggy.dls.common_component_kit.model.l(aVar5.f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp), aVar5.f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp), 10);
                    default:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar6 = c0Var.p0;
                        return new Pair(Integer.valueOf(aVar6.f74130h.a(in.swiggy.android.widget_instamart_item.b.light_blue_30)), Integer.valueOf(aVar6.f74130h.a(in.swiggy.android.widget_instamart_item.b.color_1A02060C)));
                }
            }
        });
        final int i9 = 5;
        this.x1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.a0
            public final /* synthetic */ c0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i10 = i9;
                c0 c0Var = this.b;
                switch (i10) {
                    case 0:
                        int iIntValue = (int) (((Number) c0Var.A0.getF87262a()).intValue() * 0.4f);
                        int iN = c0Var.p0.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_108dp);
                        if (iIntValue < iN) {
                            iIntValue = iN;
                        }
                        return Integer.valueOf(iIntValue);
                    case 1:
                        return Integer.valueOf(c0Var.p0.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp));
                    case 2:
                        int iIntValue2 = (((Number) c0Var.A0.getF87262a()).intValue() - ((Number) c0Var.C0.getF87262a()).intValue()) - ((Number) c0Var.c1.getF87262a()).intValue();
                        return Integer.valueOf(iIntValue2 >= 0 ? iIntValue2 : 0);
                    case 3:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar4 = c0Var.p0;
                        return Boolean.valueOf(in.swiggy.android.utils.k.o((float) ((in.swiggy.android.commons.utils.contextservice.b) aVar4.b).b.d(), aVar4.b) > 410.0f);
                    case 4:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar5 = c0Var.p0;
                        return new in.swiggy.dls.common_component_kit.model.l(aVar5.f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp), aVar5.f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp), 10);
                    default:
                        in.swiggy.android.widget.instamart.item.dependencies.a aVar6 = c0Var.p0;
                        return new Pair(Integer.valueOf(aVar6.f74130h.a(in.swiggy.android.widget_instamart_item.b.light_blue_30)), Integer.valueOf(aVar6.f74130h.a(in.swiggy.android.widget_instamart_item.b.color_1A02060C)));
                }
            }
        });
        this.A1 = -1;
        this.T1 = new ObservableField();
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.w1, in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final void B1() {
        in.swiggy.dls.im.componentkit.items.n0 n0Var = this.y1;
        if (n0Var != null && n0Var.O != m1(l2())) {
            this.y1 = null;
            this.A1 = -1;
        }
        super.B1();
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.w1, in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final void E1(in.swiggy.android.imCart.operations.i iVar) {
        iVar.getClass();
        Variation variationL2 = l2();
        String itemId = variationL2 != null ? variationL2.getItemId() : null;
        super.E1(iVar);
        Variation variationL3 = l2();
        if (Intrinsics.e(itemId, variationL3 != null ? variationL3.getItemId() : null)) {
            return;
        }
        this.y1 = null;
        this.A1 = -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r24v0, types: [in.swiggy.dls.im.componentkit.items.a0] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [in.swiggy.dls.im.componentkit.items.a0] */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r5v13, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v24, types: [java.util.ArrayList, java.util.Collection] */
    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.w1
    public final in.swiggy.dls.im.componentkit.items.n0 F1() {
        ArrayList arrayList;
        ?? A;
        List<OfferHighlights> offerHighlights;
        Price price;
        Offer offer;
        ArrayList arrayList2;
        String listingDescription;
        Price price2;
        FlashSalePrice flashSalePrice;
        Price price3;
        SalePrice salePrice;
        in.swiggy.dls.im.componentkit.items.a0 a0VarB;
        in.swiggy.dls.im.componentkit.models.j jVarA;
        in.swiggy.dls.im.componentkit.models.h hVar;
        ?? arrayList3;
        in.swiggy.dls.im.componentkit.models.j jVar;
        in.swiggy.dls.common_component_kit.model.l lVar;
        List list;
        in.swiggy.dls.im.componentkit.items.n0 n0VarA = this.y1;
        if (n0VarA == null) {
            Variation variationL2 = l2();
            boolean z = variationL2 != null && variationL2.isSwitchItem();
            boolean zE = Intrinsics.e(this.C1, Boolean.FALSE);
            Lazy lazy = this.e1;
            in.swiggy.android.widget.instamart.item.dependencies.a aVar = this.p0;
            if (zE) {
                jVarA = null;
            } else {
                jVarA = in.swiggy.android.instamart.utils.b.a(variationL2, aVar.f74130h, ((Number) lazy.getF87262a()).intValue(), new e(this, 2), 1, 1);
                if (this.C1 == null) {
                    this.C1 = Boolean.valueOf(jVarA != null);
                }
            }
            in.swiggy.dls.im.componentkit.items.n0 n0VarF1 = super.F1();
            int iIntValue = ((Number) this.C0.getF87262a()).intValue();
            if (z && jVarA != null && (list = jVarA.f84229a) != null) {
                List<in.swiggy.dls.im.componentkit.models.i> list2 = list;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    for (in.swiggy.dls.im.componentkit.models.i iVar : list2) {
                        if ((iVar instanceof in.swiggy.dls.im.componentkit.models.h) || (iVar instanceof in.swiggy.dls.im.componentkit.models.f)) {
                            jVarA = androidx.transition.o.K(jVarA, (in.swiggy.dls.common_component_kit.model.l) this.p1.getF87262a());
                            break;
                        }
                    }
                }
            }
            in.swiggy.dls.im.componentkit.models.j jVar2 = jVarA;
            ListingVariantInfo listingVariantInfo = this.D.getItem().getListingVariantInfo();
            String spinId = variationL2 != null ? variationL2.getSpinId() : null;
            boolean z2 = variationL2 != null && variationL2.isRxRequired();
            boolean z3 = variationL2 != null && variationL2.isKycRequired();
            Pair pair = (Pair) this.x1.getF87262a();
            int iIntValue2 = ((Number) pair.f87263a).intValue();
            int iIntValue3 = ((Number) pair.b).intValue();
            in.swiggy.android.mvvm.services.k kVar = aVar.f74130h;
            float fS = kVar.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_3dp);
            CornerRadius cornerRadius = new CornerRadius(Float.valueOf(fS), Float.valueOf(fS), Float.valueOf(fS), Float.valueOf(fS));
            in.swiggy.dls.im.componentkit.models.e eVar = new in.swiggy.dls.im.componentkit.models.e(kVar.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_0_75dp), iIntValue2);
            in.swiggy.dls.im.componentkit.models.d dVar = new in.swiggy.dls.im.componentkit.models.d(cornerRadius, eVar, -1, 8);
            in.swiggy.dls.im.componentkit.models.d dVar2 = new in.swiggy.dls.im.componentkit.models.d(cornerRadius, in.swiggy.dls.im.componentkit.models.e.a(eVar, iIntValue3), -1, 8);
            ArrayList arrayList4 = new ArrayList();
            if (z2 || z3) {
                float fS2 = kVar.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_5dp);
                float fS3 = kVar.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp);
                hVar = new in.swiggy.dls.im.componentkit.models.h(TextStyleV2.CAPTION_NEUTRAL_MEDIUM, new in.swiggy.dls.common_component_kit.model.l(fS2, fS3, fS2, fS3), new in.swiggy.dls.im.componentkit.models.b(z2 ? TextColor.COLOR_PHARMA_GREEN : TextColor.COLOR_WARNING), new in.swiggy.dls.im.componentkit.models.d(cornerRadius, new in.swiggy.dls.im.componentkit.models.e(2), kVar.a(z2 ? in.swiggy.android.widget_instamart_item.b.im_ck_rx_tag_bg : in.swiggy.android.widget_instamart_item.b.im_ck_kyc_tag_bg), 8), kVar.getString(z2 ? in.swiggy.android.widget_instamart_item.g.im_ck_rx_tag_text : in.swiggy.android.widget_instamart_item.g.im_ck_kyc_tag_text));
            } else {
                hVar = null;
            }
            if (hVar != null) {
                arrayList4.add(hVar);
            }
            if (spinId == null || listingVariantInfo == null || listingVariantInfo.getOptions().isEmpty()) {
                arrayList3 = EmptyList.f87280a;
            } else {
                ListingVariantDisplayStyle displayStyle = listingVariantInfo.getDisplayStyle();
                int i2 = displayStyle == null ? -1 : b0.f74165a[displayStyle.ordinal()];
                in.swiggy.dls.common_component_kit.model.l lVar2 = i2 != 1 ? i2 != 2 ? new in.swiggy.dls.common_component_kit.model.l(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 15) : new in.swiggy.dls.common_component_kit.model.l(kVar.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp), kVar.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp), kVar.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp), kVar.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp)) : new in.swiggy.dls.common_component_kit.model.l(kVar.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp), kVar.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp), kVar.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp), kVar.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp));
                arrayList3 = new ArrayList();
                int i3 = b0.f74165a[displayStyle.ordinal()];
                if (i3 == 1) {
                    for (ListingVariantOption listingVariantOption : listingVariantInfo.getOptions()) {
                        if (StringsKt.u0(listingVariantOption.getValue()).toString().length() == 0) {
                            lVar = lVar2;
                        } else {
                            boolean zEquals = spinId.equals(listingVariantOption.getId());
                            lVar = lVar2;
                            in.swiggy.dls.im.componentkit.models.h hVar2 = new in.swiggy.dls.im.componentkit.models.h(TextStyleV2.CAPTION_NEUTRAL_MEDIUM, lVar, new in.swiggy.dls.im.componentkit.models.b(zEquals ? TextColor.COLOR_PRIMARY : TextColor.TEXT_COLOR_MED_EMPHASIS), zEquals ? dVar : dVar2, listingVariantOption.getValue());
                            if (!zEquals || arrayList3.isEmpty()) {
                                arrayList3.add(hVar2);
                            } else {
                                arrayList3.add(0, hVar2);
                            }
                        }
                        lVar2 = lVar;
                    }
                } else if (i3 == 2) {
                    for (ListingVariantOption listingVariantOption2 : listingVariantInfo.getOptions()) {
                        if (StringsKt.u0(listingVariantOption2.getValue()).toString().length() != 0) {
                            boolean zEquals2 = spinId.equals(listingVariantOption2.getId());
                            in.swiggy.dls.im.componentkit.models.g gVar = new in.swiggy.dls.im.componentkit.models.g(listingVariantOption2.getValue(), kVar.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp), zEquals2 ? dVar : dVar2, lVar2);
                            if (!zEquals2 || arrayList3.isEmpty()) {
                                arrayList3.add(gVar);
                            } else {
                                arrayList3.add(0, gVar);
                            }
                        }
                    }
                }
            }
            if (arrayList4.isEmpty() && arrayList3.isEmpty()) {
                jVar = null;
            } else {
                arrayList4.addAll((Collection) arrayList3);
                jVar = new in.swiggy.dls.im.componentkit.models.j(arrayList4, new in.swiggy.dls.im.componentkit.models.f(dVar2, new in.swiggy.dls.common_component_kit.model.l(kVar.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp), kVar.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4_5dp), kVar.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp), kVar.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4_5dp)), TextStyleV2.CAPTION_NEUTRAL_MEDIUM, new in.swiggy.dls.im.componentkit.models.b(TextColor.TEXT_COLOR_MED_EMPHASIS)), ((Number) lazy.getF87262a()).intValue(), kVar.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp), 48);
            }
            arrayList = null;
            n0VarA = in.swiggy.dls.im.componentkit.items.n0.a(n0VarF1, null, null, null, null, null, null, null, iIntValue, in.swiggy.android.dls.addbutton.g.a(Q0(K1()), null, 0, AddItemButtonV2Variant.PRIMARY_STROKE_GRADIENT, 261039), null, null, null, false, null, null, null, null, null, null, false, null, null, null, null, false, null, false, false, jVar, jVar2, null, null, null, z, in.swiggy.android.widget.rxcards.viewmodels.rig.o.Q(z, variationL2 != null ? variationL2.getSwitchStyleAttributes() : null), variationL2 != null ? variationL2.getItemId() : null, -147457, -100663297, 1);
            this.y1 = n0VarA;
        } else {
            arrayList = null;
        }
        in.swiggy.dls.im.componentkit.items.n0 n0Var = n0VarA;
        Variation variationL3 = l2();
        WidgetVariant widgetVariant = this.c0;
        if (variationL3 == null || (a0VarB = in.swiggy.android.imCart.utils.a.b(variationL3, this.r.b, true)) == null) {
            A = arrayList;
        } else {
            List<OfferHighlights> list3 = a0VarB.f83758j;
            if (widgetVariant == WidgetVariant.VARIANT_SEARCH_SIMILAR_ITEM_OOS_WIDGET) {
                list3 = arrayList;
            }
            A = in.swiggy.dls.im.componentkit.items.a0.a(a0VarB, false, false, list3, 1535);
        }
        if (variationL3 == null || (price3 = variationL3.getPrice()) == null || (salePrice = price3.getSalePrice()) == null || (offerHighlights = salePrice.getOfferHighlights()) == null) {
            offerHighlights = (variationL3 == null || (price = variationL3.getPrice()) == null || (offer = price.getOffer()) == null) ? arrayList : offer.getOfferHighlights();
        }
        List listC = A != 0 ? A.f83758j : arrayList;
        if (offerHighlights != null) {
            List<OfferHighlights> list4 = offerHighlights;
            arrayList2 = new ArrayList(kotlin.collections.b0.q(list4, 10));
            for (OfferHighlights offerHighlights2 : list4) {
                arrayList2.add(new in.swiggy.dls.im.componentkit.items.o(8, in.swiggy.android.dlsutils.e.c(offerHighlights2.getTextColor(), "text_color_high_emphasis"), TextStyleV2.OVERLINE_NEUTRAL_BOLD, offerHighlights2.getText()));
            }
        } else {
            arrayList2 = arrayList;
        }
        if (A != 0 && A.f83756h && !m1(variationL3)) {
            if (variationL3 == null || (price2 = variationL3.getPrice()) == null || (flashSalePrice = price2.getFlashSalePrice()) == null || (listingDescription = flashSalePrice.getListingDescription()) == null) {
                listingDescription = "";
            }
            listC = kotlin.collections.z.c(new in.swiggy.dls.im.componentkit.items.o(8, TextColor.SPECIAL_PRIMARY, TextStyleV2.OVERLINE_NEUTRAL_BOLD, listingDescription));
        } else if (listC == null || !(!listC.isEmpty()) || !A.f83752d) {
            listC = arrayList2;
        }
        return in.swiggy.dls.im.componentkit.items.n0.a(n0Var, null, null, null, null, null, null, null, 0, null, null, null, null, false, null, null, null, null, A, null, false, null, null, widgetVariant != WidgetVariant.VARIANT_SEARCH_SIMILAR_ITEM_OOS_WIDGET ? listC : arrayList, null, false, null, false, false, null, null, null, null, null, false, null, null, -1, -131329, 15);
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.w1
    public final in.swiggy.android.dls.addbutton.w K1() {
        return new in.swiggy.android.dls.addbutton.v(in.swiggy.android.dls.addbutton.u.f43985c);
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.w1
    public final in.swiggy.dls.im.componentkit.items.k M1(Variation variation) {
        return null;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.w1
    public final String S1(boolean z) {
        return super.S1(false);
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final in.swiggy.android.widget.instamart.item.dependencies.a T0() {
        return this.p0;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:62:0x0123  */
    /* JADX WARN: Code duplicated, block: B:82:0x0162  */
    @Override // in.swiggy.android.widget.instamart.item.kit.c
    public final int b() {
        int iP2;
        int iP3;
        int iN2;
        int iN3;
        int lineCount;
        if (this.A1 < 0) {
            in.swiggy.dls.im.componentkit.items.n0 n0VarF1 = F1();
            in.swiggy.dls.im.componentkit.items.productRating.b bVar = n0VarF1.S;
            boolean z = n0VarF1.m0;
            in.swiggy.dls.im.componentkit.items.w wVar = n0VarF1.j0;
            in.swiggy.dls.im.componentkit.items.a0 a0Var = n0VarF1.N;
            int iN4 = (bVar != null ? bVar.f83962a : 0.0f) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? n2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp) : 0;
            int iP4 = n0VarF1.w != null ? p2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_11dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp) : 0;
            String str = n0VarF1.f83918h;
            boolean z2 = str == null || str.length() == 0;
            if (z2) {
                iP2 = 0;
            } else {
                boolean zBooleanValue = ((Boolean) this.g1.getF87262a()).booleanValue();
                in.swiggy.android.widget.instamart.item.dependencies.a aVar = this.p0;
                float fS = zBooleanValue ? aVar.f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp) : aVar.f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp);
                String str2 = n0VarF1.f83918h;
                int iIntValue = ((Number) this.e1.getF87262a()).intValue();
                Typeface typefaceA = ((in.swiggy.android.commonsui.view.fonts.d) aVar.f74127e.get()).a(Font.DLSGilroyMedium);
                float fK = aVar.f74130h.k(TextStyleV2.OVERLINE_NEUTRAL_MEDIUM);
                typefaceA.getClass();
                if (iIntValue <= 0) {
                    lineCount = 1;
                } else {
                    TextPaint textPaint = new TextPaint();
                    textPaint.setAntiAlias(true);
                    textPaint.setTextSize(fS);
                    textPaint.setTypeface(typefaceA);
                    textPaint.setLetterSpacing(fK);
                    lineCount = new StaticLayout(str2, textPaint, iIntValue, Layout.Alignment.ALIGN_NORMAL, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false).getLineCount();
                }
                int iMin = Math.min(2, lineCount);
                if (iMin == 1) {
                    iP2 = p2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_16dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_18dp);
                } else if (iMin != 2) {
                    iP2 = 0;
                } else {
                    iP2 = p2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_28dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_30dp);
                }
            }
            int iN5 = !z2 ? n2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp) : 0;
            int iN6 = n0VarF1.e0 != null ? n2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_19dp) : 0;
            List list = n0VarF1.W;
            int iP5 = (list == null || list.isEmpty()) ? 0 : p2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_14dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_15dp);
            int iN7 = iP5 > 0 ? n2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp) : 0;
            int iIntValue2 = ((Number) this.C0.getF87262a()).intValue() + ((a0Var == null && wVar == null) ? 0 : n2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_20dp));
            in.swiggy.dls.im.componentkit.models.j jVar = n0VarF1.f0;
            if (jVar == null) {
                iN2 = 0;
            } else {
                List list2 = jVar.f84229a;
                if (list2.isEmpty()) {
                    iN2 = 0;
                } else {
                    if (z) {
                        List list3 = list2;
                        if ((list3 instanceof Collection) && list3.isEmpty()) {
                            iP3 = p2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp) + n2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_9dp);
                        } else {
                            Iterator it = list3.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    in.swiggy.dls.im.componentkit.models.i iVar = (in.swiggy.dls.im.componentkit.models.i) it.next();
                                    if ((iVar instanceof in.swiggy.dls.im.componentkit.models.h) || (iVar instanceof in.swiggy.dls.im.componentkit.models.f)) {
                                        iP3 = n2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_19dp);
                                    }
                                } else {
                                    iP3 = p2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp) + n2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_9dp);
                                }
                            }
                        }
                    } else {
                        iP3 = p2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp) + n2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_9dp);
                    }
                    iN2 = n2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp) + iP3;
                }
            }
            if (a0Var == null && wVar == null) {
                String str3 = n0VarF1.f83922l;
                boolean z3 = str3 == null || StringsKt.T(str3);
                int iP6 = !z3 ? p2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_17dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_18dp) : 0;
                String str4 = n0VarF1.f83921k;
                int iMax = Math.max(Math.max(iP6, (str4 == null || str4.length() == 0) ? 0 : p2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp)), (!z || z3) ? 0 : n2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_22dp));
                iN3 = iMax > 0 ? n2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp) + iMax : 0;
            } else {
                iN3 = n2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_38dp);
            }
            this.A1 = Math.max(iIntValue2, Math.max(iN4, iP4) + androidx.activity.a.a(iP2, iN5, iN3 + iN6 + iP5, iN2) + iN7);
        }
        return this.A1;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.w1, in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final List f1(View view) {
        view.getClass();
        ArrayList arrayList = new ArrayList();
        FullWidthHorizontalComponent fullWidthHorizontalComponent = view instanceof FullWidthHorizontalComponent ? (FullWidthHorizontalComponent) view : null;
        if (fullWidthHorizontalComponent == null) {
            return arrayList;
        }
        arrayList.add(new in.swiggy.android.mndutils.model.j(fullWidthHorizontalComponent.getEntryView(), "IM_PDP_QUICK_OVERLAY_ENTRY_VIEW"));
        return arrayList;
    }

    public final Variation l2() {
        Variation variation = this.s;
        if (variation != null) {
            return variation;
        }
        InstamartProduct item = this.D.getItem();
        if (in.swiggy.android.dagger.n0.A(item)) {
            return null;
        }
        for (Variation variation2 : item.getVariations()) {
            if (variation2.isListingVariant()) {
                return variation2;
            }
        }
        return item.getVariations().get(0);
    }

    public final int n2(int i2) {
        return this.p0.f74130h.n(i2);
    }

    public final int p2(int i2, int i3) {
        if (((Boolean) this.g1.getF87262a()).booleanValue()) {
            i2 = i3;
        }
        return n2(i2);
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.interfaces.a
    public final in.swiggy.android.widget.instamart.item.kit.interfaces.c x0() {
        return this.U1;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final void x1(in.swiggy.android.imCart.operations.i iVar) {
        in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar;
        iVar.getClass();
        boolean z = iVar instanceof in.swiggy.android.imCart.operations.f;
        ObservableField observableField = this.T1;
        if (!z) {
            if (!(iVar instanceof in.swiggy.android.imCart.operations.e)) {
                if (iVar instanceof in.swiggy.android.imCart.operations.d) {
                    in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar2 = this.U1;
                    if (cVar2 != null) {
                        cVar2.a();
                    }
                    this.U1 = null;
                    observableField.f(null);
                    return;
                }
                return;
            }
            in.swiggy.android.imCart.operations.e eVar = (in.swiggy.android.imCart.operations.e) iVar;
            if (q1(eVar.f52417a, eVar.f52420e)) {
                in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar3 = this.U1;
                if (cVar3 != null) {
                    cVar3.a();
                }
                this.U1 = null;
                observableField.f(null);
                return;
            }
            return;
        }
        in.swiggy.android.imCart.operations.f fVar = (in.swiggy.android.imCart.operations.f) iVar;
        String str = fVar.f52421a;
        boolean z2 = fVar.f52428i;
        in.swiggy.android.imCart.data.l lVar = fVar.b;
        boolean zQ1 = q1(str, fVar.f52426g);
        if (zQ1) {
            if (lVar.f52274c.isSwitchItem() && (cVar = this.U1) != null && cVar.c()) {
                return;
            }
            in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar4 = this.U1;
            if (cVar4 != null) {
                cVar4.a();
            }
            this.U1 = null;
            observableField.f(null);
        }
        boolean zIsSwitchItem = lVar.f52274c.isSwitchItem();
        String overlayImageText = this.Z.getItem().getOverlayImageText();
        if (zQ1 && zIsSwitchItem && !StringsKt.T(overlayImageText)) {
            if (fVar.f52427h || z2) {
                int i2 = in.swiggy.android.imCart.customisation.b.b.get();
                if (z2) {
                    i2++;
                }
                in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar5 = new in.swiggy.android.widget.instamart.item.kit.interfaces.c();
                this.U1 = cVar5;
                observableField.f(new in.swiggy.android.commons.utils.l(new in.swiggy.android.widget.instamart.item.component.x0(overlayImageText, i2, cVar5)));
            }
        }
    }
}
