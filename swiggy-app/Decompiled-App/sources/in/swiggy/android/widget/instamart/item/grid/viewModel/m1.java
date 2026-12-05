package in.swiggy.android.widget.instamart.item.grid.viewModel;

import android.graphics.Color;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.instamart_base.product.Cta;
import in.swiggy.android.instamart_base.product.FlashSalePrice;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.InstamartProductRating;
import in.swiggy.android.instamart_base.product.ListingVariantDisplayStyle;
import in.swiggy.android.instamart_base.product.ListingVariantInfo;
import in.swiggy.android.instamart_base.product.ListingVariantOption;
import in.swiggy.android.instamart_base.product.OfferCallout;
import in.swiggy.android.instamart_base.product.OfferCalloutType;
import in.swiggy.android.instamart_base.product.OfferHighlights;
import in.swiggy.android.instamart_base.product.Price;
import in.swiggy.android.instamart_base.product.VariantSla;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.im.componentkit.items.Position;
import in.swiggy.dls.im.componentkit.items.VariationOfferCalloutType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public class m1 extends q1 {
    public final BusinessLine k2;
    public final ThemeType l2;
    public final int m2;
    public final int n2;
    public final Lazy o2;
    public final Lazy p2;
    public final boolean q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(IMProductWithAnalytics iMProductWithAnalytics, AnalyticsData analyticsData, Function2 function2, kotlin.jvm.functions.d dVar, Function1 function1, in.swiggy.android.imCart.listeners.k kVar, int i2, int i3, in.swiggy.android.analytics.interfaces.a aVar, String str, Map map, BusinessLine businessLine, in.swiggy.android.widget.instamart.item.kit.b bVar, Function0 function0, in.swiggy.android.widget.instamart.item.kit.model.a aVar2, in.swiggy.android.commonsui.exoplayerpool.c cVar, WidgetVariant widgetVariant, in.swiggy.android.imCart.g0 g0Var, in.swiggy.android.listingkit.interfaces.k kVar2, in.swiggy.android.listingkit.handlers.c cVar2, Function1 function3, ObservableInt observableInt, in.swiggy.android.widget.instamart.item.dependencies.a aVar3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, ThemeType themeType, int i4, int i5) {
        super(iMProductWithAnalytics, analyticsData, function2, dVar, function1, kVar, i2, i3, aVar, str, map, businessLine, bVar, function0, aVar2, cVar, widgetVariant, g0Var, kVar2, cVar2, function3, observableInt, aVar3, z, z2, z3, z4, z5, themeType, false);
        j4.t(iMProductWithAnalytics, kVar, aVar, str, businessLine);
        cVar.getClass();
        widgetVariant.getClass();
        kVar2.getClass();
        observableInt.getClass();
        aVar3.getClass();
        themeType.getClass();
        this.k2 = businessLine;
        this.l2 = themeType;
        this.m2 = i4;
        this.n2 = i5;
        this.o2 = LazyKt.lazy(new f(this, 6));
        this.p2 = LazyKt.lazy(new in.swiggy.android.widget.cart.crouton.compose.p(26, this, aVar3));
        this.q2 = J1();
    }

    public static int R2(m1 m1Var) {
        return Math.max(super.v2(), m1Var.m2);
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.q1
    public final in.swiggy.dls.im.componentkit.items.y0 D2(Variation variation) {
        VariantSla sla;
        if (variation == null || (sla = variation.getSla()) == null || StringsKt.T(sla.getValue()) || StringsKt.T(sla.getUnit())) {
            return null;
        }
        in.swiggy.dls.im.componentkit.items.e eVar = this.A1;
        if (eVar != null) {
            eVar.f83810h = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
        }
        String strM = defpackage.w.m(sla.getValue(), " ", sla.getUnit());
        String backgroundColor = sla.getBackgroundColor();
        String textColor = sla.getTextColor();
        String icon = sla.getIcon();
        if (icon == null) {
            icon = "";
        }
        in.swiggy.android.instamart_base.store.i iVar = new in.swiggy.android.instamart_base.store.i(strM, backgroundColor, textColor, true, icon);
        boolean z = true;
        if (this.e1) {
            InstamartProduct instamartProduct = this.j2;
            if (!instamartProduct.isAvailable() || !instamartProduct.getInStock()) {
                z = false;
            }
        }
        boolean z2 = z;
        in.swiggy.android.widget.instamart.item.dependencies.a aVar = this.A0;
        String value = aVar.f74126d.getValue("sold_out_text");
        if (value == null) {
            value = "Sold Out!";
        }
        String str = value;
        a2(aVar.f74126d);
        return in.swiggy.android.widgetlist.menufooter.di.a.T(iVar, z2, str, "", aVar.f74128f, aVar.f74129g, BusinessLine.Instamart);
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.q1
    public final Pair G2() {
        return (Pair) this.p2.getF87262a();
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.q1
    public final String I2(Variation variation, in.swiggy.dls.im.componentkit.items.a0 a0Var, boolean z) {
        TextStyleV2 textStyleV2;
        if (z && a0Var != null && a0Var.f83756h) {
            return null;
        }
        in.swiggy.dls.im.componentkit.items.e eVar = this.A1;
        if (eVar != null) {
            if (a0Var == null) {
                textStyleV2 = TextStyleV2.BODY1_NEUTRAL_BOLD;
            } else {
                int i2 = a0Var.f83750a;
                if (i2 < 0 || i2 >= 1000) {
                    textStyleV2 = (1000 > i2 || i2 >= 10000) ? TextStyleV2.OVERLINE_NEUTRAL_BOLD : TextStyleV2.BODY3_NEUTRAL_BOLD;
                } else {
                    textStyleV2 = TextStyleV2.BODY1_NEUTRAL_BOLD;
                }
            }
            eVar.b = textStyleV2;
        }
        return d2(variation);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0270 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x0272  */
    /* JADX WARN: Code duplicated, block: B:4:0x000e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r23v0, types: [in.swiggy.android.widget.instamart.item.grid.viewModel.d, in.swiggy.android.widget.instamart.item.grid.viewModel.m1, in.swiggy.android.widget.instamart.item.grid.viewModel.q1] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [in.swiggy.android.instamart_base.product.ListingVariantDisplayStyle] */
    /* JADX WARN: Type inference failed for: r7v21 */
    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.q1
    public in.swiggy.dls.im.componentkit.models.j J2(ListingVariantInfo listingVariantInfo, String str, boolean z) {
        in.swiggy.dls.im.componentkit.models.h hVar;
        in.swiggy.dls.im.componentkit.models.j jVar;
        in.swiggy.dls.common_component_kit.model.l lVar;
        List<ListingVariantOption> options;
        this.b2 = false;
        in.swiggy.android.widget.instamart.item.dependencies.a aVar = this.A0;
        if (z) {
            Variation variationR0 = R0();
            boolean z2 = variationR0 != null && variationR0.isRxRequired();
            boolean z3 = (z2 || variationR0 == null || !variationR0.isKycRequired()) ? false : true;
            if (z2 || z3) {
                in.swiggy.android.mvvm.services.k kVar = aVar.f74130h;
                float fS = kVar.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_3dp);
                String string = kVar.getString(z2 ? in.swiggy.android.widget_instamart_item.g.im_ck_rx_tag_text : in.swiggy.android.widget_instamart_item.g.im_ck_kyc_tag_text);
                jVar = null;
                in.swiggy.dls.im.componentkit.models.d dVar = new in.swiggy.dls.im.componentkit.models.d(new CornerRadius(Float.valueOf(fS), Float.valueOf(fS), Float.valueOf(fS), Float.valueOf(fS)), new in.swiggy.dls.im.componentkit.models.e(0, 0), z2 ? kVar.a(in.swiggy.android.widget_instamart_item.b.im_ck_color_1A2BAF9F) : kVar.a(in.swiggy.android.widget_instamart_item.b.im_ck_kyc_tag_bg), 8);
                hVar = new in.swiggy.dls.im.componentkit.models.h(TextStyleV2.CAPTION_NEUTRAL_MEDIUM, new in.swiggy.dls.common_component_kit.model.l(kVar.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp), kVar.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4_5dp), kVar.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp), kVar.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4_5dp)), new in.swiggy.dls.im.componentkit.models.b(z2 ? TextColor.COLOR_PHARMA_GREEN : TextColor.COLOR_WARNING), dVar, string);
            } else {
                hVar = null;
                jVar = null;
            }
        } else {
            hVar = null;
            jVar = null;
        }
        if (str != null && (listingVariantInfo == null || (options = listingVariantInfo.getOptions()) == null || !options.isEmpty())) {
            if ((listingVariantInfo != null ? listingVariantInfo.getDisplayStyle() : jVar) != ListingVariantDisplayStyle.DISPLAY_STYLE_INVALID) {
                Pair pairG2 = G2();
                int iIntValue = ((Number) pairG2.f87263a).intValue();
                int iIntValue2 = ((Number) pairG2.b).intValue();
                in.swiggy.android.mvvm.services.k kVar2 = aVar.f74130h;
                in.swiggy.android.mvvm.services.k kVar3 = aVar.f74130h;
                CornerRadius cornerRadius = new CornerRadius(Float.valueOf(kVar2.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_3dp)), Float.valueOf(kVar3.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_3dp)), Float.valueOf(kVar3.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_3dp)), Float.valueOf(kVar3.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_3dp)));
                in.swiggy.dls.im.componentkit.models.e eVar = new in.swiggy.dls.im.componentkit.models.e(kVar3.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_0_75dp), iIntValue);
                in.swiggy.dls.common_component_kit.model.l lVarZ2 = z2(listingVariantInfo != null ? listingVariantInfo.getDisplayStyle() : jVar);
                Lazy lazy = this.X1;
                in.swiggy.dls.im.componentkit.models.d dVar2 = new in.swiggy.dls.im.componentkit.models.d(cornerRadius, eVar, ((Number) lazy.getF87262a()).intValue(), 8);
                in.swiggy.dls.im.componentkit.models.d dVar3 = new in.swiggy.dls.im.componentkit.models.d(cornerRadius, in.swiggy.dls.im.componentkit.models.e.a(eVar, iIntValue2), ((Number) lazy.getF87262a()).intValue(), 8);
                ArrayList arrayList = new ArrayList();
                ?? displayStyle = listingVariantInfo != null ? listingVariantInfo.getDisplayStyle() : jVar;
                int i2 = displayStyle == 0 ? -1 : l1.b[displayStyle.ordinal()];
                if (i2 == 1) {
                    for (ListingVariantOption listingVariantOption : listingVariantInfo.getOptions()) {
                        if (StringsKt.u0(listingVariantOption.getValue()).toString().length() == 0) {
                            lVar = lVarZ2;
                        } else {
                            boolean zEquals = str.equals(listingVariantOption.getId());
                            lVar = lVarZ2;
                            Q2(arrayList, new in.swiggy.dls.im.componentkit.models.h(TextStyleV2.CAPTION_NEUTRAL_MEDIUM, lVar, new in.swiggy.dls.im.componentkit.models.b(zEquals ? TextColor.COLOR_PRIMARY : TextColor.TEXT_COLOR_MED_EMPHASIS), zEquals ? dVar2 : dVar3, listingVariantOption.getValue()), zEquals);
                        }
                        lVarZ2 = lVar;
                    }
                } else if (i2 == 2) {
                    for (ListingVariantOption listingVariantOption2 : listingVariantInfo.getOptions()) {
                        if (StringsKt.u0(listingVariantOption2.getValue()).toString().length() != 0) {
                            boolean zEquals2 = str.equals(listingVariantOption2.getId());
                            Q2(arrayList, new in.swiggy.dls.im.componentkit.models.g(listingVariantOption2.getValue(), kVar3.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp), zEquals2 ? dVar2 : dVar3, lVarZ2), zEquals2);
                        }
                    }
                } else if (hVar != null) {
                    return U2(hVar);
                }
                if (!arrayList.isEmpty()) {
                    if (arrayList.size() > 1) {
                        this.b2 = true;
                    }
                    if (hVar != null) {
                        arrayList.add(0, hVar);
                    }
                    return new in.swiggy.dls.im.componentkit.models.j(arrayList, new in.swiggy.dls.im.componentkit.models.f(dVar3, new in.swiggy.dls.common_component_kit.model.l(kVar3.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp), kVar3.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4_5dp), kVar3.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp), kVar3.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4_5dp)), TextStyleV2.CAPTION_NEUTRAL_MEDIUM, new in.swiggy.dls.im.componentkit.models.b(TextColor.TEXT_COLOR_MED_EMPHASIS)), v2(), kVar3.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp), 48);
                }
                if (hVar != null) {
                    return U2(hVar);
                }
            } else if (hVar != null) {
                return U2(hVar);
            }
        } else if (hVar != null) {
            return U2(hVar);
        }
        return jVar;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.q1, in.swiggy.android.widget.instamart.item.grid.viewModel.w1
    public final in.swiggy.android.dls.addbutton.w K1() {
        int i2 = this.n2;
        return (i2 <= 0 || v2() < i2) ? new in.swiggy.android.dls.addbutton.v(in.swiggy.android.dls.addbutton.u.f43985c) : new in.swiggy.android.dls.addbutton.s(in.swiggy.android.dls.addbutton.t.f43984c);
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.q1
    public final in.swiggy.dls.im.componentkit.items.a L2(Variation variation) {
        return null;
    }

    public final in.swiggy.dls.im.componentkit.models.j U2(in.swiggy.dls.im.componentkit.models.h hVar) {
        return new in.swiggy.dls.im.componentkit.models.j(kotlin.collections.z.c(hVar), null, v2(), this.A0.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp), 50);
    }

    public Pair V2(String str) {
        int i2;
        in.swiggy.android.mvvm.services.k kVar = this.A0.f74130h;
        kVar.getClass();
        TextColor textColorC = in.swiggy.android.dlsutils.e.c(str, "text_color_med_emphasis");
        int colorAttr = textColorC.getColorAttr();
        in.swiggy.android.dls.theme.ThemeType themeType = in.swiggy.android.dls.theme.ThemeType.LIGHT;
        int i3 = themeType == null ? -1 : in.swiggy.android.dlsutils.g.b[themeType.ordinal()];
        if (i3 == 1) {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
        } else if (i3 != 2) {
            i2 = i3 != 3 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
        } else {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
        }
        return new Pair(new in.swiggy.dls.im.componentkit.models.b(textColorC), Integer.valueOf(kVar.t(colorAttr, i2)));
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.q1, in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final in.swiggy.dls.im.componentkit.items.productRating.b d1(Variation variation) {
        Float fG;
        String itemRating;
        InstamartProductRating instamartProductRating = variation != null ? variation.getInstamartProductRating() : null;
        Float fG2 = (instamartProductRating == null || (itemRating = instamartProductRating.getItemRating()) == null) ? null : kotlin.text.w.g(itemRating);
        if (fG2 != null) {
            float fFloatValue = fG2.floatValue();
            float fFloatValue2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if (fFloatValue > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                in.swiggy.dls.im.componentkit.items.e eVar = this.A1;
                if (eVar != null) {
                    eVar.f83811i = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
                }
                String itemRating2 = instamartProductRating.getItemRating();
                if (itemRating2 != null && (fG = kotlin.text.w.g(itemRating2)) != null) {
                    fFloatValue2 = fG.floatValue();
                }
                float f2 = fFloatValue2;
                String itemRatingCount = instamartProductRating.getItemRatingCount();
                TextColor textColorC = in.swiggy.android.dlsutils.e.c(instamartProductRating.getBackgroundColor(), "color_positive");
                TextColor textColorC2 = in.swiggy.android.dlsutils.e.c(instamartProductRating.getItemRatingColor(), "text_color_high_emphasis");
                TextColor textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                Integer numValueOf = Integer.valueOf(in.swiggy.dls.im.componentkit.c.im_ck_stars);
                in.swiggy.dls.im.componentkit.items.e eVar2 = this.A1;
                TextStyleV2 textStyleV2 = eVar2 != null ? eVar2.f83811i : null;
                TextStyleV2 textStyleV3 = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
                Lazy lazy = this.U1;
                return new in.swiggy.dls.im.componentkit.items.productRating.b(f2, itemRatingCount, textColorC, textColorC2, textColor, null, numValueOf, textStyleV2, textStyleV3, Integer.valueOf(((Number) lazy.getF87262a()).intValue()), Integer.valueOf(((Number) lazy.getF87262a()).intValue()), 12290);
            }
        }
        return null;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.w1
    public boolean h2() {
        return !(this instanceof l0);
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.q1, in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public void k1(View view) {
        in.swiggy.dls.im.componentkit.items.z zVar = this.X;
        if (zVar != null) {
            zVar.f();
        }
        super.k1(view);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00bf  */
    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.q1
    public in.swiggy.dls.im.componentkit.items.n0 l2() {
        m1 m1Var;
        in.swiggy.dls.im.componentkit.models.j jVarA;
        in.swiggy.dls.im.componentkit.items.e eVar;
        List list;
        in.swiggy.dls.im.componentkit.models.j jVarK;
        List list2;
        in.swiggy.dls.im.componentkit.items.n0 n0VarL2 = super.l2();
        Variation variationR0 = R0();
        boolean zE = Intrinsics.e(this.h2, Boolean.FALSE);
        in.swiggy.android.widget.instamart.item.dependencies.a aVar = this.A0;
        if (zE) {
            m1Var = this;
            jVarA = null;
        } else {
            m1Var = this;
            jVarA = in.swiggy.android.instamart.utils.b.a(variationR0, aVar.f74130h, v2(), new OpenCollectionItemV4PriceFirstViewModel$getVariationTagsFlowDataModel$flow$1(1, this, m1.class, "resolveVariationTagTextColor", "resolveVariationTagTextColor(Ljava/lang/String;)Lkotlin/Pair;", 0), 2, Integer.MAX_VALUE);
            if (m1Var.h2 == null) {
                m1Var.h2 = Boolean.valueOf(jVarA != null);
            }
            in.swiggy.dls.im.componentkit.models.i iVar = (jVarA == null || (list = jVarA.f84229a) == null) ? null : (in.swiggy.dls.im.componentkit.models.i) CollectionsKt.firstOrNull(list);
            in.swiggy.dls.im.componentkit.models.h hVar = iVar instanceof in.swiggy.dls.im.componentkit.models.h ? (in.swiggy.dls.im.componentkit.models.h) iVar : null;
            TextStyleV2 textStyleV2 = hVar != null ? hVar.f84227d : null;
            if (textStyleV2 != null && (eVar = m1Var.A1) != null) {
                eVar.f83809g = textStyleV2;
            }
        }
        if (!n0VarL2.m0 || jVarA == null || (list2 = jVarA.f84229a) == null) {
            jVarK = jVarA;
        } else {
            List<in.swiggy.dls.im.componentkit.models.i> list3 = list2;
            if ((list3 instanceof Collection) && list3.isEmpty()) {
                jVarK = jVarA;
            } else {
                for (in.swiggy.dls.im.componentkit.models.i iVar2 : list3) {
                    if ((iVar2 instanceof in.swiggy.dls.im.componentkit.models.h) || (iVar2 instanceof in.swiggy.dls.im.componentkit.models.f)) {
                        jVarK = jVarA != null ? androidx.transition.o.K(jVarA, new in.swiggy.dls.common_component_kit.model.l(aVar.f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp), aVar.f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp), 10)) : null;
                    }
                }
                jVarK = jVarA;
            }
        }
        return in.swiggy.dls.im.componentkit.items.n0.a(n0VarL2, null, null, null, null, null, null, null, 0, null, null, new e(m1Var, 5), null, false, null, null, null, null, null, null, false, null, null, null, null, false, null, false, false, null, jVarK, null, null, null, false, null, null, -4194305, -67108929, 15);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner lifecycleOwner) {
        in.swiggy.dls.im.componentkit.items.z zVar;
        lifecycleOwner.getClass();
        if (!this.Q || (zVar = this.X) == null) {
            return;
        }
        zVar.d();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x018d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0196  */
    /* JADX WARN: Code duplicated, block: B:106:0x019b  */
    /* JADX WARN: Code duplicated, block: B:107:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:110:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:129:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:133:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:134:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:136:0x0209  */
    /* JADX WARN: Code duplicated, block: B:137:0x0214  */
    /* JADX WARN: Code duplicated, block: B:139:0x0219  */
    /* JADX WARN: Code duplicated, block: B:140:0x021c  */
    /* JADX WARN: Code duplicated, block: B:143:0x0221  */
    /* JADX WARN: Code duplicated, block: B:144:0x0224  */
    /* JADX WARN: Code duplicated, block: B:147:0x022d  */
    /* JADX WARN: Code duplicated, block: B:148:0x023a  */
    /* JADX WARN: Code duplicated, block: B:151:0x025f  */
    /* JADX WARN: Code duplicated, block: B:152:0x0262  */
    /* JADX WARN: Code duplicated, block: B:154:0x0265  */
    /* JADX WARN: Code duplicated, block: B:158:0x0278  */
    /* JADX WARN: Code duplicated, block: B:160:0x0284  */
    /* JADX WARN: Code duplicated, block: B:161:0x0287  */
    /* JADX WARN: Code duplicated, block: B:163:0x028a  */
    /* JADX WARN: Code duplicated, block: B:164:0x0293  */
    /* JADX WARN: Code duplicated, block: B:166:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:167:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:169:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:170:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:172:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:173:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:176:0x0301  */
    /* JADX WARN: Code duplicated, block: B:180:0x031b  */
    /* JADX WARN: Code duplicated, block: B:181:0x031e  */
    /* JADX WARN: Code duplicated, block: B:184:0x0328  */
    /* JADX WARN: Code duplicated, block: B:185:0x032b  */
    /* JADX WARN: Code duplicated, block: B:188:0x0332 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:211:0x0375  */
    /* JADX WARN: Code duplicated, block: B:213:0x0378  */
    /* JADX WARN: Code duplicated, block: B:214:0x0384  */
    /* JADX WARN: Code duplicated, block: B:218:0x0393  */
    /* JADX WARN: Code duplicated, block: B:219:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:222:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:232:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:235:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:238:0x03df  */
    /* JADX WARN: Code duplicated, block: B:241:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:261:0x0476  */
    /* JADX WARN: Code duplicated, block: B:265:0x047c  */
    /* JADX WARN: Code duplicated, block: B:266:0x047f  */
    /* JADX WARN: Code duplicated, block: B:268:0x0482 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:269:0x0484  */
    /* JADX WARN: Code duplicated, block: B:270:0x0487  */
    /* JADX WARN: Code duplicated, block: B:273:0x048b  */
    /* JADX WARN: Code duplicated, block: B:274:0x048d  */
    /* JADX WARN: Code duplicated, block: B:276:0x0497  */
    /* JADX WARN: Code duplicated, block: B:277:0x049a  */
    /* JADX WARN: Code duplicated, block: B:280:0x049f  */
    /* JADX WARN: Code duplicated, block: B:281:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:283:0x04a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:284:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:285:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:287:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:300:0x04db A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:301:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:302:0x04df  */
    /* JADX WARN: Code duplicated, block: B:304:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:310:0x0304 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x017f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0188  */
    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.q1
    public int p2(in.swiggy.dls.im.componentkit.items.n0 n0Var) {
        in.swiggy.dls.im.componentkit.items.e eVar;
        int iN;
        boolean z;
        int iN2;
        int iN3;
        int iN4;
        int iN5;
        TextStyleV2 textStyleV2;
        int i2;
        int i3;
        int i4;
        int i5;
        int iN6;
        int iN7;
        in.swiggy.dls.im.componentkit.items.e eVar2;
        int iN8;
        in.swiggy.dls.im.componentkit.items.e eVar3;
        boolean z2;
        int iN9;
        in.swiggy.dls.im.componentkit.items.e eVar4;
        TextStyleV2 textStyleV3;
        int iN10;
        VariationOfferCalloutType variationOfferCalloutType;
        boolean z3;
        int iN11;
        String str;
        in.swiggy.android.dls.imageloading.e eVar5;
        TextStyleV2 textStyleV4;
        TextStyleV2 textStyleV5;
        int lineCount;
        boolean z4;
        boolean z5;
        int iN12;
        int iN13;
        int iN14;
        int i6;
        int i7;
        float fS;
        TextPaint textPaint;
        List list;
        ArrayList arrayList;
        Iterator it;
        int iV2;
        int i8;
        int i9;
        in.swiggy.dls.im.componentkit.models.i iVar;
        in.swiggy.dls.im.componentkit.models.h hVar;
        TextStyleV2 textStyleV6;
        Font font;
        Integer numValueOf;
        List list2;
        int lineCount2;
        String str2;
        n0Var.getClass();
        Function0 function0 = n0Var.y;
        in.swiggy.dls.im.componentkit.items.g0 g0Var = n0Var.X;
        boolean z6 = n0Var.m0;
        in.swiggy.dls.im.componentkit.models.j jVar = n0Var.f0;
        if (function0 == null || (eVar = (in.swiggy.dls.im.componentkit.items.e) function0.invoke()) == null) {
            return 0;
        }
        int iN15 = eVar.f83806d != null ? N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp) : 0;
        boolean z7 = n0Var.E;
        in.swiggy.android.widget.instamart.item.dependencies.a aVar = this.A0;
        int iN16 = (z7 || n0Var.F || n0Var.e0 != null) ? aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_23dp) : 0;
        if (n0Var.N == null && n0Var.j0 == null) {
            int iN17 = eVar.b != null ? N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_21dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_22dp) : 0;
            in.swiggy.dls.im.componentkit.items.b1 b1Var = eVar.f83805c;
            int iN18 = (b1Var == null || b1Var.f83764a == null) ? 0 : N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp);
            int iMax = Math.max(Math.max(iN17, iN18), (!z6 || eVar.b == null || (str2 = n0Var.f83922l) == null || StringsKt.T(str2)) ? 0 : aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_22dp));
            in.swiggy.dls.im.componentkit.items.b1 b1Var2 = eVar.f83805c;
            if ((b1Var2 != null ? b1Var2.f83765c : null) != Position.BOTTOM) {
                iN18 = 0;
            }
            iN = iN18 + iMax + (iMax > 0 ? aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp) : 0);
        } else {
            iN = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_33dp);
        }
        in.swiggy.dls.im.componentkit.items.b1 b1Var3 = eVar.f83813k;
        int iN19 = (b1Var3 == null || b1Var3.f83764a == null) ? 0 : N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_11dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp);
        in.swiggy.dls.im.componentkit.items.e eVar6 = this.A1;
        int iN20 = ((eVar6 != null ? eVar6.f83815m : null) == null && eVar.f83812j == null) ? 0 : N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_11dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp);
        TextStyleV2 textStyleV7 = eVar.f83804a;
        if (textStyleV7 != null) {
            float fS2 = r2() > 410.0f ? aVar.f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_14dp) : aVar.f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp);
            String str3 = n0Var.f83918h;
            int iV3 = v2();
            z = z6;
            Typeface typefaceA = ((in.swiggy.android.commonsui.view.fonts.d) aVar.f74127e.get()).a(Font.DLSGilroyMedium);
            float fK = aVar.f74130h.k(textStyleV7);
            typefaceA.getClass();
            if (iV3 <= 0) {
                lineCount2 = 1;
            } else {
                TextPaint textPaint2 = new TextPaint();
                textPaint2.setAntiAlias(true);
                textPaint2.setTextSize(fS2);
                textPaint2.setTypeface(typefaceA);
                textPaint2.setLetterSpacing(fK);
                lineCount2 = new StaticLayout(str3, textPaint2, iV3, Layout.Alignment.ALIGN_NORMAL, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false).getLineCount();
            }
            int iMin = Math.min(3, lineCount2);
            if (iMin == 1) {
                iN2 = N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_17dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_18dp);
            } else if (iMin == 2) {
                iN2 = N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_33dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_35dp);
            } else if (iMin == 3) {
                iN2 = N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_49dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_52dp);
            }
            if (eVar.f83804a != null) {
                iN3 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp);
            } else {
                iN3 = 0;
            }
            if (eVar.f83811i != null) {
                iN4 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp);
            } else {
                iN4 = 0;
            }
            if (eVar.f83810h != null) {
                iN5 = N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_11dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp);
            } else {
                iN5 = 0;
            }
            textStyleV2 = eVar.f83809g;
            if (textStyleV2 != null) {
                if (!z && jVar != null && (list2 = jVar.f84229a) != null) {
                    List list3 = list2;
                    i2 = iN2;
                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                        Iterator it2 = list3.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                in.swiggy.dls.im.componentkit.models.i iVar2 = (in.swiggy.dls.im.componentkit.models.i) it2.next();
                                Iterator it3 = it2;
                                if ((iVar2 instanceof in.swiggy.dls.im.componentkit.models.h) || (iVar2 instanceof in.swiggy.dls.im.componentkit.models.f)) {
                                    z4 = true;
                                } else {
                                    it2 = it3;
                                }
                            }
                        }
                    }
                    z5 = z4;
                    iN12 = N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp);
                    if (z5) {
                        iN13 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_19dp);
                    } else {
                        iN13 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_9dp) + iN12;
                    }
                    if (z5) {
                        iN14 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp);
                    } else {
                        iN14 = 0;
                    }
                    if (jVar != null) {
                        i6 = jVar.f84232e;
                    } else {
                        i6 = 0;
                    }
                    int i10 = iN14;
                    if (jVar != null) {
                        i7 = jVar.f84231d;
                    } else {
                        i7 = 0;
                    }
                    if (r2() > 410.0f) {
                        fS = aVar.f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_11dp);
                    } else {
                        fS = aVar.f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_10dp);
                    }
                    textPaint = new TextPaint();
                    i4 = iN16;
                    textPaint.setAntiAlias(true);
                    textPaint.setTextSize(fS);
                    textPaint.setLetterSpacing(aVar.f74130h.k(textStyleV2));
                    if (jVar != null) {
                        list = jVar.f84229a;
                    } else {
                        list = null;
                    }
                    if (list == null) {
                        list = EmptyList.f87280a;
                    }
                    arrayList = new ArrayList();
                    it = list.iterator();
                    while (it.hasNext()) {
                        iVar = (in.swiggy.dls.im.componentkit.models.i) it.next();
                        Iterator it4 = it;
                        if (iVar instanceof in.swiggy.dls.im.componentkit.models.h) {
                            hVar = (in.swiggy.dls.im.componentkit.models.h) iVar;
                        } else {
                            hVar = null;
                        }
                        if (hVar == null) {
                            numValueOf = null;
                        } else {
                            textStyleV6 = hVar.f84227d;
                            if (kotlin.text.x.p(textStyleV6.name(), "_MEDIUM", false)) {
                                font = Font.DLSGilroyMedium;
                            } else if (kotlin.text.x.p(textStyleV6.name(), "_REGULAR", false)) {
                                font = Font.DLSGilroyRegular;
                            } else if (kotlin.text.x.p(textStyleV6.name(), "_BLACK", false)) {
                                font = Font.DLSGilroyBlack;
                            } else {
                                font = Font.DLSGilroyBold;
                            }
                            textPaint.setTypeface(((in.swiggy.android.commonsui.view.fonts.d) aVar.f74127e.get()).a(font));
                            textPaint.setLetterSpacing(aVar.f74130h.k(textStyleV6));
                            int iCeil = (int) Math.ceil(textPaint.measureText(hVar.f84225a));
                            in.swiggy.dls.common_component_kit.model.l lVar = hVar.f84226c;
                            numValueOf = Integer.valueOf(iCeil + ((int) lVar.f79671a) + ((int) lVar.f79672c));
                        }
                        if (numValueOf != null) {
                            arrayList.add(numValueOf);
                        }
                        textPaint = textPaint;
                        it = it4;
                        i6 = i6;
                        iN4 = iN4;
                        iN5 = iN5;
                    }
                    i3 = iN4;
                    i5 = iN5;
                    int i11 = i6;
                    int iV4 = v2();
                    if (jVar != null) {
                        iV2 = jVar.f84230c;
                    } else {
                        iV2 = v2();
                    }
                    int iMin2 = Math.min(iV4, iV2);
                    if (jVar != null) {
                        i8 = jVar.f84233f;
                    } else {
                        i8 = 2;
                    }
                    if (!arrayList.isEmpty() || iMin2 <= 0) {
                        i9 = 0;
                    } else {
                        Iterator it5 = arrayList.iterator();
                        int i12 = 0;
                        int i13 = 1;
                        int i14 = 0;
                        while (it5.hasNext()) {
                            int iIntValue = ((Number) it5.next()).intValue();
                            int i15 = ((i12 <= 0 || i7 < 0) ? 0 : i7) + iIntValue;
                            it5 = it5;
                            if (i12 > 0 && i14 + i15 > iMin2) {
                                if (i13 >= (i8 < 1 ? 1 : i8)) {
                                    break;
                                }
                                i13++;
                                i14 = iIntValue;
                                i12 = 1;
                            } else {
                                i14 += i15;
                                i12++;
                            }
                        }
                        i9 = i13;
                    }
                    int i16 = i9 > 0 ? ((i9 - 1) * i11) + (iN13 * i9) + i10 : 0;
                    if (n0Var.l0 != null) {
                        iN6 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_7dp) + N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp) + aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_6dp);
                    } else {
                        iN6 = 0;
                    }
                    if (eVar.f83812j != null && eVar.b == null && eVar.f83805c == null && eVar.f83813k == null && eVar.f83815m == null) {
                        iN7 = 0;
                    } else {
                        iN7 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp);
                    }
                    eVar2 = this.A1;
                    if (eVar2 != null || eVar2.f83807e == null) {
                        iN8 = 0;
                    } else {
                        iN8 = N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp);
                    }
                    eVar3 = this.A1;
                    if (eVar3 == null && (textStyleV5 = eVar3.f83808f) != null) {
                        float fS3 = r2() > 410.0f ? aVar.f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_11dp) : aVar.f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_10dp);
                        String str4 = g0Var != null ? g0Var.f83828a : null;
                        int iV5 = v2() - aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_10dp);
                        Typeface typefaceA2 = ((in.swiggy.android.commonsui.view.fonts.d) aVar.f74127e.get()).a(Font.DLSGilroyBold);
                        float fK2 = aVar.f74130h.k(textStyleV5);
                        typefaceA2.getClass();
                        if (iV5 <= 0) {
                            lineCount = 1;
                        } else {
                            TextPaint textPaint3 = new TextPaint();
                            textPaint3.setAntiAlias(true);
                            textPaint3.setTextSize(fS3);
                            textPaint3.setTypeface(typefaceA2);
                            textPaint3.setLetterSpacing(fK2);
                            lineCount = new StaticLayout(str4, textPaint3, iV5, Layout.Alignment.ALIGN_NORMAL, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false).getLineCount();
                        }
                        int iMin3 = Math.min(2, lineCount);
                        z2 = true;
                        if (iMin3 == 1) {
                            iN9 = N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp);
                        } else if (iMin3 == 2) {
                            iN9 = N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_24dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_25dp);
                        }
                        eVar4 = this.A1;
                        if (eVar4 != null) {
                            textStyleV3 = eVar4.f83808f;
                        } else {
                            textStyleV3 = null;
                        }
                        if (textStyleV3 != null) {
                            iN10 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_5dp);
                        } else {
                            if (eVar4 != null) {
                                textStyleV4 = eVar4.f83807e;
                            } else {
                                textStyleV4 = null;
                            }
                            if (textStyleV4 != null) {
                                iN10 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_5dp);
                            } else {
                                iN10 = 0;
                            }
                        }
                        if (g0Var != null) {
                            variationOfferCalloutType = g0Var.n;
                        } else {
                            variationOfferCalloutType = null;
                        }
                        if (variationOfferCalloutType == VariationOfferCalloutType.OFFER_CALLOUT_TYPE_BXGY) {
                            z3 = z2;
                        } else {
                            z3 = false;
                        }
                        if (!z3) {
                            if (g0Var != null) {
                                str = g0Var.f83828a;
                            } else {
                                str = null;
                            }
                            if (str == null && !StringsKt.T(str)) {
                                String str5 = (g0Var == null || (eVar5 = g0Var.f83837k) == null) ? null : eVar5.f45173a;
                                if (str5 != null && !StringsKt.T(str5)) {
                                    iN11 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_6dp) + aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_24dp);
                                } else if (z3) {
                                    iN11 = 0;
                                } else {
                                    iN11 = iN8 + iN9;
                                }
                            } else if (z3) {
                                iN11 = 0;
                            } else {
                                iN11 = iN8 + iN9;
                            }
                        } else if (z3) {
                            iN11 = 0;
                        } else {
                            iN11 = iN8 + iN9;
                        }
                        if (z3) {
                            iN10 = 0;
                        }
                        return iN11 + iN10 + Math.max(i3, i5) + i16 + iN6 + i2 + iN3 + androidx.activity.a.a(iN, iN19, iN15 + i4 + aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_6dp) + t2(), iN20) + iN7;
                    }
                    z2 = true;
                    iN9 = 0;
                    eVar4 = this.A1;
                    if (eVar4 != null) {
                        textStyleV3 = eVar4.f83808f;
                    } else {
                        textStyleV3 = null;
                    }
                    if (textStyleV3 != null) {
                        iN10 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_5dp);
                    } else {
                        if (eVar4 != null) {
                            textStyleV4 = eVar4.f83807e;
                        } else {
                            textStyleV4 = null;
                        }
                        if (textStyleV4 != null) {
                            iN10 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_5dp);
                        } else {
                            iN10 = 0;
                        }
                    }
                    if (g0Var != null) {
                        variationOfferCalloutType = g0Var.n;
                    } else {
                        variationOfferCalloutType = null;
                    }
                    if (variationOfferCalloutType == VariationOfferCalloutType.OFFER_CALLOUT_TYPE_BXGY) {
                        z3 = z2;
                    } else {
                        z3 = false;
                    }
                    if (!z3) {
                        if (g0Var != null) {
                            str = g0Var.f83828a;
                        } else {
                            str = null;
                        }
                        if (str == null) {
                            if (z3) {
                                iN11 = 0;
                            } else {
                                iN11 = iN8 + iN9;
                            }
                        } else if (z3) {
                            iN11 = 0;
                        } else {
                            iN11 = iN8 + iN9;
                        }
                    } else if (z3) {
                        iN11 = 0;
                    } else {
                        iN11 = iN8 + iN9;
                    }
                    if (z3) {
                        iN10 = 0;
                    }
                    return iN11 + iN10 + Math.max(i3, i5) + i16 + iN6 + i2 + iN3 + androidx.activity.a.a(iN, iN19, iN15 + i4 + aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_6dp) + t2(), iN20) + iN7;
                }
                i2 = iN2;
                z4 = false;
                z5 = z4;
                iN12 = N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp);
                if (z5) {
                    iN13 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_19dp);
                } else {
                    iN13 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_9dp) + iN12;
                }
                if (z5) {
                    iN14 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp);
                } else {
                    iN14 = 0;
                }
                if (jVar != null) {
                    i6 = jVar.f84232e;
                } else {
                    i6 = 0;
                }
                int i17 = iN14;
                if (jVar != null) {
                    i7 = jVar.f84231d;
                } else {
                    i7 = 0;
                }
                if (r2() > 410.0f) {
                    fS = aVar.f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_11dp);
                } else {
                    fS = aVar.f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_10dp);
                }
                textPaint = new TextPaint();
                i4 = iN16;
                textPaint.setAntiAlias(true);
                textPaint.setTextSize(fS);
                textPaint.setLetterSpacing(aVar.f74130h.k(textStyleV2));
                if (jVar != null) {
                    list = jVar.f84229a;
                } else {
                    list = null;
                }
                if (list == null) {
                    list = EmptyList.f87280a;
                }
                arrayList = new ArrayList();
                it = list.iterator();
                while (it.hasNext()) {
                    iVar = (in.swiggy.dls.im.componentkit.models.i) it.next();
                    Iterator it6 = it;
                    if (iVar instanceof in.swiggy.dls.im.componentkit.models.h) {
                        hVar = (in.swiggy.dls.im.componentkit.models.h) iVar;
                    } else {
                        hVar = null;
                    }
                    if (hVar == null) {
                        numValueOf = null;
                    } else {
                        textStyleV6 = hVar.f84227d;
                        if (kotlin.text.x.p(textStyleV6.name(), "_MEDIUM", false)) {
                            font = Font.DLSGilroyMedium;
                        } else if (kotlin.text.x.p(textStyleV6.name(), "_REGULAR", false)) {
                            font = Font.DLSGilroyRegular;
                        } else if (kotlin.text.x.p(textStyleV6.name(), "_BLACK", false)) {
                            font = Font.DLSGilroyBlack;
                        } else {
                            font = Font.DLSGilroyBold;
                        }
                        textPaint.setTypeface(((in.swiggy.android.commonsui.view.fonts.d) aVar.f74127e.get()).a(font));
                        textPaint.setLetterSpacing(aVar.f74130h.k(textStyleV6));
                        int iCeil2 = (int) Math.ceil(textPaint.measureText(hVar.f84225a));
                        in.swiggy.dls.common_component_kit.model.l lVar2 = hVar.f84226c;
                        numValueOf = Integer.valueOf(iCeil2 + ((int) lVar2.f79671a) + ((int) lVar2.f79672c));
                    }
                    if (numValueOf != null) {
                        arrayList.add(numValueOf);
                    }
                    textPaint = textPaint;
                    it = it6;
                    i6 = i6;
                    iN4 = iN4;
                    iN5 = iN5;
                }
                i3 = iN4;
                i5 = iN5;
                int i18 = i6;
                int iV6 = v2();
                if (jVar != null) {
                    iV2 = jVar.f84230c;
                } else {
                    iV2 = v2();
                }
                int iMin4 = Math.min(iV6, iV2);
                if (jVar != null) {
                    i8 = jVar.f84233f;
                } else {
                    i8 = 2;
                }
                if (arrayList.isEmpty()) {
                    i9 = 0;
                } else {
                    i9 = 0;
                }
                if (i9 > 0) {
                }
                if (n0Var.l0 != null) {
                    iN6 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_7dp) + N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp) + aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_6dp);
                } else {
                    iN6 = 0;
                }
                if (eVar.f83812j != null) {
                    iN7 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp);
                } else {
                    iN7 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp);
                }
                eVar2 = this.A1;
                if (eVar2 != null) {
                    iN8 = 0;
                } else {
                    iN8 = 0;
                }
                eVar3 = this.A1;
                if (eVar3 == null) {
                    z2 = true;
                    iN9 = 0;
                } else {
                    z2 = true;
                    iN9 = 0;
                }
                eVar4 = this.A1;
                if (eVar4 != null) {
                    textStyleV3 = eVar4.f83808f;
                } else {
                    textStyleV3 = null;
                }
                if (textStyleV3 != null) {
                    iN10 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_5dp);
                } else {
                    if (eVar4 != null) {
                        textStyleV4 = eVar4.f83807e;
                    } else {
                        textStyleV4 = null;
                    }
                    if (textStyleV4 != null) {
                        iN10 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_5dp);
                    } else {
                        iN10 = 0;
                    }
                }
                if (g0Var != null) {
                    variationOfferCalloutType = g0Var.n;
                } else {
                    variationOfferCalloutType = null;
                }
                if (variationOfferCalloutType == VariationOfferCalloutType.OFFER_CALLOUT_TYPE_BXGY) {
                    z3 = z2;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    if (g0Var != null) {
                        str = g0Var.f83828a;
                    } else {
                        str = null;
                    }
                    if (str == null) {
                        if (z3) {
                            iN11 = 0;
                        } else {
                            iN11 = iN8 + iN9;
                        }
                    } else if (z3) {
                        iN11 = 0;
                    } else {
                        iN11 = iN8 + iN9;
                    }
                } else if (z3) {
                    iN11 = 0;
                } else {
                    iN11 = iN8 + iN9;
                }
                if (z3) {
                    iN10 = 0;
                }
                return iN11 + iN10 + Math.max(i3, i5) + i16 + iN6 + i2 + iN3 + androidx.activity.a.a(iN, iN19, iN15 + i4 + aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_6dp) + t2(), iN20) + iN7;
            }
            i2 = iN2;
            iN3 = iN3;
            i3 = iN4;
            i4 = iN16;
            i5 = iN5;
            if (n0Var.l0 != null) {
                iN6 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_7dp) + N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp) + aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_6dp);
            } else {
                iN6 = 0;
            }
            if (eVar.f83812j != null) {
                iN7 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp);
            } else {
                iN7 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp);
            }
            eVar2 = this.A1;
            if (eVar2 != null) {
                iN8 = 0;
            } else {
                iN8 = 0;
            }
            eVar3 = this.A1;
            if (eVar3 == null) {
                z2 = true;
                iN9 = 0;
            } else {
                z2 = true;
                iN9 = 0;
            }
            eVar4 = this.A1;
            if (eVar4 != null) {
                textStyleV3 = eVar4.f83808f;
            } else {
                textStyleV3 = null;
            }
            if (textStyleV3 != null) {
                iN10 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_5dp);
            } else {
                if (eVar4 != null) {
                    textStyleV4 = eVar4.f83807e;
                } else {
                    textStyleV4 = null;
                }
                if (textStyleV4 != null) {
                    iN10 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_5dp);
                } else {
                    iN10 = 0;
                }
            }
            if (g0Var != null) {
                variationOfferCalloutType = g0Var.n;
            } else {
                variationOfferCalloutType = null;
            }
            if (variationOfferCalloutType == VariationOfferCalloutType.OFFER_CALLOUT_TYPE_BXGY) {
                z3 = z2;
            } else {
                z3 = false;
            }
            if (!z3) {
                if (g0Var != null) {
                    str = g0Var.f83828a;
                } else {
                    str = null;
                }
                if (str == null) {
                    if (z3) {
                        iN11 = 0;
                    } else {
                        iN11 = iN8 + iN9;
                    }
                } else if (z3) {
                    iN11 = 0;
                } else {
                    iN11 = iN8 + iN9;
                }
            } else if (z3) {
                iN11 = 0;
            } else {
                iN11 = iN8 + iN9;
            }
            if (z3) {
                iN10 = 0;
            }
            return iN11 + iN10 + Math.max(i3, i5) + i16 + iN6 + i2 + iN3 + androidx.activity.a.a(iN, iN19, iN15 + i4 + aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_6dp) + t2(), iN20) + iN7;
        }
        z = z6;
        iN15 = iN15;
        iN2 = 0;
        if (eVar.f83804a != null) {
            iN3 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp);
        } else {
            iN3 = 0;
        }
        if (eVar.f83811i != null) {
            iN4 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp);
        } else {
            iN4 = 0;
        }
        if (eVar.f83810h != null) {
            iN5 = N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_11dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp);
        } else {
            iN5 = 0;
        }
        textStyleV2 = eVar.f83809g;
        if (textStyleV2 != null) {
            if (!z) {
                i2 = iN2;
                z4 = false;
            } else {
                i2 = iN2;
                z4 = false;
            }
            z5 = z4;
            iN12 = N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp);
            if (z5) {
                iN13 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_19dp);
            } else {
                iN13 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_9dp) + iN12;
            }
            if (z5) {
                iN14 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp);
            } else {
                iN14 = 0;
            }
            if (jVar != null) {
                i6 = jVar.f84232e;
            } else {
                i6 = 0;
            }
            int i19 = iN14;
            if (jVar != null) {
                i7 = jVar.f84231d;
            } else {
                i7 = 0;
            }
            if (r2() > 410.0f) {
                fS = aVar.f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_11dp);
            } else {
                fS = aVar.f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_10dp);
            }
            textPaint = new TextPaint();
            i4 = iN16;
            textPaint.setAntiAlias(true);
            textPaint.setTextSize(fS);
            textPaint.setLetterSpacing(aVar.f74130h.k(textStyleV2));
            if (jVar != null) {
                list = jVar.f84229a;
            } else {
                list = null;
            }
            if (list == null) {
                list = EmptyList.f87280a;
            }
            arrayList = new ArrayList();
            it = list.iterator();
            while (it.hasNext()) {
                iVar = (in.swiggy.dls.im.componentkit.models.i) it.next();
                Iterator it7 = it;
                if (iVar instanceof in.swiggy.dls.im.componentkit.models.h) {
                    hVar = (in.swiggy.dls.im.componentkit.models.h) iVar;
                } else {
                    hVar = null;
                }
                if (hVar == null) {
                    numValueOf = null;
                } else {
                    textStyleV6 = hVar.f84227d;
                    if (kotlin.text.x.p(textStyleV6.name(), "_MEDIUM", false)) {
                        font = Font.DLSGilroyMedium;
                    } else if (kotlin.text.x.p(textStyleV6.name(), "_REGULAR", false)) {
                        font = Font.DLSGilroyRegular;
                    } else if (kotlin.text.x.p(textStyleV6.name(), "_BLACK", false)) {
                        font = Font.DLSGilroyBlack;
                    } else {
                        font = Font.DLSGilroyBold;
                    }
                    textPaint.setTypeface(((in.swiggy.android.commonsui.view.fonts.d) aVar.f74127e.get()).a(font));
                    textPaint.setLetterSpacing(aVar.f74130h.k(textStyleV6));
                    int iCeil3 = (int) Math.ceil(textPaint.measureText(hVar.f84225a));
                    in.swiggy.dls.common_component_kit.model.l lVar3 = hVar.f84226c;
                    numValueOf = Integer.valueOf(iCeil3 + ((int) lVar3.f79671a) + ((int) lVar3.f79672c));
                }
                if (numValueOf != null) {
                    arrayList.add(numValueOf);
                }
                textPaint = textPaint;
                it = it7;
                i6 = i6;
                iN4 = iN4;
                iN5 = iN5;
            }
            i3 = iN4;
            i5 = iN5;
            int i110 = i6;
            int iV7 = v2();
            if (jVar != null) {
                iV2 = jVar.f84230c;
            } else {
                iV2 = v2();
            }
            int iMin5 = Math.min(iV7, iV2);
            if (jVar != null) {
                i8 = jVar.f84233f;
            } else {
                i8 = 2;
            }
            if (arrayList.isEmpty()) {
                i9 = 0;
            } else {
                i9 = 0;
            }
            if (i9 > 0) {
            }
            if (n0Var.l0 != null) {
                iN6 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_7dp) + N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp) + aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_6dp);
            } else {
                iN6 = 0;
            }
            if (eVar.f83812j != null) {
                iN7 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp);
            } else {
                iN7 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp);
            }
            eVar2 = this.A1;
            if (eVar2 != null) {
                iN8 = 0;
            } else {
                iN8 = 0;
            }
            eVar3 = this.A1;
            if (eVar3 == null) {
                z2 = true;
                iN9 = 0;
            } else {
                z2 = true;
                iN9 = 0;
            }
            eVar4 = this.A1;
            if (eVar4 != null) {
                textStyleV3 = eVar4.f83808f;
            } else {
                textStyleV3 = null;
            }
            if (textStyleV3 != null) {
                iN10 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_5dp);
            } else {
                if (eVar4 != null) {
                    textStyleV4 = eVar4.f83807e;
                } else {
                    textStyleV4 = null;
                }
                if (textStyleV4 != null) {
                    iN10 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_5dp);
                } else {
                    iN10 = 0;
                }
            }
            if (g0Var != null) {
                variationOfferCalloutType = g0Var.n;
            } else {
                variationOfferCalloutType = null;
            }
            if (variationOfferCalloutType == VariationOfferCalloutType.OFFER_CALLOUT_TYPE_BXGY) {
                z3 = z2;
            } else {
                z3 = false;
            }
            if (!z3) {
                if (g0Var != null) {
                    str = g0Var.f83828a;
                } else {
                    str = null;
                }
                if (str == null) {
                    if (z3) {
                        iN11 = 0;
                    } else {
                        iN11 = iN8 + iN9;
                    }
                } else if (z3) {
                    iN11 = 0;
                } else {
                    iN11 = iN8 + iN9;
                }
            } else if (z3) {
                iN11 = 0;
            } else {
                iN11 = iN8 + iN9;
            }
            if (z3) {
                iN10 = 0;
            }
            return iN11 + iN10 + Math.max(i3, i5) + i16 + iN6 + i2 + iN3 + androidx.activity.a.a(iN, iN19, iN15 + i4 + aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_6dp) + t2(), iN20) + iN7;
        }
        i2 = iN2;
        iN3 = iN3;
        i3 = iN4;
        i4 = iN16;
        i5 = iN5;
        if (n0Var.l0 != null) {
            iN6 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_7dp) + N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp) + aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_6dp);
        } else {
            iN6 = 0;
        }
        if (eVar.f83812j != null) {
            iN7 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp);
        } else {
            iN7 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp);
        }
        eVar2 = this.A1;
        if (eVar2 != null) {
            iN8 = 0;
        } else {
            iN8 = 0;
        }
        eVar3 = this.A1;
        if (eVar3 == null) {
            z2 = true;
            iN9 = 0;
        } else {
            z2 = true;
            iN9 = 0;
        }
        eVar4 = this.A1;
        if (eVar4 != null) {
            textStyleV3 = eVar4.f83808f;
        } else {
            textStyleV3 = null;
        }
        if (textStyleV3 != null) {
            iN10 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_5dp);
        } else {
            if (eVar4 != null) {
                textStyleV4 = eVar4.f83807e;
            } else {
                textStyleV4 = null;
            }
            if (textStyleV4 != null) {
                iN10 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_5dp);
            } else {
                iN10 = 0;
            }
        }
        if (g0Var != null) {
            variationOfferCalloutType = g0Var.n;
        } else {
            variationOfferCalloutType = null;
        }
        if (variationOfferCalloutType == VariationOfferCalloutType.OFFER_CALLOUT_TYPE_BXGY) {
            z3 = z2;
        } else {
            z3 = false;
        }
        if (!z3) {
            if (g0Var != null) {
                str = g0Var.f83828a;
            } else {
                str = null;
            }
            if (str == null) {
                if (z3) {
                    iN11 = 0;
                } else {
                    iN11 = iN8 + iN9;
                }
            } else if (z3) {
                iN11 = 0;
            } else {
                iN11 = iN8 + iN9;
            }
        } else if (z3) {
            iN11 = 0;
        } else {
            iN11 = iN8 + iN9;
        }
        if (z3) {
            iN10 = 0;
        }
        return iN11 + iN10 + Math.max(i3, i5) + i16 + iN6 + i2 + iN3 + androidx.activity.a.a(iN, iN19, iN15 + i4 + aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_6dp) + t2(), iN20) + iN7;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.q1
    public final String q2(Variation variation, in.swiggy.dls.im.componentkit.items.a0 a0Var, boolean z) {
        Position position;
        Price price;
        Price price2;
        Price price3;
        boolean z2 = z || (a0Var != null && a0Var.f83756h);
        boolean z3 = (a0Var == null || a0Var.f83756h) ? false : true;
        Integer numValueOf = null;
        Integer numValueOf2 = (variation == null || (price3 = variation.getPrice()) == null) ? null : Integer.valueOf((int) price3.getActual());
        if (variation != null && (price2 = variation.getPrice()) != null) {
            numValueOf = Integer.valueOf((int) price2.getDiscounted());
        }
        boolean zE = Intrinsics.e(numValueOf2, numValueOf);
        String strI = "";
        if (!zE && variation != null && (price = variation.getPrice()) != null) {
            strI = androidx.camera.camera2.internal.l.i((int) price.getActual(), "₹");
        }
        int i2 = a0Var != null ? a0Var.f83750a : 0;
        TextStyleV2 textStyleV2 = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
        TextColor textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
        if (!z2) {
            position = z3 ? Position.BOTTOM : Position.RIGHT;
        } else if (z) {
            if (i2 < 0 || i2 >= 1000) {
                textStyleV2 = (1000 > i2 || i2 >= 10000) ? TextStyleV2.OVERLINE_NEUTRAL_BOLD : TextStyleV2.BODY3_NEUTRAL_BOLD;
            } else {
                textStyleV2 = TextStyleV2.BODY1_NEUTRAL_BOLD;
            }
            textColor = TextColor.TEXT_COLOR_DISABLED;
            position = Position.LEFT;
        } else {
            position = Position.BOTTOM;
        }
        TextStyleV2 textStyleV3 = textStyleV2;
        TextColor textColor2 = textColor;
        Position position2 = position;
        in.swiggy.dls.im.componentkit.items.e eVar = this.A1;
        if (eVar != null) {
            eVar.f83805c = new in.swiggy.dls.im.componentkit.items.b1(textStyleV3, textColor2, position2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
        }
        return strI;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.q1
    public final boolean s2() {
        return this.q2;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.q1
    public final int v2() {
        return ((Number) this.o2.getF87262a()).intValue();
    }

    /* JADX WARN: Code duplicated, block: B:69:0x014d  */
    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.q1
    public final in.swiggy.dls.im.componentkit.items.g0 w2(Variation variation) {
        List<OfferCallout> offerCallout;
        OfferCallout offerCallout2;
        String creativeId;
        TextColor textColorC;
        Integer num;
        String textColor;
        String string;
        Object failure;
        String creativeId2;
        if (variation != null && (offerCallout = variation.getOfferCallout()) != null && (offerCallout2 = (OfferCallout) CollectionsKt.firstOrNull(offerCallout)) != null) {
            Cta cta = offerCallout2.getCta();
            if (cta == null || (creativeId = cta.getCreativeId()) == null || offerCallout2.getText().length() == 0) {
                creativeId = null;
            }
            String backgroundImageId = offerCallout2.getBackgroundImageId();
            in.swiggy.android.widget.instamart.item.dependencies.a aVar = this.A0;
            int iN = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp);
            in.swiggy.dls.im.componentkit.items.g0 g0VarW2 = super.w2(variation);
            if (g0VarW2 != null) {
                OfferCalloutType type = offerCallout2.getType();
                OfferCalloutType offerCalloutType = OfferCalloutType.OFFER_CALLOUT_TYPE_BXGY;
                if (type == offerCalloutType) {
                    String textColor2 = offerCallout2.getTextColor();
                    textColorC = in.swiggy.android.dlsutils.e.c(textColor2 != null ? StringsKt.u0(textColor2).toString() : null, "text_color_high_emphasis");
                } else {
                    textColorC = g0VarW2.f83829c;
                }
                TextColor textColor3 = textColorC;
                Cta cta2 = offerCallout2.getCta();
                String str = (cta2 == null || (creativeId2 = cta2.getCreativeId()) == null || offerCallout2.getText().length() == 0) ? null : creativeId2;
                in.swiggy.android.dls.imageloading.e eVar = creativeId != null ? new in.swiggy.android.dls.imageloading.e(creativeId, in.swiggy.android.commonsui.utils.dls.j.a(aVar.f74128f, this.k2, Integer.valueOf(iN), Integer.valueOf(iN), false, false, 1010), in.swiggy.android.commonsui.utils.dls.i.c(aVar.f74129g, 0, true, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 25)) : null;
                in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a(aVar.f74128f, this.k2, null, null, false, false, 1022);
                String offerId = offerCallout2.getOfferId();
                VariationOfferCalloutType variationOfferCalloutType = l1.f74246a[offerCallout2.getType().ordinal()] == 1 ? VariationOfferCalloutType.OFFER_CALLOUT_TYPE_BXGY : VariationOfferCalloutType.OFFER_CALLOUT_TYPE_INVALID;
                if (offerCallout2.getType() != offerCalloutType || (textColor = offerCallout2.getTextColor()) == null || (string = StringsKt.u0(textColor).toString()) == null) {
                    num = null;
                } else {
                    Pattern patternCompile = Pattern.compile("^#(?:[0-9a-fA-F]{2}){0,1}(?:[0-9a-fA-F]{3}){1,2}$");
                    if (!patternCompile.matcher(string).matches() && !patternCompile.matcher(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX.concat(string)).matches()) {
                        string = null;
                    }
                    if (string != null) {
                        try {
                            kotlin.k kVar = Result.b;
                            if (!StringsKt.h0(string, '#')) {
                                string = ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX.concat(string);
                            }
                            failure = Integer.valueOf(Color.parseColor(string));
                        } catch (Throwable th) {
                            kotlin.k kVar2 = Result.b;
                            failure = new Result.Failure(th);
                        }
                        if (failure instanceof Result.Failure) {
                            failure = null;
                        }
                        num = (Integer) failure;
                    } else {
                        num = null;
                    }
                }
                in.swiggy.android.dls.imageloading.e eVar2 = backgroundImageId != null ? new in.swiggy.android.dls.imageloading.e(backgroundImageId, in.swiggy.android.commonsui.utils.dls.j.a(aVar.f74128f, this.k2, null, null, false, false, 1022), in.swiggy.android.commonsui.utils.dls.i.c(aVar.f74129g, 0, true, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 25)) : null;
                String str2 = g0VarW2.f83828a;
                String str3 = g0VarW2.b;
                TextStyleV2 textStyleV2 = g0VarW2.f83830d;
                TextColor textColor4 = g0VarW2.f83831e;
                TextStyleV2 textStyleV3 = g0VarW2.f83832f;
                String str4 = g0VarW2.f83833g;
                Function1 function1 = g0VarW2.f83834h;
                function1.getClass();
                return new in.swiggy.dls.im.componentkit.items.g0(str2, str3, textColor3, textStyleV2, textColor4, textStyleV3, str4, function1, str, eVar, eVar2, aVarA, offerId, variationOfferCalloutType, num);
            }
        }
        return null;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.q1
    public List x2(Variation variation, in.swiggy.dls.im.componentkit.items.a0 a0Var, List list) {
        ArrayList arrayList;
        String listingDescription;
        Price price;
        FlashSalePrice flashSalePrice;
        List list2 = a0Var != null ? a0Var.f83758j : null;
        if (list != null) {
            List<OfferHighlights> list3 = list;
            arrayList = new ArrayList(kotlin.collections.b0.q(list3, 10));
            for (OfferHighlights offerHighlights : list3) {
                in.swiggy.dls.im.componentkit.items.e eVar = this.A1;
                if (eVar != null) {
                    eVar.f83812j = TextStyleV2.CAPTION_NEUTRAL_BOLD;
                }
                String text = offerHighlights.getText();
                TextColor textColorC = in.swiggy.android.dlsutils.e.c(offerHighlights.getTextColor(), "text_color_high_emphasis");
                in.swiggy.dls.im.componentkit.items.e eVar2 = this.A1;
                arrayList.add(new in.swiggy.dls.im.componentkit.items.o(8, textColorC, eVar2 != null ? eVar2.f83812j : null, text));
            }
        } else {
            arrayList = null;
        }
        if (a0Var == null || !a0Var.f83756h || O2(variation)) {
            if (list2 == null || !(!list2.isEmpty()) || !a0Var.f83752d) {
                return arrayList;
            }
            in.swiggy.dls.im.componentkit.items.e eVar3 = this.A1;
            if (eVar3 != null) {
                eVar3.f83812j = TextStyleV2.CAPTION_NEUTRAL_BOLD;
            }
            return list2;
        }
        in.swiggy.dls.im.componentkit.items.e eVar4 = this.A1;
        if (eVar4 != null) {
            eVar4.f83812j = TextStyleV2.CAPTION_NEUTRAL_BOLD;
        }
        if (variation == null || (price = variation.getPrice()) == null || (flashSalePrice = price.getFlashSalePrice()) == null || (listingDescription = flashSalePrice.getListingDescription()) == null) {
            listingDescription = "";
        }
        TextColor textColor = TextColor.SPECIAL_PRIMARY;
        in.swiggy.dls.im.componentkit.items.e eVar5 = this.A1;
        return kotlin.collections.z.c(new in.swiggy.dls.im.componentkit.items.o(8, textColor, eVar5 != null ? eVar5.f83812j : null, listingDescription));
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.q1
    public final in.swiggy.dls.common_component_kit.model.l z2(ListingVariantDisplayStyle listingVariantDisplayStyle) {
        int i2 = listingVariantDisplayStyle == null ? -1 : l1.b[listingVariantDisplayStyle.ordinal()];
        in.swiggy.android.widget.instamart.item.dependencies.a aVar = this.A0;
        if (i2 == 1) {
            in.swiggy.android.mvvm.services.k kVar = aVar.f74130h;
            in.swiggy.android.mvvm.services.k kVar2 = aVar.f74130h;
            return new in.swiggy.dls.common_component_kit.model.l(kVar.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp), kVar2.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp), kVar2.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp), kVar2.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp));
        }
        if (i2 != 2) {
            return new in.swiggy.dls.common_component_kit.model.l(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 15);
        }
        in.swiggy.android.mvvm.services.k kVar3 = aVar.f74130h;
        in.swiggy.android.mvvm.services.k kVar4 = aVar.f74130h;
        return new in.swiggy.dls.common_component_kit.model.l(kVar3.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp), kVar4.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp), kVar4.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp), kVar4.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp));
    }

    public /* synthetic */ m1(IMProductWithAnalytics iMProductWithAnalytics, AnalyticsData analyticsData, Function2 function2, kotlin.jvm.functions.d dVar, Function1 function1, in.swiggy.android.imCart.listeners.k kVar, int i2, int i3, in.swiggy.android.analytics.interfaces.a aVar, String str, Map map, BusinessLine businessLine, in.swiggy.android.widget.instamart.item.kit.b bVar, Function0 function0, in.swiggy.android.widget.instamart.item.kit.model.a aVar2, in.swiggy.android.commonsui.exoplayerpool.c cVar, WidgetVariant widgetVariant, in.swiggy.android.imCart.g0 g0Var, in.swiggy.android.listingkit.interfaces.k kVar2, in.swiggy.android.listingkit.handlers.c cVar2, Function1 function3, ObservableInt observableInt, in.swiggy.android.widget.instamart.item.dependencies.a aVar3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, ThemeType themeType, int i4, int i5, int i6) {
        this(iMProductWithAnalytics, analyticsData, function2, dVar, function1, kVar, i2, i3, aVar, str, map, businessLine, bVar, function0, aVar2, cVar, widgetVariant, g0Var, kVar2, cVar2, function3, observableInt, aVar3, z, z2, z3, z4, z5, (i6 & 1073741824) != 0 ? ThemeType.THEME_TYPE_LIGHT : themeType, i4, i5);
    }
}
