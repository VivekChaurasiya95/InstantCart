package in.swiggy.android.widget.instamart.item.grid.viewModel;

import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.swiggy.im.v1.ItemCollectionCard;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.addbutton.AddItemButtonV2Variant;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.imCart.quantity.ItemType;
import in.swiggy.android.instamart_base.product.BackgroundGradient;
import in.swiggy.android.instamart_base.product.Cta;
import in.swiggy.android.instamart_base.product.DefaultTag;
import in.swiggy.android.instamart_base.product.FlashSalePrice;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.InstamartProductRating;
import in.swiggy.android.instamart_base.product.ListingVariantDisplayStyle;
import in.swiggy.android.instamart_base.product.ListingVariantInfo;
import in.swiggy.android.instamart_base.product.ListingVariantOption;
import in.swiggy.android.instamart_base.product.Offer;
import in.swiggy.android.instamart_base.product.OfferCallout;
import in.swiggy.android.instamart_base.product.OfferCalloutType;
import in.swiggy.android.instamart_base.product.OfferHighlights;
import in.swiggy.android.instamart_base.product.PrebookInfo;
import in.swiggy.android.instamart_base.product.Price;
import in.swiggy.android.instamart_base.product.SalePrice;
import in.swiggy.android.instamart_base.product.SalePriceType;
import in.swiggy.android.instamart_base.product.SlotInfo;
import in.swiggy.android.instamart_base.product.VariantSla;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.utils.VegClassifier;
import in.swiggy.android.mndutils.datamodel.ToolTipClassification;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import in.swiggy.android.widget.instamart.item.component.BaseItemV4Component;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.im.componentkit.items.OpenCollectionVariant;
import in.swiggy.dls.im.componentkit.items.Position;
import in.swiggy.dls.im.componentkit.items.tooltip.CKToolTipType;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public class q1 extends w1 implements in.swiggy.android.listingkit.interfaces.t, in.swiggy.android.widget.instamart.item.kit.c {
    public final in.swiggy.android.widget.instamart.item.dependencies.a A0;
    public in.swiggy.dls.im.componentkit.items.e A1;
    public final boolean C0;
    public final Lazy C1;
    public final Lazy T1;
    public final Lazy U1;
    public final Lazy V1;
    public final Lazy W1;
    public final Lazy X1;
    public final Lazy Y1;
    public final IMProductWithAnalytics Z;
    public final ArrayList Z1;
    public ToolTipTargetData a2;
    public boolean b2;
    public final BusinessLine c0;
    public final ThemeType c1;
    public final Lazy c2;
    public boolean d2;
    public final boolean e1;
    public in.swiggy.dls.im.componentkit.items.n0 e2;
    public int f2;
    public final ObservableField g1;
    public int g2;
    public Boolean h2;
    public boolean i2;
    public final InstamartProduct j2;
    public final WidgetVariant p0;
    public in.swiggy.android.widget.instamart.item.kit.interfaces.c p1;
    public final boolean x1;
    public final WeakReference y1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(IMProductWithAnalytics iMProductWithAnalytics, AnalyticsData analyticsData, Function2 function2, kotlin.jvm.functions.d dVar, Function1 function1, in.swiggy.android.imCart.listeners.k kVar, int i2, int i3, in.swiggy.android.analytics.interfaces.a aVar, String str, Map map, BusinessLine businessLine, in.swiggy.android.widget.instamart.item.kit.b bVar, Function0 function0, in.swiggy.android.widget.instamart.item.kit.model.a aVar2, in.swiggy.android.commonsui.exoplayerpool.c cVar, WidgetVariant widgetVariant, in.swiggy.android.imCart.g0 g0Var, in.swiggy.android.listingkit.interfaces.k kVar2, in.swiggy.android.listingkit.handlers.c cVar2, Function1 function3, ObservableInt observableInt, in.swiggy.android.widget.instamart.item.dependencies.a aVar3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, ThemeType themeType, boolean z6) {
        super(iMProductWithAnalytics, analyticsData, new c1(2, function2), dVar, kVar, i2, i3, aVar, str, map, businessLine, bVar, function0, null, aVar2, ItemCollectionCard.ViewType.VIEW_TYPE_OIC_V4.INSTANCE, cVar, g0Var, z, z2, function1, kVar2, function3, observableInt, z4, z5, aVar3);
        j4.t(iMProductWithAnalytics, kVar, aVar, str, businessLine);
        cVar.getClass();
        widgetVariant.getClass();
        kVar2.getClass();
        observableInt.getClass();
        aVar3.getClass();
        themeType.getClass();
        this.Z = iMProductWithAnalytics;
        this.c0 = businessLine;
        this.p0 = widgetVariant;
        this.A0 = aVar3;
        this.C0 = z3;
        this.c1 = themeType;
        this.e1 = z6;
        this.g1 = new ObservableField();
        int i4 = 1;
        this.x1 = true;
        this.y1 = cVar2 != null ? new WeakReference(cVar2) : null;
        this.C1 = LazyKt.lazy(new n1(this, 3));
        this.T1 = LazyKt.lazy(new androidx.compose.foundation.pager.h0(this, i3, 19));
        int i5 = 4;
        this.U1 = LazyKt.lazy(new in.swiggy.android.widget.instamart.item.component.l0(i5));
        this.V1 = LazyKt.lazy(new n1(this, i5));
        this.W1 = LazyKt.lazy(new n1(this, 5));
        this.X1 = LazyKt.lazy(new n1(this, 6));
        this.Y1 = LazyKt.lazy(new n1(this, 0));
        this.Z1 = new ArrayList();
        this.c2 = LazyKt.lazy(new n1(this, i4));
        this.f2 = -1;
        this.j2 = iMProductWithAnalytics.getItem();
    }

    public static in.swiggy.dls.im.componentkit.items.a1 E2(Variation variation) {
        boolean z = false;
        if (variation != null && variation.isSwitchItem()) {
            z = true;
        }
        return in.swiggy.android.widget.rxcards.viewmodels.rig.o.Q(z, variation != null ? variation.getSwitchStyleAttributes() : null);
    }

    public static OfferCallout n2(Variation variation) {
        List<OfferCallout> offerCallout = variation.getOfferCallout();
        Object obj = null;
        if (offerCallout == null) {
            return null;
        }
        for (Object obj2 : offerCallout) {
            if (((OfferCallout) obj2).getType() == OfferCalloutType.OFFER_CALLOUT_TYPE_BXGY) {
                obj = obj2;
                break;
            }
        }
        return (OfferCallout) obj;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.w1, in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final void B1() {
        FlashSalePrice flashSalePrice;
        FlashSalePrice flashSalePrice2;
        Variation variationR0 = R0();
        boolean z = true;
        boolean z2 = (variationR0 == null || (flashSalePrice = variationR0.getPrice().getFlashSalePrice()) == null || this.g2 > flashSalePrice.getRedemptionUnits()) ? false : true;
        ItemType itemTypeX0 = X0();
        in.swiggy.android.imCart.listeners.k kVar = this.f74179e;
        kVar.getClass();
        itemTypeX0.getClass();
        if (!(((variationR0 == null || (flashSalePrice2 = variationR0.getPrice().getFlashSalePrice()) == null || kVar.W1(variationR0.getItemId(), variationR0.getSpinId(), itemTypeX0) > flashSalePrice2.getRedemptionUnits()) ? false : true) ^ z2) && !this.i2) {
            z = false;
        }
        this.g2 = this.q.b;
        if (z) {
            this.e2 = null;
            this.f2 = -1;
            this.i2 = false;
            super.B1();
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0051  */
    public final String B2(Variation variation, in.swiggy.dls.im.componentkit.items.a0 a0Var, boolean z, String str) {
        Price price;
        String pricePerUnit;
        boolean z2 = false;
        boolean z3 = z || (a0Var != null && a0Var.f83756h);
        if (a0Var != null && !a0Var.f83756h) {
            z2 = true;
        }
        if ((str == null || StringsKt.T(str)) && (!z3 || a0Var == null || (str = a0Var.f83759k) == null || !com.google.android.play.core.appupdate.b.v0(str))) {
            if (!z2) {
                return variation != null ? null : null;
            }
            boolean z4 = a0Var.f83752d;
            str = a0Var.f83759k;
            if (z4 && str != null && com.google.android.play.core.appupdate.b.v0(str)) {
                in.swiggy.dls.im.componentkit.items.e eVar = this.A1;
                if (eVar != null) {
                    eVar.f83814l = new in.swiggy.dls.im.componentkit.items.b1(TextStyleV2.CAPTION_NEUTRAL_MEDIUM, TextColor.MAX_SAVER_PRIMARY, null, 0.6f, 4);
                }
            } else {
                if (variation != null || (price = variation.getPrice()) == null || (pricePerUnit = price.getPricePerUnit()) == null || !com.google.android.play.core.appupdate.b.v0(pricePerUnit)) {
                    return null;
                }
                str = variation.getPrice().getPricePerUnit();
            }
        }
        in.swiggy.dls.im.componentkit.items.e eVar2 = this.A1;
        if (eVar2 != null) {
            eVar2.f83813k = new in.swiggy.dls.im.componentkit.items.b1(TextStyleV2.CAPTION_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 1.0f, 4);
        }
        return str;
    }

    public in.swiggy.dls.im.componentkit.items.y0 D2(Variation variation) {
        VariantSla sla;
        if (variation == null || (sla = variation.getSla()) == null || StringsKt.T(sla.getValue()) || StringsKt.T(sla.getUnit())) {
            return null;
        }
        in.swiggy.dls.im.componentkit.items.e eVar = this.A1;
        if (eVar != null) {
            eVar.f83810h = TextStyleV2.CAPTION_NEUTRAL_BOLD;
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
        String value = T0().f74126d.getValue("sold_out_text");
        if (value == null) {
            value = "Sold Out!";
        }
        String str = value;
        a2(T0().f74126d);
        return in.swiggy.android.widgetlist.menufooter.di.a.T(iVar, z2, str, "", T0().f74128f, T0().f74129g, BusinessLine.Instamart);
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.w1, in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final void E1(in.swiggy.android.imCart.operations.i iVar) {
        iVar.getClass();
        Variation variation = this.s;
        String itemId = variation != null ? variation.getItemId() : null;
        in.swiggy.dls.im.componentkit.items.a1 a1VarE2 = E2(this.s);
        super.E1(iVar);
        Variation variation2 = this.s;
        this.i2 = !Intrinsics.e(itemId, variation2 != null ? variation2.getItemId() : null);
        boolean zE = Intrinsics.e(a1VarE2, E2(this.s));
        if (this.i2 || !zE) {
            this.e2 = null;
            this.f2 = -1;
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.w1
    public final in.swiggy.dls.im.componentkit.items.n0 F1() {
        return y2();
    }

    public Pair G2() {
        return (Pair) this.Y1.getF87262a();
    }

    public String I2(Variation variation, in.swiggy.dls.im.componentkit.items.a0 a0Var, boolean z) {
        TextStyleV2 textStyleV2;
        if (z && a0Var != null && a0Var.f83756h) {
            return null;
        }
        in.swiggy.dls.im.componentkit.items.e eVar = this.A1;
        if (eVar != null) {
            if (a0Var == null) {
                textStyleV2 = TextStyleV2.BODY2_NEUTRAL_BOLD;
            } else {
                int i2 = a0Var.f83750a;
                if (i2 < 0 || i2 >= 1000) {
                    textStyleV2 = (1000 > i2 || i2 >= 10000) ? TextStyleV2.OVERLINE_NEUTRAL_BOLD : TextStyleV2.BODY3_NEUTRAL_BOLD;
                } else {
                    textStyleV2 = TextStyleV2.BODY2_NEUTRAL_BOLD;
                }
            }
            eVar.b = textStyleV2;
        }
        return d2(variation);
    }

    public in.swiggy.dls.im.componentkit.models.j J2(ListingVariantInfo listingVariantInfo, String str, boolean z) {
        List<ListingVariantOption> options;
        this.b2 = false;
        if (str != null && (listingVariantInfo == null || (options = listingVariantInfo.getOptions()) == null || !options.isEmpty())) {
            if ((listingVariantInfo != null ? listingVariantInfo.getDisplayStyle() : null) != ListingVariantDisplayStyle.DISPLAY_STYLE_INVALID) {
                Pair pairG2 = G2();
                int iIntValue = ((Number) pairG2.f87263a).intValue();
                int iIntValue2 = ((Number) pairG2.b).intValue();
                CornerRadius cornerRadius = new CornerRadius(Float.valueOf(T0().f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_3dp)), Float.valueOf(T0().f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_3dp)), Float.valueOf(T0().f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_3dp)), Float.valueOf(T0().f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_3dp)));
                in.swiggy.dls.im.componentkit.models.e eVar = new in.swiggy.dls.im.componentkit.models.e(T0().f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_1dp), iIntValue);
                in.swiggy.dls.common_component_kit.model.l lVarZ2 = z2(listingVariantInfo != null ? listingVariantInfo.getDisplayStyle() : null);
                Lazy lazy = this.X1;
                in.swiggy.dls.im.componentkit.models.d dVar = new in.swiggy.dls.im.componentkit.models.d(cornerRadius, eVar, ((Number) lazy.getF87262a()).intValue(), 8);
                in.swiggy.dls.im.componentkit.models.d dVar2 = new in.swiggy.dls.im.componentkit.models.d(cornerRadius, in.swiggy.dls.im.componentkit.models.e.a(eVar, iIntValue2), ((Number) lazy.getF87262a()).intValue(), 8);
                int iV2 = v2();
                if (z) {
                    iV2 -= T0().f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_28dp);
                }
                int i2 = iV2;
                ArrayList arrayList = new ArrayList();
                ListingVariantDisplayStyle displayStyle = listingVariantInfo != null ? listingVariantInfo.getDisplayStyle() : null;
                int i3 = displayStyle == null ? -1 : p1.f74267a[displayStyle.ordinal()];
                if (i3 == 1) {
                    for (ListingVariantOption listingVariantOption : listingVariantInfo.getOptions()) {
                        if (StringsKt.u0(listingVariantOption.getValue()).toString().length() != 0) {
                            boolean zEquals = str.equals(listingVariantOption.getId());
                            Q2(arrayList, new in.swiggy.dls.im.componentkit.models.h(TextStyleV2.CAPTION_NEUTRAL_MEDIUM, lVarZ2, new in.swiggy.dls.im.componentkit.models.b(zEquals ? TextColor.COLOR_PRIMARY : TextColor.TEXT_COLOR_MED_EMPHASIS), zEquals ? dVar : dVar2, listingVariantOption.getValue()), zEquals);
                        }
                    }
                } else if (i3 == 2) {
                    for (ListingVariantOption listingVariantOption2 : listingVariantInfo.getOptions()) {
                        if (StringsKt.u0(listingVariantOption2.getValue()).toString().length() != 0) {
                            boolean zEquals2 = str.equals(listingVariantOption2.getId());
                            Q2(arrayList, new in.swiggy.dls.im.componentkit.models.g(listingVariantOption2.getValue(), T0().f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp), zEquals2 ? dVar : dVar2, lVarZ2), zEquals2);
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    if (arrayList.size() > 1) {
                        this.b2 = true;
                    }
                    return new in.swiggy.dls.im.componentkit.models.j(arrayList, new in.swiggy.dls.im.componentkit.models.h(TextStyleV2.CAPTION_NEUTRAL_MEDIUM, z2(ListingVariantDisplayStyle.DISPLAY_STYLE_WITH_TEXT), new in.swiggy.dls.im.componentkit.models.b(TextColor.TEXT_COLOR_LOW_EMPHASIS), dVar2, "..."), i2, T0().f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp), 48);
                }
            }
        }
        return null;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final boolean K0() {
        return l1();
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.w1
    public in.swiggy.android.dls.addbutton.w K1() {
        return new in.swiggy.android.dls.addbutton.v(in.swiggy.android.dls.addbutton.u.f43985c);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003c  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d5  */
    public in.swiggy.dls.im.componentkit.items.a L2(Variation variation) {
        List<String> attributeTags;
        TextStyleV2 textStyleV2;
        TextStyleV2 textStyleV3;
        DlsFontV2 dlsFontV2B0;
        TextStyleV2 textStyleV2L0;
        List<DefaultTag> defaultTag;
        List<String> labels;
        List<DefaultTag> defaultTag2;
        DefaultTag defaultTag3 = (variation == null || (defaultTag2 = variation.getDefaultTag()) == null) ? null : (DefaultTag) CollectionsKt.firstOrNull(defaultTag2);
        boolean z = true;
        if (variation == null) {
            attributeTags = null;
        } else {
            List<String> aiAttributeTags = variation.getAiAttributeTags();
            if (aiAttributeTags == null || !(!aiAttributeTags.isEmpty())) {
                List<String> attributeTags2 = variation.getAttributeTags();
                if (attributeTags2 == null || !(!attributeTags2.isEmpty())) {
                    attributeTags = null;
                } else {
                    attributeTags = variation.getAttributeTags();
                }
            } else {
                attributeTags = variation.getAiAttributeTags();
            }
        }
        ArrayList arrayList = new ArrayList();
        if (variation != null && (defaultTag = variation.getDefaultTag()) != null) {
            for (DefaultTag defaultTag4 : defaultTag) {
                if (defaultTag4 != null && (labels = defaultTag4.getLabels()) != null) {
                    for (String str : labels) {
                        if (com.google.android.play.core.appupdate.b.v0(str)) {
                            arrayList.add(str);
                        }
                    }
                }
            }
        }
        if (this.h2 == null) {
            if (arrayList.isEmpty() && attributeTags == null) {
                z = false;
            }
            this.h2 = Boolean.valueOf(z);
        }
        if (!Intrinsics.e(this.h2, Boolean.FALSE)) {
            int color = -1;
            if (defaultTag3 != null && !arrayList.isEmpty()) {
                String textStyle = defaultTag3.getTextStyle();
                TextStyleV2 textStyleV4 = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
                textStyleV4.getClass();
                if (textStyle == null || textStyle.length() == 0) {
                    textStyleV3 = textStyleV4;
                } else {
                    try {
                        LabelFont.INSTANCE.getClass();
                        LabelFont labelFontA = LabelFont.Companion.a(textStyle);
                        if (labelFontA == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(labelFontA, null)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) {
                            textStyleV3 = textStyleV4;
                        } else {
                            textStyleV3 = textStyleV2L0;
                        }
                    } catch (IllegalArgumentException unused) {
                    }
                }
                in.swiggy.dls.im.componentkit.items.e eVar = this.A1;
                if (eVar != null) {
                    eVar.f83809g = textStyleV3;
                }
                TextColor textColorC = in.swiggy.android.dlsutils.e.c(defaultTag3.getTextColor(), "text_color_high_emphasis");
                int i2 = in.swiggy.android.widget_instamart_item.d.im_ck_bg_white_rounded_3dp;
                int iN = in.swiggy.android.foodcartcommons.services.c.N(defaultTag3.getBackgroundColor(), -1);
                String icon = defaultTag3.getIcon();
                if (icon == null) {
                    icon = "";
                }
                return new in.swiggy.dls.im.componentkit.items.a(arrayList, textColorC, 0, textStyleV3, i2, iN, icon, 4);
            }
            if (attributeTags != null) {
                in.swiggy.dls.im.componentkit.items.e eVar2 = this.A1;
                if (eVar2 != null) {
                    eVar2.f83809g = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
                }
                List listS0 = CollectionsKt.s0(new in.swiggy.android.feature.address.a(25), attributeTags);
                TextColor textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                in.swiggy.dls.im.componentkit.items.e eVar3 = this.A1;
                if (eVar3 == null || (textStyleV2 = eVar3.f83809g) == null) {
                    textStyleV2 = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
                }
                TextStyleV2 textStyleV5 = textStyleV2;
                int i3 = in.swiggy.android.widget_instamart_item.d.im_ck_bg_white_rounded_3dp;
                try {
                    color = Color.parseColor("#F0F0F5");
                } catch (Exception unused2) {
                }
                return new in.swiggy.dls.im.componentkit.items.a(listS0, textColor, 0, textStyleV5, i3, color, null, 132);
            }
        }
        return null;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.w1
    public final InstamartProduct N1() {
        return this.j2;
    }

    public final int N2(int i2, int i3) {
        return r2() > 410.0f ? T0().f74130h.n(i3) : T0().f74130h.n(i2);
    }

    public final boolean O2(Variation variation) {
        Price price;
        FlashSalePrice flashSalePrice;
        if (variation == null || (price = variation.getPrice()) == null || (flashSalePrice = price.getFlashSalePrice()) == null) {
            return false;
        }
        return this.f74179e.W1(variation.getItemId(), variation.getSpinId(), X0()) <= flashSalePrice.getRedemptionUnits();
    }

    public final void Q2(ArrayList arrayList, in.swiggy.dls.im.componentkit.models.i iVar, boolean z) {
        if (!z || arrayList.isEmpty()) {
            arrayList.add(iVar);
        } else {
            arrayList.add(0, iVar);
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public in.swiggy.android.widget.instamart.item.dependencies.a T0() {
        return this.A0;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d, in.swiggy.android.imCart.listeners.a
    public final boolean X2(InstamartProduct instamartProduct) {
        PrebookInfo prebookInfo;
        instamartProduct.getClass();
        boolean z = this.b2;
        List<Variation> variations = instamartProduct.getVariations();
        if (variations.isEmpty()) {
            return false;
        }
        return (z && this.C0) || variations.size() > 1 || ((prebookInfo = ((Variation) CollectionsKt.U(variations)).getPrebookInfo()) != null && prebookInfo.getShowHalfCard());
    }

    @Override // in.swiggy.android.listingkit.interfaces.t
    public final void a0() {
        ToolTipTargetData toolTipTargetData;
        InstamartProduct instamartProduct = this.j2;
        if (instamartProduct.getInStock() && instamartProduct.isAvailable() && (toolTipTargetData = this.a2) != null) {
            in.swiggy.android.instamart_tooltip_kit.q1 q1Var = (in.swiggy.android.instamart_tooltip_kit.q1) this.C1.getF87262a();
            q1Var.c(toolTipTargetData.a(), toolTipTargetData, new o1(this, 2));
            q1Var.b(true);
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final in.swiggy.dls.im.componentkit.items.a0 a1(Variation variation) {
        if (variation != null) {
            return in.swiggy.android.imCart.utils.a.b(variation, this.r.b, true);
        }
        return null;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.w1
    public final String a2(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        return "";
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.c
    public final int b() {
        if (this.f2 < 0) {
            this.f2 = p2(y2());
        }
        return this.f2;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public in.swiggy.dls.im.componentkit.items.productRating.b d1(Variation variation) {
        String strF;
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
                    eVar.f83811i = TextStyleV2.CAPTION_NEUTRAL_BOLD;
                }
                String itemRating2 = instamartProductRating.getItemRating();
                if (itemRating2 != null && (fG = kotlin.text.w.g(itemRating2)) != null) {
                    fFloatValue2 = fG.floatValue();
                }
                float f2 = fFloatValue2;
                String itemRatingCount = instamartProductRating.getItemRatingCount();
                String strD = (itemRatingCount == null || (strF = in.swiggy.android.commons.utils.p.f(itemRatingCount)) == null) ? null : T0().f74130h.d(in.swiggy.android.widget_instamart_item.g.square_bracket_string_container, strF);
                TextColor textColorC = in.swiggy.android.dlsutils.e.c(instamartProductRating.getBackgroundColor(), "color_positive");
                TextColor textColorC2 = in.swiggy.android.dlsutils.e.c(instamartProductRating.getItemRatingColor(), "text_color_high_emphasis");
                TextColor textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                in.swiggy.dls.im.componentkit.items.productRating.a aVar = new in.swiggy.dls.im.componentkit.items.productRating.a(kotlin.collections.a0.j(String.valueOf(instamartProductRating.getBackgroundColor()), "-1"), GradientDrawable.Orientation.LEFT_RIGHT);
                Integer numValueOf = Integer.valueOf(in.swiggy.dls.im.componentkit.c.im_ck_stars);
                in.swiggy.dls.im.componentkit.items.e eVar2 = this.A1;
                return new in.swiggy.dls.im.componentkit.items.productRating.b(f2, strD, textColorC, textColorC2, textColor, aVar, numValueOf, eVar2 != null ? eVar2.f83811i : null, TextStyleV2.CAPTION_NEUTRAL_MEDIUM, Integer.valueOf(((Number) this.U1.getF87262a()).intValue()), Integer.valueOf(in.swiggy.dls.im.componentkit.b.im_ck_dimen_10dp), 12290);
            }
        }
        return null;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.w1
    public final void e2(List list) {
        list.getClass();
        BucketKey$BucketKeyValue bucketKey$BucketKeyValue = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
        ToolTipClassification toolTipClassification = ToolTipClassification.INSTAMART;
        toolTipClassification.getClass();
        if (Intrinsics.e(in.swiggy.android.instamart_tooltip_kit.u.f54443c.get(toolTipClassification), Boolean.TRUE)) {
            ArrayList arrayList = this.Z1;
            arrayList.clear();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                in.swiggy.dls.im.componentkit.items.tooltip.e eVar = (in.swiggy.dls.im.componentkit.items.tooltip.e) it.next();
                CKToolTipType cKToolTipType = eVar.f84155a;
                BucketKey$BucketKeyValue bucketKey$BucketKeyValue2 = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                if (in.swiggy.android.instamart_tooltip_kit.u.b(cKToolTipType)) {
                    InstamartProduct instamartProduct = this.j2;
                    if (instamartProduct.getInStock()) {
                        ToolTipTargetData toolTipTargetData = new ToolTipTargetData(in.swiggy.android.widget.instamart.grid.di.a.C(cKToolTipType), instamartProduct.getUniqueItemId(), U1(cKToolTipType), ((in.swiggy.android.instamart_tooltip_kit.m) this.c2.getF87262a()).a(cKToolTipType, eVar.b), null, null, T1(cKToolTipType), Z1(), false, 304);
                        toolTipTargetData.e((View) eVar.f84157d.invoke());
                        arrayList.add(toolTipTargetData);
                    }
                }
            }
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue3 = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
            ToolTipTargetData toolTipTargetDataM = in.swiggy.android.instamart_tooltip_kit.u.m(arrayList, T0().f74131i, T0().f74126d);
            if (toolTipTargetDataM != null) {
                WeakReference weakReference = this.y1;
                in.swiggy.android.listingkit.handlers.c cVar = weakReference != null ? (in.swiggy.android.listingkit.handlers.c) weakReference.get() : null;
                if (cVar != null) {
                    cVar.I2(new in.swiggy.android.instamart_tooltip_kit.a(toolTipTargetDataM), this);
                }
            } else {
                toolTipTargetDataM = null;
            }
            this.a2 = toolTipTargetDataM;
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d, in.swiggy.android.imCart.listeners.n
    public final void f(boolean z) {
        this.i2 = true;
        super.f(z);
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.w1, in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final List f1(View view) {
        view.getClass();
        ArrayList arrayList = new ArrayList();
        BaseItemV4Component baseItemV4Component = view instanceof BaseItemV4Component ? (BaseItemV4Component) view : null;
        if (baseItemV4Component == null) {
            return arrayList;
        }
        arrayList.add(new in.swiggy.android.mndutils.model.j(baseItemV4Component.getEntryView(), "IM_PDP_QUICK_OVERLAY_ENTRY_VIEW"));
        return arrayList;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d, in.swiggy.android.widget.instamart.item.kit.interfaces.a
    public final String h() {
        return this.Z.getItem().getUniqueItemId();
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public boolean h1() {
        return this.x1;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.w1, in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public void init() {
        super.init();
        if (!this.d2) {
            ((in.swiggy.android.widget.instamart.item.kit.helpers.d) this.u.get()).d(this.j2, this.H, Integer.valueOf(this.f74183i.f74366c));
            this.d2 = true;
        }
        this.g2 = this.q.b;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public void k1(View view) {
        this.Z.setVariantsWishlistMap(((in.swiggy.android.widget.instamart.item.kit.helpers.d) this.u.get()).a().n);
        super.k1(view);
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final boolean l1() {
        OpenCollectionVariant openCollectionVariant;
        int i2 = p1.b[this.p0.ordinal()];
        if (i2 != 1) {
            openCollectionVariant = i2 != 2 ? OpenCollectionVariant.PATHWAYS : OpenCollectionVariant.SPLIT_CARD;
        } else {
            openCollectionVariant = OpenCollectionVariant.SEARCH;
        }
        return openCollectionVariant == OpenCollectionVariant.SEARCH || openCollectionVariant == OpenCollectionVariant.SPLIT_CARD;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x020e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0219  */
    /* JADX WARN: Code duplicated, block: B:104:0x021e  */
    /* JADX WARN: Code duplicated, block: B:116:0x023f  */
    /* JADX WARN: Code duplicated, block: B:117:0x0242  */
    /* JADX WARN: Code duplicated, block: B:123:0x0253  */
    /* JADX WARN: Code duplicated, block: B:126:0x025b  */
    /* JADX WARN: Code duplicated, block: B:127:0x0262  */
    /* JADX WARN: Code duplicated, block: B:53:0x015f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0164  */
    /* JADX WARN: Code duplicated, block: B:56:0x016b  */
    /* JADX WARN: Code duplicated, block: B:58:0x016f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0176  */
    /* JADX WARN: Code duplicated, block: B:64:0x0187  */
    /* JADX WARN: Code duplicated, block: B:69:0x0196  */
    /* JADX WARN: Code duplicated, block: B:77:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:80:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:81:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:84:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:94:0x01fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x01fd  */
    public in.swiggy.dls.im.componentkit.items.n0 l2() {
        String str;
        int i2;
        int i3;
        in.swiggy.dls.im.componentkit.items.c1 c1Var;
        String shortDescription;
        boolean zIsRxRequired;
        boolean zIsKycRequired;
        boolean zIsAvailable;
        String availabilityMessage;
        String str2;
        boolean z;
        String str3;
        List<OfferHighlights> offerHighlights;
        Price price;
        Offer offer;
        String spinId;
        boolean z2;
        boolean z3;
        String itemId;
        Price price2;
        SalePrice salePrice;
        SlotInfo slotInfo;
        SlotInfo slotInfo2;
        Variation variationR0 = R0();
        c cVar = this.u;
        ((in.swiggy.android.widget.instamart.item.kit.helpers.d) cVar.get()).g(variationR0, null);
        String strF = in.swiggy.android.instamart.utils.b.f(variationR0);
        in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a(T0().f74128f, this.c0, Integer.valueOf(v2()), Integer.valueOf(t2()), false, false, 882);
        in.swiggy.android.commonsui.utils.dls.i iVar = T0().f74129g;
        BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.MODERATE_HIGH;
        int i4 = in.swiggy.dls.im.componentkit.c.im_ck_placeholder_grey;
        BusinessLine businessLine = BusinessLine.Instamart;
        boolean zS2 = s2();
        iVar.getClass();
        bucketKey$BucketKeyValue.getClass();
        businessLine.getClass();
        in.swiggy.android.dls.imageloading.e eVar = new in.swiggy.android.dls.imageloading.e(strF, aVarA, new in.swiggy.android.commonsui.utils.dls.g(iVar, i4, businessLine, true, bucketKey$BucketKeyValue, zS2));
        in.swiggy.dls.im.componentkit.items.a0 a0VarA1 = a1(variationR0);
        int i5 = 0;
        int i6 = 1;
        in.swiggy.dls.im.componentkit.items.a0 a0VarA = a0VarA1 != null ? in.swiggy.dls.im.componentkit.items.a0.a(a0VarA1, false, true, null, 2015) : null;
        boolean zM1 = m1(variationR0);
        in.swiggy.dls.im.componentkit.items.w wVarV0 = V0(variationR0);
        this.A1 = new in.swiggy.dls.im.componentkit.items.e();
        InstamartProduct instamartProduct = this.j2;
        BackgroundGradient imageBackground = instamartProduct.getImageBackground();
        List<String> colors = imageBackground != null ? imageBackground.getColors() : null;
        BackgroundGradient imageBackground2 = instamartProduct.getImageBackground();
        GradientDrawable.Orientation gradientDirection = imageBackground2 != null ? imageBackground2.getGradientDirection() : null;
        List listP1 = P1(variationR0, this.V, this.W);
        List<String> list = colors;
        String brand = instamartProduct.getBrand();
        String displayName = instamartProduct.getDisplayName();
        if (com.google.android.play.core.appupdate.b.v0(displayName)) {
            in.swiggy.dls.im.componentkit.items.e eVar2 = this.A1;
            if (eVar2 != null) {
                eVar2.f83804a = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
            }
            str = displayName;
        } else {
            str = null;
        }
        String strQ2 = q2(variationR0, a0VarA, zM1);
        String strI2 = I2(variationR0, a0VarA, zM1);
        boolean z4 = instamartProduct.isAvailable() && instamartProduct.getInStock();
        ArrayList arrayListL1 = L1();
        int iV2 = v2();
        int iT2 = t2();
        in.swiggy.android.dls.addbutton.g gVarA = in.swiggy.android.dls.addbutton.g.a(Q0(K1()), null, 0, AddItemButtonV2Variant.PRIMARY_STROKE_GRADIENT, 261119);
        OpenCollectionItemV4ViewModel$buildDataModel$1 openCollectionItemV4ViewModel$buildDataModel$1 = new OpenCollectionItemV4ViewModel$buildDataModel$1(1, this, q1.class, "onToolTipTargetsLocked", "onToolTipTargetsLocked(Ljava/util/List;)V", 0);
        in.swiggy.dls.im.componentkit.items.y0 y0VarD2 = D2(variationR0);
        VegClassifier vegClassifier = variationR0 != null ? variationR0.getVegClassifier() : null;
        int i7 = vegClassifier == null ? -1 : p1.f74268c[vegClassifier.ordinal()];
        ThemeType themeType = this.c1;
        int i8 = 2;
        if (i7 == 1) {
            i2 = in.swiggy.android.dls.i.dls_ic_veg_12dp;
            i3 = in.swiggy.dls.im.componentkit.c.veg_classifier_bg;
        } else {
            if (i7 != 2) {
                if (i7 != 3) {
                    c1Var = null;
                } else {
                    i2 = in.swiggy.dls.im.componentkit.c.egg_tag;
                    i3 = in.swiggy.dls.im.componentkit.c.egg_classifier_bg;
                }
                if (variationR0 != null || (shortDescription = variationR0.getShortDescription()) == null) {
                    shortDescription = "";
                }
                String str4 = shortDescription;
                if (variationR0 != null) {
                    zIsRxRequired = variationR0.isRxRequired();
                } else {
                    zIsRxRequired = false;
                }
                if (variationR0 != null) {
                    zIsKycRequired = variationR0.isKycRequired();
                } else {
                    zIsKycRequired = false;
                }
                if (variationR0 != null || (slotInfo2 = variationR0.getSlotInfo()) == null) {
                    zIsAvailable = false;
                } else {
                    zIsAvailable = slotInfo2.isAvailable();
                }
                if (variationR0 != null || (slotInfo = variationR0.getSlotInfo()) == null) {
                    availabilityMessage = null;
                } else {
                    availabilityMessage = slotInfo.getAvailabilityMessage();
                }
                if (availabilityMessage == null && com.google.android.play.core.appupdate.b.v0(availabilityMessage)) {
                    in.swiggy.dls.im.componentkit.items.e eVar3 = this.A1;
                    if (eVar3 != null) {
                        eVar3.f83806d = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
                    }
                    str2 = availabilityMessage;
                } else {
                    str2 = null;
                }
                if (instamartProduct.getVariations().size() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                in.swiggy.dls.im.componentkit.items.productRating.b bVarD1 = d1(variationR0);
                in.swiggy.dls.im.componentkit.items.g0 g0VarW2 = w2(variationR0);
                if (wVarV0 != null) {
                    str3 = wVarV0.f84187g;
                } else {
                    str3 = null;
                }
                String strB2 = B2(variationR0, a0VarA, zM1, str3);
                in.swiggy.dls.im.componentkit.items.a aVarL2 = L2(variationR0);
                boolean zH = ((in.swiggy.android.commons.utils.contextservice.b) T0().b).H();
                in.swiggy.dls.im.componentkit.models.k kVarC = ((in.swiggy.android.widget.instamart.item.kit.helpers.d) cVar.get()).c();
                if (variationR0 != null || (price2 = variationR0.getPrice()) == null || (salePrice = price2.getSalePrice()) == null || (offerHighlights = salePrice.getOfferHighlights()) == null) {
                    if (variationR0 != null || (price = variationR0.getPrice()) == null || (offer = price.getOffer()) == null) {
                        offerHighlights = null;
                    } else {
                        offerHighlights = offer.getOfferHighlights();
                    }
                }
                List listX2 = x2(variationR0, a0VarA, offerHighlights);
                ListingVariantInfo listingVariantInfo = instamartProduct.getListingVariantInfo();
                if (variationR0 != null) {
                    spinId = variationR0.getSpinId();
                } else {
                    spinId = null;
                }
                in.swiggy.dls.im.componentkit.models.j jVarJ2 = J2(listingVariantInfo, spinId, (variationR0 == null && variationR0.isRxRequired()) || (variationR0 != null && variationR0.isKycRequired()));
                String strU2 = u2(variationR0);
                if (themeType == ThemeType.THEME_TYPE_DARK) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                in.swiggy.dls.im.componentkit.items.k1 k1VarI1 = i1();
                if (variationR0 == null && variationR0.isSwitchItem()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                in.swiggy.dls.im.componentkit.items.a1 a1VarE2 = E2(variationR0);
                if (variationR0 != null) {
                    itemId = variationR0.getItemId();
                } else {
                    itemId = null;
                }
                return new in.swiggy.dls.im.componentkit.items.n0(eVar, null, list, gradientDirection, listP1, brand, null, str, null, null, strQ2, strI2, z4, arrayListL1, iV2, iT2, 1.0f, gVarA, new o1(this, i5), null, openCollectionItemV4ViewModel$buildDataModel$1, new o1(this, i6), y0VarD2, true, new n1(this, i8), str4, z, null, null, zIsRxRequired, zIsKycRequired, null, zIsAvailable, str2, aVarL2, a0VarA, zM1, this.O, zH, bVarD1, kVarC, null, listX2, g0VarW2, false, strB2, c1Var, jVarJ2, strU2, z2, wVarV0, k1VarI1, z3, a1VarE2, itemId, 1880621634, -1923529550, 0);
            }
            i2 = in.swiggy.android.dls.i.dls_ic_non_veg_12dp;
            i3 = in.swiggy.dls.im.componentkit.c.veg_classifier_bg;
        }
        c1Var = new in.swiggy.dls.im.componentkit.items.c1(i2, i3, themeType == ThemeType.THEME_TYPE_DARK ? -16777216 : -1, vegClassifier.name());
        if (variationR0 != null) {
            shortDescription = "";
        } else {
            shortDescription = "";
        }
        String str5 = shortDescription;
        if (variationR0 != null) {
            zIsRxRequired = variationR0.isRxRequired();
        } else {
            zIsRxRequired = false;
        }
        if (variationR0 != null) {
            zIsKycRequired = variationR0.isKycRequired();
        } else {
            zIsKycRequired = false;
        }
        if (variationR0 != null) {
            zIsAvailable = false;
        } else {
            zIsAvailable = false;
        }
        if (variationR0 != null) {
            availabilityMessage = null;
        } else {
            availabilityMessage = null;
        }
        if (availabilityMessage == null) {
            str2 = null;
        } else {
            str2 = null;
        }
        if (instamartProduct.getVariations().size() > 1) {
            z = true;
        } else {
            z = false;
        }
        in.swiggy.dls.im.componentkit.items.productRating.b bVarD2 = d1(variationR0);
        in.swiggy.dls.im.componentkit.items.g0 g0VarW3 = w2(variationR0);
        if (wVarV0 != null) {
            str3 = wVarV0.f84187g;
        } else {
            str3 = null;
        }
        String strB3 = B2(variationR0, a0VarA, zM1, str3);
        in.swiggy.dls.im.componentkit.items.a aVarL3 = L2(variationR0);
        boolean zH2 = ((in.swiggy.android.commons.utils.contextservice.b) T0().b).H();
        in.swiggy.dls.im.componentkit.models.k kVarC2 = ((in.swiggy.android.widget.instamart.item.kit.helpers.d) cVar.get()).c();
        if (variationR0 != null) {
            if (variationR0 != null) {
                offerHighlights = null;
            } else {
                offerHighlights = null;
            }
        } else if (variationR0 != null) {
            offerHighlights = null;
        } else {
            offerHighlights = null;
        }
        List listX3 = x2(variationR0, a0VarA, offerHighlights);
        ListingVariantInfo listingVariantInfo2 = instamartProduct.getListingVariantInfo();
        if (variationR0 != null) {
            spinId = variationR0.getSpinId();
        } else {
            spinId = null;
        }
        in.swiggy.dls.im.componentkit.models.j jVarJ3 = J2(listingVariantInfo2, spinId, (variationR0 == null && variationR0.isRxRequired()) || (variationR0 != null && variationR0.isKycRequired()));
        String strU3 = u2(variationR0);
        if (themeType == ThemeType.THEME_TYPE_DARK) {
            z2 = true;
        } else {
            z2 = false;
        }
        in.swiggy.dls.im.componentkit.items.k1 k1VarI2 = i1();
        if (variationR0 == null) {
            z3 = false;
        } else {
            z3 = false;
        }
        in.swiggy.dls.im.componentkit.items.a1 a1VarE3 = E2(variationR0);
        if (variationR0 != null) {
            itemId = variationR0.getItemId();
        } else {
            itemId = null;
        }
        return new in.swiggy.dls.im.componentkit.items.n0(eVar, null, list, gradientDirection, listP1, brand, null, str, null, null, strQ2, strI2, z4, arrayListL1, iV2, iT2, 1.0f, gVarA, new o1(this, i5), null, openCollectionItemV4ViewModel$buildDataModel$1, new o1(this, i6), y0VarD2, true, new n1(this, i8), str5, z, null, null, zIsRxRequired, zIsKycRequired, null, zIsAvailable, str2, aVarL3, a0VarA, zM1, this.O, zH2, bVarD2, kVarC2, null, listX3, g0VarW3, false, strB3, c1Var, jVarJ3, strU3, z2, wVarV0, k1VarI2, z3, a1VarE3, itemId, 1880621634, -1923529550, 0);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x023a  */
    /* JADX WARN: Code duplicated, block: B:106:0x0243  */
    /* JADX WARN: Code duplicated, block: B:108:0x0247  */
    /* JADX WARN: Code duplicated, block: B:109:0x0250  */
    /* JADX WARN: Code duplicated, block: B:115:0x0262  */
    /* JADX WARN: Code duplicated, block: B:125:0x0281  */
    /* JADX WARN: Code duplicated, block: B:128:0x028f  */
    /* JADX WARN: Code duplicated, block: B:129:0x0292  */
    /* JADX WARN: Code duplicated, block: B:132:0x0297  */
    /* JADX WARN: Code duplicated, block: B:134:0x029a  */
    /* JADX WARN: Code duplicated, block: B:135:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:181:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:62:0x018f  */
    /* JADX WARN: Code duplicated, block: B:63:0x019e  */
    public int p2(in.swiggy.dls.im.componentkit.items.n0 n0Var) {
        in.swiggy.dls.im.componentkit.items.e eVar;
        int iN2;
        int iN;
        TextStyleV2 textStyleV2;
        int lineCount;
        int iN3;
        in.swiggy.dls.im.componentkit.items.b1 b1Var;
        int iN4;
        int iN5;
        int iMax;
        in.swiggy.dls.im.componentkit.items.b1 b1Var2;
        Position position;
        String str;
        int i2;
        int iMax2;
        List list;
        int lineCount2;
        int iN6;
        n0Var.getClass();
        Function0 function0 = n0Var.y;
        in.swiggy.dls.im.componentkit.items.a aVar = n0Var.L;
        boolean z = n0Var.m0;
        int iN7 = 0;
        if (function0 == null || (eVar = (in.swiggy.dls.im.componentkit.items.e) function0.invoke()) == null) {
            return 0;
        }
        int iN8 = T0().f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_6dp) + t2();
        if (eVar.f83806d != null) {
            iN8 += N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp);
        }
        int iMax3 = Math.max(eVar.f83811i != null ? T0().f74130h.n(((Number) this.U1.getF87262a()).intValue()) : 0, eVar.f83810h != null ? N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp) : 0);
        int iN9 = iN8 + iMax3;
        if (eVar.f83806d != null && iMax3 > 0) {
            iN9 += T0().f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp);
        }
        TextStyleV2 textStyleV3 = eVar.f83804a;
        if (textStyleV3 != null) {
            float fS = r2() > 410.0f ? T0().f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_14dp) : T0().f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp);
            String str2 = n0Var.f83918h;
            int iV2 = v2();
            Typeface typefaceA = ((in.swiggy.android.commonsui.view.fonts.d) T0().f74127e.get()).a(Font.DLSGilroyMedium);
            float fK = T0().f74130h.k(textStyleV3);
            typefaceA.getClass();
            if (iV2 <= 0) {
                lineCount2 = 1;
            } else {
                TextPaint textPaint = new TextPaint();
                textPaint.setAntiAlias(true);
                textPaint.setTextSize(fS);
                textPaint.setTypeface(typefaceA);
                textPaint.setLetterSpacing(fK);
                lineCount2 = new StaticLayout(str2, textPaint, iV2, Layout.Alignment.ALIGN_NORMAL, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false).getLineCount();
            }
            int iMin = Math.min(3, lineCount2);
            if (iMin == 1) {
                iN6 = N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_17dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_18dp);
            } else if (iMin != 2) {
                iN6 = iMin != 3 ? 0 : N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_49dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_52dp);
            } else {
                iN6 = N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_33dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_35dp);
            }
            iN9 = iN9 + iN6 + T0().f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp);
        }
        if (eVar.f83809g != null) {
            int iN10 = N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp);
            if (!z || aVar == null || (list = aVar.f83743a) == null || !(!list.isEmpty())) {
                if (aVar == null || !aVar.f83747f) {
                    i2 = iN9 + iN10;
                } else {
                    if (r2() <= 410.0f) {
                        iN9 += T0().f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp) * 2;
                    }
                    iMax2 = Math.max(iN10 + (T0().f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp) * 2), T0().f74130h.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_18dp));
                }
                if (eVar.f83804a != null) {
                    iN9 = T0().f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp) + i2;
                } else {
                    iN9 = i2;
                }
            } else {
                iMax2 = T0().f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_19dp);
            }
            i2 = iMax2 + iN9;
            if (eVar.f83804a != null) {
                iN9 = T0().f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp) + i2;
            } else {
                iN9 = i2;
            }
        }
        if (n0Var.E || n0Var.F || n0Var.e0 != null) {
            iN9 += T0().f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_23dp);
        }
        if (eVar.f83812j != null || eVar.b != null || eVar.f83805c != null || eVar.f83813k != null || eVar.f83808f != null || eVar.f83807e != null) {
            iN9 += T0().f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_6dp);
        }
        if (eVar.f83812j != null) {
            iN9 += N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_14dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_15dp);
        }
        List<Variation> variations = this.j2.getVariations();
        if ((variations instanceof Collection) && variations.isEmpty()) {
            if (n0Var.N != null) {
                iN2 = N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_33dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_31dp);
            } else {
                if (eVar.b != null) {
                    iN3 = N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_17dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_18dp);
                } else {
                    iN3 = 0;
                }
                b1Var = eVar.f83805c;
                if (b1Var != null) {
                    iN4 = 0;
                } else {
                    iN4 = 0;
                }
                if (z) {
                    iN5 = 0;
                } else {
                    iN5 = 0;
                }
                iMax = Math.max(Math.max(iN3, iN4), iN5);
                iN9 += iMax;
                b1Var2 = eVar.f83805c;
                if (b1Var2 != null) {
                    position = b1Var2.f83765c;
                } else {
                    position = null;
                }
                if (position == Position.BOTTOM) {
                    iN9 += iN4;
                }
                if (iMax > 0) {
                    iN2 = T0().f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp);
                } else {
                    iN = iN9;
                }
            }
            iN = iN2 + iN9;
        } else {
            Iterator<T> it = variations.iterator();
            while (true) {
                if (it.hasNext()) {
                    SalePrice salePrice = ((Variation) it.next()).getPrice().getSalePrice();
                    if (salePrice != null && salePrice.getPriceType() == SalePriceType.SALE_PRICE_TYPE_ITEM_PASS && salePrice.getOfferPrice() > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                        int i3 = in.swiggy.dls.im.componentkit.b.im_ck_dimen_39dp;
                        iN2 = N2(i3, i3);
                    }
                } else if (n0Var.N != null) {
                    iN2 = N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_33dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_31dp);
                } else {
                    if (eVar.b != null) {
                        iN3 = N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_17dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_18dp);
                    } else {
                        iN3 = 0;
                    }
                    b1Var = eVar.f83805c;
                    if (b1Var != null || b1Var.f83764a == null) {
                        iN4 = 0;
                    } else {
                        iN4 = N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp);
                    }
                    if (z || eVar.b == null || (str = n0Var.f83922l) == null || StringsKt.T(str)) {
                        iN5 = 0;
                    } else {
                        iN5 = T0().f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_22dp);
                    }
                    iMax = Math.max(Math.max(iN3, iN4), iN5);
                    iN9 += iMax;
                    b1Var2 = eVar.f83805c;
                    if (b1Var2 != null) {
                        position = b1Var2.f83765c;
                    } else {
                        position = null;
                    }
                    if (position == Position.BOTTOM) {
                        iN9 += iN4;
                    }
                    if (iMax > 0) {
                        iN2 = T0().f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp);
                    } else {
                        iN = iN9;
                    }
                }
                iN = iN2 + iN9;
            }
        }
        in.swiggy.dls.im.componentkit.items.b1 b1Var3 = eVar.f83813k;
        if (b1Var3 != null && b1Var3.f83764a != null) {
            iN += N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_14dp);
        }
        if (n0Var.l0 != null) {
            iN = N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp) + T0().f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_6dp) + iN + (T0().f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp) * 2);
        }
        in.swiggy.dls.im.componentkit.items.e eVar2 = this.A1;
        if (eVar2 != null && eVar2.f83807e != null) {
            iN += N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp);
        }
        in.swiggy.dls.im.componentkit.items.e eVar3 = this.A1;
        if (eVar3 != null && (textStyleV2 = eVar3.f83808f) != null) {
            float fS2 = r2() > 410.0f ? T0().f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_11dp) : T0().f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_10dp);
            in.swiggy.dls.im.componentkit.items.g0 g0Var = n0Var.X;
            String str3 = g0Var != null ? g0Var.f83828a : null;
            int iV3 = v2() - T0().f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_10dp);
            Typeface typefaceA2 = ((in.swiggy.android.commonsui.view.fonts.d) T0().f74127e.get()).a(Font.DLSGilroyBold);
            float fK2 = T0().f74130h.k(textStyleV2);
            typefaceA2.getClass();
            if (iV3 <= 0) {
                lineCount = 1;
            } else {
                TextPaint textPaint2 = new TextPaint();
                textPaint2.setAntiAlias(true);
                textPaint2.setTextSize(fS2);
                textPaint2.setTypeface(typefaceA2);
                textPaint2.setLetterSpacing(fK2);
                lineCount = new StaticLayout(str3, textPaint2, iV3, Layout.Alignment.ALIGN_NORMAL, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false).getLineCount();
            }
            int iMin2 = Math.min(2, lineCount);
            if (iMin2 == 1) {
                iN7 = N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp);
            } else if (iMin2 == 2) {
                iN7 = N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_24dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_25dp);
            }
            iN += iN7;
        }
        in.swiggy.dls.im.componentkit.items.e eVar4 = this.A1;
        if ((eVar4 != null ? eVar4.f83808f : null) != null) {
            iN += T0().f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_1dp);
        } else {
            if ((eVar4 != null ? eVar4.f83807e : null) != null) {
                iN += T0().f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_1dp);
            }
        }
        in.swiggy.dls.im.componentkit.items.e eVar5 = this.A1;
        return (eVar5 != null ? eVar5.f83815m : null) != null ? N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_16dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_17dp) + iN : iN;
    }

    public String q2(Variation variation, in.swiggy.dls.im.componentkit.items.a0 a0Var, boolean z) {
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
                textStyleV2 = TextStyleV2.BODY2_NEUTRAL_BOLD;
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

    public final float r2() {
        return ((Number) this.V1.getF87262a()).floatValue();
    }

    public boolean s2() {
        return false;
    }

    public int t2() {
        return ((Number) this.W1.getF87262a()).intValue();
    }

    public final String u2(Variation variation) {
        String quantityLeftText = variation != null ? variation.getQuantityLeftText() : null;
        if (quantityLeftText == null || StringsKt.T(quantityLeftText)) {
            in.swiggy.dls.im.componentkit.items.e eVar = this.A1;
            if (eVar != null) {
                eVar.f83815m = null;
            }
        } else {
            in.swiggy.dls.im.componentkit.items.e eVar2 = this.A1;
            if (eVar2 != null) {
                eVar2.f83815m = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
                return quantityLeftText;
            }
        }
        return quantityLeftText;
    }

    public int v2() {
        return ((Number) this.T1.getF87262a()).intValue();
    }

    public in.swiggy.dls.im.componentkit.items.g0 w2(Variation variation) {
        List<OfferCallout> offerCallout;
        OfferCallout offerCallout2;
        in.swiggy.dls.im.componentkit.items.e eVar;
        in.swiggy.dls.im.componentkit.items.e eVar2;
        if (variation == null || (offerCallout = variation.getOfferCallout()) == null || (offerCallout2 = (OfferCallout) CollectionsKt.firstOrNull(offerCallout)) == null) {
            return null;
        }
        String subText = offerCallout2.getSubText();
        if (com.google.android.play.core.appupdate.b.v0(subText != null ? StringsKt.w0(subText).toString() : null) && (eVar2 = this.A1) != null) {
            eVar2.f83807e = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
        }
        if (com.google.android.play.core.appupdate.b.v0(StringsKt.w0(offerCallout2.getText()).toString()) && (eVar = this.A1) != null) {
            eVar.f83808f = TextStyleV2.CAPTION_NEUTRAL_BOLD;
        }
        String text = offerCallout2.getText();
        String subText2 = offerCallout2.getSubText();
        TextColor textColorR1 = w1.R1(offerCallout2.getTextColor());
        in.swiggy.dls.im.componentkit.items.e eVar3 = this.A1;
        TextStyleV2 textStyleV2 = eVar3 != null ? eVar3.f83808f : null;
        TextColor textColorR2 = w1.R1(offerCallout2.getSubTextColor());
        in.swiggy.dls.im.componentkit.items.e eVar4 = this.A1;
        TextStyleV2 textStyleV3 = eVar4 != null ? eVar4.f83807e : null;
        Cta cta = offerCallout2.getCta();
        return new in.swiggy.dls.im.componentkit.items.g0(text, subText2, textColorR1, textStyleV2, textColorR2, textStyleV3, cta != null ? cta.getLink() : null, new in.swiggy.android.widget.animated.carousel.compose.factory.a(11, this, offerCallout2), 32512);
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.interfaces.a
    public final in.swiggy.android.widget.instamart.item.kit.interfaces.c x0() {
        return this.p1;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0064  */
    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public void x1(in.swiggy.android.imCart.operations.i iVar) {
        OfferCallout offerCalloutN2;
        String overlayImageText;
        int i2;
        in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar;
        iVar.getClass();
        boolean z = iVar instanceof in.swiggy.android.imCart.operations.f;
        ObservableField observableField = this.g1;
        String offerId = null;
        if (!z) {
            if (!(iVar instanceof in.swiggy.android.imCart.operations.e)) {
                if (iVar instanceof in.swiggy.android.imCart.operations.d) {
                    in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar2 = this.p1;
                    if (cVar2 != null) {
                        cVar2.a();
                    }
                    this.p1 = null;
                    observableField.f(null);
                    if (((in.swiggy.android.imCart.operations.d) iVar).f52416a) {
                        T0().x.b(null, iVar);
                        return;
                    }
                    return;
                }
                return;
            }
            in.swiggy.android.imCart.operations.e eVar = (in.swiggy.android.imCart.operations.e) iVar;
            if (q1(eVar.f52417a, eVar.f52420e)) {
                in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar3 = this.p1;
                if (cVar3 != null) {
                    cVar3.a();
                }
                this.p1 = null;
                observableField.f(null);
                in.swiggy.android.imCart.u uVar = T0().x;
                Variation variationR0 = R0();
                if (variationR0 != null && (offerCalloutN2 = n2(variationR0)) != null) {
                    offerId = offerCalloutN2.getOfferId();
                }
                uVar.b(offerId, iVar);
                return;
            }
            return;
        }
        in.swiggy.android.imCart.operations.f fVar = (in.swiggy.android.imCart.operations.f) iVar;
        String str = fVar.f52426g;
        in.swiggy.android.imCart.data.l lVar = fVar.b;
        String str2 = fVar.f52421a;
        boolean z2 = fVar.f52428i;
        boolean zQ1 = q1(str2, str);
        int i3 = 1;
        if (!zQ1) {
            boolean zIsSwitchItem = lVar.f52274c.isSwitchItem();
            overlayImageText = this.Z.getItem().getOverlayImageText();
            if (zQ1 && zIsSwitchItem && !StringsKt.T(overlayImageText) && (fVar.f52427h || z2)) {
                i2 = in.swiggy.android.imCart.customisation.b.b.get();
                if (z2) {
                    i2++;
                }
                in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar4 = new in.swiggy.android.widget.instamart.item.kit.interfaces.c();
                this.p1 = cVar4;
                observableField.f(new in.swiggy.android.commons.utils.l(new in.swiggy.android.widget.instamart.item.component.x0(overlayImageText, i2, cVar4)));
            }
        } else if (!lVar.f52274c.isSwitchItem() || (cVar = this.p1) == null || !cVar.c()) {
            in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar5 = this.p1;
            if (cVar5 != null) {
                cVar5.a();
            }
            this.p1 = null;
            observableField.f(null);
            boolean zIsSwitchItem2 = lVar.f52274c.isSwitchItem();
            overlayImageText = this.Z.getItem().getOverlayImageText();
            if (zQ1) {
                i2 = in.swiggy.android.imCart.customisation.b.b.get();
                if (z2) {
                    i2++;
                }
                in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar6 = new in.swiggy.android.widget.instamart.item.kit.interfaces.c();
                this.p1 = cVar6;
                observableField.f(new in.swiggy.android.commons.utils.l(new in.swiggy.android.widget.instamart.item.component.x0(overlayImageText, i2, cVar6)));
            }
        }
        if (!lVar.f52275d && q1(str2, str)) {
            if (X2(this.j2)) {
                T0().x.f(null);
                return;
            }
            Variation variationR1 = R0();
            if (variationR1 == null) {
                return;
            }
            T0().x.e(variationR1.getSpinId(), n2(variationR1), new s(this, i3));
        }
    }

    public List x2(Variation variation, in.swiggy.dls.im.componentkit.items.a0 a0Var, List list) {
        ArrayList arrayList;
        String listingDescription;
        Price price;
        FlashSalePrice flashSalePrice;
        List list2 = a0Var != null ? a0Var.f83758j : null;
        int i2 = 8;
        if (list != null) {
            List<OfferHighlights> list3 = list;
            arrayList = new ArrayList(kotlin.collections.b0.q(list3, 10));
            for (OfferHighlights offerHighlights : list3) {
                in.swiggy.dls.im.componentkit.items.e eVar = this.A1;
                if (eVar != null) {
                    eVar.f83812j = TextStyleV2.OVERLINE_NEUTRAL_BOLD;
                }
                String text = offerHighlights.getText();
                TextColor textColorC = in.swiggy.android.dlsutils.e.c(offerHighlights.getTextColor(), "text_color_high_emphasis");
                in.swiggy.dls.im.componentkit.items.e eVar2 = this.A1;
                arrayList.add(new in.swiggy.dls.im.componentkit.items.o(i2, textColorC, eVar2 != null ? eVar2.f83812j : null, text));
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
                eVar3.f83812j = TextStyleV2.OVERLINE_NEUTRAL_BOLD;
            }
            return list2;
        }
        in.swiggy.dls.im.componentkit.items.e eVar4 = this.A1;
        if (eVar4 != null) {
            eVar4.f83812j = TextStyleV2.OVERLINE_NEUTRAL_BOLD;
        }
        if (variation == null || (price = variation.getPrice()) == null || (flashSalePrice = price.getFlashSalePrice()) == null || (listingDescription = flashSalePrice.getListingDescription()) == null) {
            listingDescription = "";
        }
        TextColor textColor = TextColor.SPECIAL_PRIMARY;
        in.swiggy.dls.im.componentkit.items.e eVar5 = this.A1;
        return kotlin.collections.z.c(new in.swiggy.dls.im.componentkit.items.o(i2, textColor, eVar5 != null ? eVar5.f83812j : null, listingDescription));
    }

    public final in.swiggy.dls.im.componentkit.items.n0 y2() {
        in.swiggy.dls.im.componentkit.items.n0 n0Var = this.e2;
        if (n0Var != null) {
            return n0Var;
        }
        in.swiggy.dls.im.componentkit.items.n0 n0VarL2 = l2();
        this.e2 = n0VarL2;
        return n0VarL2;
    }

    @Override // in.swiggy.android.listingkit.interfaces.t
    public final void z0() {
        Function1 function1;
        if (this.a2 != null) {
            ((in.swiggy.android.instamart_tooltip_kit.q1) this.C1.getF87262a()).b(false);
            if (!in.swiggy.android.instamart_tooltip_kit.u.f54445e || (function1 = this.P) == null) {
                return;
            }
            function1.invoke(in.swiggy.android.widget.instamart.item.kit.d.f74369a);
        }
    }

    public in.swiggy.dls.common_component_kit.model.l z2(ListingVariantDisplayStyle listingVariantDisplayStyle) {
        int i2 = listingVariantDisplayStyle == null ? -1 : p1.f74267a[listingVariantDisplayStyle.ordinal()];
        if (i2 != 1) {
            return i2 != 2 ? new in.swiggy.dls.common_component_kit.model.l(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 15) : new in.swiggy.dls.common_component_kit.model.l(T0().f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp), T0().f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp), T0().f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp), T0().f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp));
        }
        return new in.swiggy.dls.common_component_kit.model.l(T0().f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp), T0().f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_3_5dp), T0().f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_4dp), T0().f74130h.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_3_5dp));
    }

    public /* synthetic */ q1(IMProductWithAnalytics iMProductWithAnalytics, AnalyticsData analyticsData, Function2 function2, kotlin.jvm.functions.d dVar, Function1 function1, in.swiggy.android.imCart.listeners.k kVar, int i2, int i3, in.swiggy.android.analytics.interfaces.a aVar, String str, Map map, BusinessLine businessLine, in.swiggy.android.widget.instamart.item.kit.b bVar, Function0 function0, in.swiggy.android.widget.instamart.item.kit.model.a aVar2, in.swiggy.android.commonsui.exoplayerpool.c cVar, WidgetVariant widgetVariant, in.swiggy.android.imCart.g0 g0Var, in.swiggy.android.listingkit.interfaces.k kVar2, in.swiggy.android.listingkit.handlers.c cVar2, Function1 function3, ObservableInt observableInt, in.swiggy.android.widget.instamart.item.dependencies.a aVar3, boolean z, boolean z2, boolean z3) {
        this(iMProductWithAnalytics, analyticsData, function2, dVar, function1, kVar, i2, i3, aVar, str, map, businessLine, bVar, function0, aVar2, cVar, widgetVariant, g0Var, kVar2, cVar2, function3, observableInt, aVar3, false, z, false, z2, z3, ThemeType.THEME_TYPE_LIGHT, false);
    }
}
