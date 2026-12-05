package in.swiggy.android.dish.customisation.viewmodels;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableDouble;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.dish.customisation.fragments.V2CustomizationHalfFragment;
import in.swiggy.android.dish.customisation.fragments.V2ProgressiveCustomizationFragment;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Addon;
import in.swiggy.android.tejas.commons.oldapi.models.menu.AddonGroup;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.VariantGroup;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variation;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.SocialMarkerType;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class s extends p {
    public final ObservableField A0;
    public final in.swiggy.android.dash.timeline.list.viewModel.a A1;
    public final ObservableBoolean C0;
    public final ObservableBoolean C1;
    public final Lazy T1;
    public final ObservableField U1;
    public final ObservableField V1;
    public final Lazy W1;
    public final ObservableField X1;
    public in.swiggy.android.commons.utils.a Y;
    public in.swiggy.android.customisationsheets.utils.b Y1;
    public ThemeType Z;
    public final Lazy Z1;
    public final Lazy a2;
    public final ObservableBoolean b2;
    public Bundle c0;
    public final ObservableBoolean c1;
    public final Lazy c2;
    public final Lazy d2;
    public final ObservableBoolean e1;
    public final Lazy e2;
    public final Lazy f2;
    public final ObservableField g1;
    public final Lazy g2;
    public final ObservableField p0;
    public final ObservableField p1;
    public final ObservableBoolean x1;
    public final ObservableField y1;

    public s() {
        ThemeType themeType = ThemeType.DEFAULT;
        this.Z = themeType;
        this.p0 = new ObservableField();
        this.A0 = new ObservableField();
        this.C0 = new ObservableBoolean();
        this.c1 = new ObservableBoolean(true);
        this.e1 = new ObservableBoolean(false);
        this.g1 = new ObservableField("");
        this.p1 = new ObservableField("");
        this.x1 = new ObservableBoolean(false);
        this.y1 = new ObservableField("");
        this.A1 = new in.swiggy.android.dash.timeline.list.viewModel.a(this, 1);
        this.C1 = new ObservableBoolean(false);
        this.T1 = LazyKt.lazy(new q(this, 0));
        this.U1 = new ObservableField();
        this.V1 = new ObservableField(themeType);
        this.W1 = LazyKt.lazy(new q(this, 6));
        this.X1 = new ObservableField(0);
        this.Z1 = LazyKt.lazy(new q(this, 7));
        this.a2 = LazyKt.lazy(new q(this, 8));
        this.b2 = new ObservableBoolean(false);
        this.c2 = LazyKt.lazy(new q(this, 9));
        this.d2 = LazyKt.lazy(new q(this, 10));
        this.e2 = LazyKt.lazy(new in.swiggy.android.discovery.utils.cache.c(3));
        this.f2 = LazyKt.lazy(new q(this, 11));
        this.g2 = LazyKt.lazy(new q(this, 12));
    }

    public static String d4(s sVar, int i2) {
        boolean z = (i2 & 1) != 0;
        boolean z2 = (i2 & 2) == 0;
        ObservableBoolean observableBoolean = sVar.L;
        try {
            Restaurant restaurant = sVar.f43489j;
            String str = (restaurant != null ? restaurant.mId : null) != null ? restaurant.mId : sVar.E;
            in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
            HashMap mapE = p0.e(new Pair(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str), new Pair("item_id", sVar.q.mId), new Pair("veg_filter_applied", sVar.o ? "1" : "0"), new Pair("is_edit_cust", sVar.f43492m ? "1" : "0"));
            if (!z2) {
                mapE.put(z ? "pre_selected" : "selected", observableBoolean.b ? sVar.f4(z) : "-");
                Pair pairA4 = sVar.a4();
                mapE.put("calledout", observableBoolean.b ? (Serializable) pairA4.f87263a : "-");
                mapE.put("high_protein", observableBoolean.b ? (Serializable) pairA4.b : "-");
                mapE.put("lottie", sVar.c1.b ? "1" : "0");
            }
            String strC = dVarA.c(mapE);
            strC.getClass();
            return strC;
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // in.swiggy.android.dish.customisation.viewmodels.p
    public final void Z3() {
        super.Z3();
        MenuItem menuItem = this.q;
        if (menuItem != null && menuItem.mIsMealItem && this.C0.b) {
            Lazy lazy = this.W1;
            if (lazy.isInitialized()) {
                ((in.swiggy.android.dish.customisation.utils.a) lazy.getF87262a()).a(this.H.b, this.s.b);
            }
        }
    }

    public final Pair a4() {
        Variation variation;
        Variation variation2;
        Variation variation3;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        LinkedHashMap linkedHashMap = this.f43486g;
        Set<h0> setKeySet = linkedHashMap.keySet();
        setKeySet.getClass();
        for (h0 h0Var : setKeySet) {
            i0 i0Var = (i0) linkedHashMap.get(h0Var);
            String str = null;
            if (((i0Var == null || (variation3 = i0Var.f43449f) == null) ? null : variation3.getSocialMarkerType()) != null) {
                i0 i0Var2 = (i0) linkedHashMap.get(h0Var);
                if (((i0Var2 == null || (variation2 = i0Var2.f43449f) == null) ? null : variation2.getSocialMarkerType()) == SocialMarkerType.SOCIAL_MARKER_TYPE_BESTSELLER) {
                    String str2 = h0Var.n.mId;
                    i0 i0Var3 = (i0) linkedHashMap.get(h0Var);
                    if (i0Var3 != null && (variation = i0Var3.f43449f) != null) {
                        str = variation.mId;
                    }
                    com.appsflyer.internal.k.x(str2, "~", str, arrayList);
                }
            }
        }
        LinkedHashMap linkedHashMap2 = this.f43485f;
        Set<d> setKeySet2 = linkedHashMap2.keySet();
        setKeySet2.getClass();
        for (d dVar : setKeySet2) {
            List list = (List) linkedHashMap2.get(dVar);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Addon addon = ((e) it.next()).f43414f;
                    SocialMarkerType socialMarkerType = addon.socialMarkerType;
                    if (socialMarkerType != null && socialMarkerType == SocialMarkerType.SOCIAL_MARKER_TYPE_BESTSELLER) {
                        com.appsflyer.internal.k.x(dVar.r.mId, "~", addon.mId, arrayList);
                    }
                }
            }
        }
        if (this.q.x()) {
            List<VariantGroup> list2 = this.q.mVariantsV2.mVariantGroups;
            list2.getClass();
            for (VariantGroup variantGroup : list2) {
                List<Variation> list3 = variantGroup.mVariations;
                list3.getClass();
                for (Variation variation4 : list3) {
                    if (variation4.getSocialMarkerType() != null && variation4.getSocialMarkerType() == SocialMarkerType.SOCIAL_MARKER_TYPE_HIGH_PROTEIN) {
                        com.appsflyer.internal.k.x(variantGroup.mId, "~", variation4.mId, arrayList2);
                    }
                }
            }
        }
        if (this.q.w()) {
            List<VariantGroup> list4 = this.q.mVariants.mVariantGroups;
            list4.getClass();
            for (VariantGroup variantGroup2 : list4) {
                List<Variation> list5 = variantGroup2.mVariations;
                list5.getClass();
                for (Variation variation5 : list5) {
                    if (variation5.getSocialMarkerType() != null && variation5.getSocialMarkerType() == SocialMarkerType.SOCIAL_MARKER_TYPE_HIGH_PROTEIN) {
                        com.appsflyer.internal.k.x(variantGroup2.mId, "~", variation5.mId, arrayList2);
                    }
                }
            }
        }
        if (this.q.t()) {
            List<AddonGroup> list6 = this.q.mAddonGroups;
            list6.getClass();
            for (AddonGroup addonGroup : list6) {
                List<Addon> list7 = addonGroup.mChoices;
                list7.getClass();
                for (Addon addon2 : list7) {
                    SocialMarkerType socialMarkerType2 = addon2.socialMarkerType;
                    if (socialMarkerType2 != null && socialMarkerType2 == SocialMarkerType.SOCIAL_MARKER_TYPE_HIGH_PROTEIN) {
                        com.appsflyer.internal.k.x(addonGroup.mId, "~", addon2.mId, arrayList2);
                    }
                }
            }
        }
        return new Pair(arrayList, arrayList2);
    }

    public final ObservableField b4() {
        return this.X1;
    }

    public final String c4() {
        if (!Intrinsics.e(this.D, "isp-explore-similar-carts-page") && !Intrinsics.e(this.D, "modular-cart")) {
            return "-";
        }
        try {
            String str = this.E;
            String str2 = str != null ? str : "";
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str2);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            return string;
        } catch (JSONException unused) {
            return "-";
        }
    }

    public final int e4() {
        return ((Number) this.T1.getF87262a()).intValue();
    }

    public final ArrayList f4(boolean z) {
        Variation variation;
        Variation variation2;
        Variation variation3;
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = this.f43486g;
        Set<h0> setKeySet = linkedHashMap.keySet();
        setKeySet.getClass();
        for (h0 h0Var : setKeySet) {
            String str = null;
            if (z) {
                i0 i0Var = (i0) linkedHashMap.get(h0Var);
                if (i0Var != null && (variation = i0Var.f43449f) != null && variation.getIsPreSelected()) {
                    String str2 = h0Var.n.mId;
                    i0 i0Var2 = (i0) linkedHashMap.get(h0Var);
                    if (i0Var2 != null && (variation2 = i0Var2.f43449f) != null) {
                        str = variation2.mId;
                    }
                    com.appsflyer.internal.k.x(str2, "~", str, arrayList);
                }
            } else {
                String str3 = h0Var.n.mId;
                i0 i0Var3 = (i0) linkedHashMap.get(h0Var);
                if (i0Var3 != null && (variation3 = i0Var3.f43449f) != null) {
                    str = variation3.mId;
                }
                com.appsflyer.internal.k.x(str3, "~", str, arrayList);
            }
        }
        LinkedHashMap linkedHashMap2 = this.f43485f;
        Set<d> setKeySet2 = linkedHashMap2.keySet();
        setKeySet2.getClass();
        for (d dVar : setKeySet2) {
            List<e> list = (List) linkedHashMap2.get(dVar);
            if (list != null) {
                for (e eVar : list) {
                    if (z) {
                        Addon addon = eVar.f43414f;
                        if (addon.isPreSelected) {
                            com.appsflyer.internal.k.x(dVar.r.mId, "~", addon.mId, arrayList);
                        }
                    } else {
                        com.appsflyer.internal.k.x(dVar.r.mId, "~", eVar.f43414f.mId, arrayList);
                    }
                }
            }
        }
        return arrayList;
    }

    public final void g4() {
        this.O.y();
        if (this.D == null) {
            this.D = "-";
        }
        this.R.d(this.R.q(this.D, "click-customization-half-card-item", "close-button", "", d4(this, 1)));
        ICartService iCartService = this.F;
        if (iCartService == null || iCartService.getCustomizationSheetDismissCallback() == null) {
            return;
        }
        this.F.getCustomizationSheetDismissCallback().f(true);
        this.F.getCustomizationSheetDismissCallback().b();
    }

    public final void h4(in.swiggy.android.customisationsheets.utils.b bVar) {
        this.Y1 = bVar;
    }

    public final void i4(Bundle bundle) {
        this.c0 = bundle;
    }

    @Override // in.swiggy.android.dish.customisation.viewmodels.p, in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        boolean z;
        boolean z2;
        b0 b0Var;
        ObservableBoolean observableBoolean;
        int iIntValue;
        ObservableField observableField = this.y1;
        this.X.getClass();
        this.U1.f(null);
        ThemeType themeType = this.Z;
        if (themeType == ThemeType.GOURMET_DARK) {
            themeType = ThemeType.DARK;
        }
        this.V1.f(themeType);
        IFeatureFlags iFeatureFlags = this.V;
        iFeatureFlags.getClass();
        ObservableBoolean observableBoolean2 = this.L;
        observableBoolean2.getClass();
        String value = iFeatureFlags.getValue("single_step_item_customization_v2");
        if (value == null) {
            value = "true";
        }
        boolean z3 = false;
        if (com.facebook.appevents.j.O(value, false)) {
            String value2 = iFeatureFlags.getValue("item_customization_preselect_socialmarker");
            if (value2 == null) {
                value2 = "test";
            }
            observableBoolean2.f(!value2.equals("control"));
        } else {
            observableBoolean2.f(false);
        }
        Bundle bundle = this.c0;
        if (bundle != null) {
            String string = bundle.getString(V2CustomizationHalfFragment.j2);
            if (string != null) {
                this.q = (MenuItem) kotlin.jvm.internal.m.t().a(string, MenuItem.class);
            }
            this.f43491l = bundle.getBoolean(V2CustomizationHalfFragment.q2);
            String string2 = bundle.getString(V2CustomizationHalfFragment.i2);
            if (string2 != null) {
                MenuItemInCart menuItemInCart = (MenuItemInCart) kotlin.jvm.internal.m.t().a(string2, MenuItemInCart.class);
                this.f43490k = menuItemInCart;
                this.q = menuItemInCart.m();
                MenuItemInCart menuItemInCart2 = this.f43490k;
                this.b2.f((com.bumptech.glide.d.a0(menuItemInCart2.comboId) || com.bumptech.glide.d.a0(menuItemInCart2.comboHash)) ? false : true);
            }
            String string3 = bundle.getString(V2CustomizationHalfFragment.l2);
            if (string3 != null) {
                Restaurant restaurant = (Restaurant) kotlin.jvm.internal.m.t().a(string3, Restaurant.class);
                this.f43489j = restaurant;
                this.W = restaurant.enableBulkEditQuantity;
            }
            String string4 = bundle.getString(V2CustomizationHalfFragment.n2);
            if (string4 != null) {
                this.D = string4;
            }
            String string5 = bundle.getString(V2CustomizationHalfFragment.o2);
            if (string5 != null) {
                this.E = string5;
            }
            this.f43492m = bundle.getBoolean(V2CustomizationHalfFragment.k2, false);
            this.n = bundle.getBoolean("shouldNotRepeatViewForWebCart", false);
            this.N = bundle.getBoolean(V2CustomizationHalfFragment.m2, false);
            this.o = Intrinsics.e(bundle.getString(V2ProgressiveCustomizationFragment.n2, MenuItem.NON_VEG), MenuItem.VEG);
        }
        boolean zB = Intrinsics.b(this.q.defaultVariantCombinationFinalPrice, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        MenuItem menuItem = this.q;
        ObservableDouble observableDouble = this.s;
        if (zB) {
            observableDouble.e(menuItem.l());
        } else {
            observableDouble.e(menuItem.defaultVariantCombinationFinalPrice.doubleValue() / 100.0d);
        }
        this.I.e(this.q.n());
        Boolean bool = this.q.isStrikeThrough;
        bool.getClass();
        this.J.f(bool.booleanValue());
        this.y = new ObservableBoolean(false);
        this.A = new ObservableBoolean(false);
        this.B = new ObservableInt(0);
        MenuItemInCart menuItemInCart3 = this.f43490k;
        this.H.f(menuItemInCart3 != null ? menuItemInCart3.p() : 1);
        String str = "";
        boolean zBooleanValue = ((Boolean) this.c2.getF87262a()).booleanValue();
        IFeatureFlags iFeatureFlags2 = this.V;
        iFeatureFlags2.getClass();
        try {
            JSONObject jSONObject = new JSONObject(zBooleanValue ? iFeatureFlags2.getValue("item_customization_preselect_lottie_toing") : iFeatureFlags2.getValue("item_customization_preselect_lottie"));
            String strOptString = jSONObject.optString(PaymentConstants.URL, "");
            int iOptInt = jSONObject.optInt("threshold", 10000);
            int i2 = this.T.getInt("PREFERENCE_KEY_FOR_LOTTIE", 0);
            Integer numValueOf = Integer.valueOf(i2);
            if (i2 <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                SharedPreferences sharedPreferences = this.T;
                sharedPreferences.getClass();
                com.facebook.appevents.internal.e.P(sharedPreferences, "PREFERENCE_KEY_FOR_LOTTIE", 1);
                iIntValue = 1;
            }
            if (iIntValue <= iOptInt) {
                str = strOptString;
            }
            observableField.f(str);
        } catch (JSONException e2) {
            in.swiggy.android.commons.utils.w.l("in.swiggy.android.dish.customisation.viewmodels.f0", e2);
        }
        boolean z4 = observableBoolean2.b;
        ObservableBoolean observableBoolean3 = this.c1;
        ObservableBoolean observableBoolean4 = this.e1;
        if (z4) {
            observableBoolean4.f(true);
            String str2 = (String) observableField.b;
            String string6 = str2 != null ? StringsKt.u0(str2).toString() : null;
            if (string6 != null && string6.length() != 0) {
                observableBoolean3.f(true);
            }
        } else {
            observableBoolean4.f(false);
            observableBoolean3.f(false);
        }
        MenuItem menuItem2 = this.q;
        HashMap mapE = p0.e(new Pair("id", menuItem2.mId), new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, menuItem2.mRestaurantId));
        int iN = this.Q.n(in.swiggy.android.commonsui.ui.g.dimen_40dp);
        in.swiggy.android.commons.utils.contextservice.c cVar = this.S;
        cVar.getClass();
        this.g1.f(((in.swiggy.android.commons.utils.contextservice.b) cVar).z(iN, iN, this.q.mImagePath, false, false, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar).r() : null, mapE, false, false));
        this.p1.f(this.q.mName);
        this.C0.f(!this.N);
        super.init();
        boolean z5 = this.y.b;
        in.swiggy.android.mvvm.services.k kVar = this.Q;
        ObservableField observableField2 = this.p0;
        if (z5) {
            observableField2.f(kVar.getString(in.swiggy.android.dish.j.customized_half_cut_subtitle));
        } else {
            observableField2.f(kVar.getString(in.swiggy.android.dish.j.repeat_previous_customisation));
        }
        this.A0.f(this.Q.getString(in.swiggy.android.dish.j.customized_half_cut_view_customized_items));
        if (!this.n && (b0Var = this.z) != null && (observableBoolean = b0Var.f43405k) != null) {
            observableBoolean.f(true);
        }
        if (this.q.t()) {
            List<AddonGroup> list = this.q.mAddonGroups;
            list.getClass();
            Iterator<T> it = list.iterator();
            z = false;
            while (it.hasNext()) {
                List<Addon> list2 = ((AddonGroup) it.next()).mChoices;
                list2.getClass();
                for (Addon addon : list2) {
                    if (addon.isPreSelected && addon.mIsInStock && addon.mIsEnabled) {
                        z = true;
                    }
                }
            }
        } else {
            z = false;
        }
        if (this.q.x()) {
            List<VariantGroup> list3 = this.q.mVariantsV2.mVariantGroups;
            list3.getClass();
            Iterator<T> it2 = list3.iterator();
            z2 = false;
            while (it2.hasNext()) {
                List<Variation> list4 = ((VariantGroup) it2.next()).mVariations;
                list4.getClass();
                for (Variation variation : list4) {
                    if (variation.getIsPreSelected() && variation.mIsInStock && variation.mIsEnabled) {
                        z2 = true;
                    }
                }
            }
        } else {
            z2 = false;
        }
        if (z2 || z || this.M.b) {
            String str3 = (String) observableField.b;
            String string7 = str3 != null ? StringsKt.u0(str3).toString() : null;
            if (!(string7 == null || string7.length() == 0) && observableBoolean3.b && !this.f43492m) {
                z3 = true;
            }
        }
        if (z3) {
            this.R.a(this.R.q(j(), "impression-customization-half-card-lottie", "pre_select_customiztion_lottie", "", ""));
        }
        observableBoolean3.f(z3);
        this.R.a(this.R.q(j(), "impression-customization-half-card", "item-customization", "", observableBoolean2.b ? d4(this, 3) : c4()));
    }

    public final void j4(ThemeType themeType) {
        themeType.getClass();
        this.Z = themeType;
    }

    public final void k4(ICartService iCartService) {
        iCartService.getClass();
        this.F = iCartService;
    }
}
