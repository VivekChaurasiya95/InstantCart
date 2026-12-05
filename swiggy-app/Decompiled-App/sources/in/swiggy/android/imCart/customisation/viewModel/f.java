package in.swiggy.android.imCart.customisation.viewModel;

import android.text.SpannableString;
import android.text.style.StrikethroughSpan;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.imCart.k0;
import in.swiggy.android.imCart.listeners.n;
import in.swiggy.android.imCart.quantity.ItemType;
import in.swiggy.android.instamart_base.product.Badge;
import in.swiggy.android.instamart_base.product.FlashSalePrice;
import in.swiggy.android.instamart_base.product.MaxSaverPrice;
import in.swiggy.android.instamart_base.product.SalePrice;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.dls.im.componentkit.items.a0;
import in.swiggy.dls.im.componentkit.items.o0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.u0;
import kotlin.jvm.functions.Function1;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends e implements n {
    public final boolean A0;
    public final Variation V;
    public final List W;
    public final boolean X;
    public final boolean Y;
    public final boolean Z;
    public final ObservableField c0;
    public final ObservableField p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(String str, Variation variation, String str2, in.swiggy.android.commonsui.utils.dls.a aVar, k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.imCart.listeners.k kVar2, int i2, in.swiggy.android.analytics.interfaces.a aVar2, String str3, int i3, AnalyticsData analyticsData, boolean z, List list, Boolean bool, String str4, Badge badge, ArrayList arrayList, HashMap map, String str5, boolean z2, Function1 function1, boolean z3, boolean z4, String str6, boolean z5) {
        SalePrice salePrice;
        int offerPrice;
        super(str, variation, str2, aVar, kVar, kVar2, i2, aVar2, str3, i3, analyticsData, z, list, bool, str4, badge, arrayList, map, str5, function1, z3, str6, z5);
        str.getClass();
        variation.getClass();
        str2.getClass();
        aVar.getClass();
        kVar.getClass();
        cVar.getClass();
        kVar2.getClass();
        aVar2.getClass();
        list.getClass();
        this.V = variation;
        this.W = list;
        this.X = z2;
        this.Y = z3;
        this.Z = z3 && !z4;
        o0 o0Var = null;
        a0 a0VarB = z3 ? null : in.swiggy.android.imCart.utils.a.b(variation, this.v.b, false);
        this.c0 = new ObservableField(a0VarB);
        if (!z3 && a0VarB == null && (salePrice = variation.getPrice().getSalePrice()) != null && (offerPrice = (int) salePrice.getOfferPrice()) < ((int) variation.getPrice().getDiscounted())) {
            o0Var = new o0(Integer.valueOf(offerPrice), variation.getInStock(), 2);
        }
        this.p0 = new ObservableField(o0Var);
        this.A0 = ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d() < kVar.n(k0.smaller_device_width_variation);
    }

    @Override // in.swiggy.android.imCart.listeners.n
    public final void f(boolean z) {
        String strM;
        if (this.Y) {
            return;
        }
        Variation variation = this.V;
        FlashSalePrice flashSalePrice = variation.getPrice().getFlashSalePrice();
        ObservableBoolean observableBoolean = this.v;
        if (flashSalePrice == null) {
            observableBoolean.f(z);
        }
        ObservableField observableField = this.c0;
        a0 a0Var = (a0) observableField.b;
        observableField.f(a0Var != null ? a0.a(a0Var, z, false, null, 2039) : null);
        this.L.f(i());
        boolean z2 = observableBoolean.b;
        ObservableField observableField2 = this.x;
        ObservableField observableField3 = this.H;
        ObservableField observableField4 = this.G;
        ObservableField observableField5 = this.F;
        if (!z2 || variation.getPrice().getMaxSaverPrice() == null) {
            String str = (String) observableField5.b;
            observableField4.f(str != null ? SpannableString.valueOf(str) : null);
            observableField3.f(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
            String strG = g();
            strG.getClass();
            kotlin.text.n nVarB = new Regex("(\\d+)%\\s*(.*)").b(strG);
            if (nVarB != null) {
                strG = w.m((String) ((u0) nVarB.a()).get(1), "%\n", (String) ((u0) nVarB.a()).get(2));
            }
            observableField2.f(strG);
            return;
        }
        String str2 = (String) observableField5.b;
        SpannableString spannableStringValueOf = str2 != null ? SpannableString.valueOf(str2) : null;
        if (spannableStringValueOf != null) {
            StrikethroughSpan strikethroughSpan = new StrikethroughSpan();
            String str3 = (String) observableField5.b;
            spannableStringValueOf.setSpan(strikethroughSpan, 0, str3 != null ? str3.length() : 0, 18);
        }
        observableField4.f(spannableStringValueOf);
        observableField3.f(TextColor.TEXT_COLOR_LOW_EMPHASIS);
        a0 a0Var2 = (a0) observableField.b;
        if (a0Var2 == null || (strM = a0Var2.f83751c) == null) {
            return;
        }
        kotlin.text.n nVarB2 = new Regex("(\\d+)%\\s*(.*)").b(strM);
        if (nVarB2 != null) {
            strM = w.m((String) ((u0) nVarB2.a()).get(1), "%\n", (String) ((u0) nVarB2.a()).get(2));
        }
        observableField2.f(strM);
    }

    @Override // in.swiggy.android.imCart.customisation.viewModel.e
    public final String i() {
        String unitLevelPrice;
        String pricePerUnit;
        Variation variation = this.b;
        MaxSaverPrice maxSaverPrice = variation.getPrice().getMaxSaverPrice();
        String str = null;
        ObservableBoolean observableBoolean = this.K;
        if (maxSaverPrice != null && this.v.b && !this.Y) {
            MaxSaverPrice maxSaverPrice2 = variation.getPrice().getMaxSaverPrice();
            boolean z = (maxSaverPrice2 == null || (pricePerUnit = maxSaverPrice2.getPricePerUnit()) == null || !(StringsKt.T(pricePerUnit) ^ true)) ? false : true;
            observableBoolean.f(z);
            if (!z) {
                return "";
            }
            MaxSaverPrice maxSaverPrice3 = this.V.getPrice().getMaxSaverPrice();
            return w.k("₹", maxSaverPrice3 != null ? maxSaverPrice3.getPricePerUnit() : null);
        }
        SalePrice salePrice = variation.getPrice().getSalePrice();
        if (salePrice != null && (unitLevelPrice = salePrice.getUnitLevelPrice()) != null && !StringsKt.T(unitLevelPrice)) {
            str = unitLevelPrice;
        }
        if (salePrice != null && ((int) salePrice.getOfferPrice()) < ((int) variation.getPrice().getDiscounted()) && str != null && !StringsKt.T(str)) {
            observableBoolean.f(true);
            return "₹".concat(str);
        }
        FlashSalePrice flashSalePrice = variation.getPrice().getFlashSalePrice();
        if (flashSalePrice == null) {
            return b();
        }
        ItemType itemType = ItemType.SPIN_COLLECTION_ITEM;
        in.swiggy.android.imCart.listeners.k kVar = this.f52194e;
        kVar.getClass();
        itemType.getClass();
        FlashSalePrice flashSalePrice2 = variation.getPrice().getFlashSalePrice();
        if (flashSalePrice2 != null && kVar.W1(variation.getItemId(), variation.getSpinId(), itemType) <= flashSalePrice2.getRedemptionUnits()) {
            return b();
        }
        boolean zT = StringsKt.T(flashSalePrice.getNonFlashSaleUnitLevelPrice());
        observableBoolean.f(!zT);
        return !zT ? w.k("₹", flashSalePrice.getNonFlashSaleUnitLevelPrice()) : flashSalePrice.getNonFlashSaleUnitLevelPrice();
    }
}
