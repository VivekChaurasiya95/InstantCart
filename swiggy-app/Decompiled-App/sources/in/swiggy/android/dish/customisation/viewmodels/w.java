package in.swiggy.android.dish.customisation.viewmodels;

import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableDouble;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Addon;
import in.swiggy.android.tejas.commons.oldapi.models.menu.AddonGroup;
import in.swiggy.android.tejas.commons.oldapi.models.menu.CombinationalPricingModel;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.VariantGroup;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variation;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class w extends in.swiggy.android.commonsui.ui.base.a implements c, g0, a0 {
    public static final /* synthetic */ int V = 0;
    public ObservableBoolean B;
    public b0 C;
    public String D;
    public String E;
    public String F;
    public boolean H;
    public ICartService J;
    public in.swiggy.android.mvvm.services.k O;
    public in.swiggy.android.commons.utils.contextservice.c P;
    public in.swiggy.android.analytics.interfaces.a Q;
    public IFeatureFlags R;
    public in.swiggy.android.differentialapps.b S;
    public in.swiggy.android.customisationsheets.utils.b U;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient HashMap f43499h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Restaurant f43500i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public MenuItemInCart f43501j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f43502k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public MenuItem f43503l;
    public ObservableInt s;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f43497f = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinkedHashMap f43498g = new LinkedHashMap();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableArrayList f43504m = new ObservableArrayList();
    public final ArrayList n = new ArrayList();
    public final ObservableField o = new ObservableField();
    public final ObservableField p = new ObservableField();
    public final ObservableField q = new ObservableField();
    public final ObservableArrayList r = new ObservableArrayList();
    public final ObservableBoolean t = new ObservableBoolean(false);
    public final ObservableDouble u = new ObservableDouble(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
    public final ObservableDouble v = new ObservableDouble(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
    public final ObservableBoolean w = new ObservableBoolean(false);
    public final ObservableField x = new ObservableField();
    public final ObservableInt y = new ObservableInt(-1);
    public final ObservableInt z = new ObservableInt(0);
    public final ObservableBoolean A = new ObservableBoolean(false);
    public final ObservableInt G = new ObservableInt(1);
    public boolean I = false;
    public final ObservableInt K = new ObservableInt();
    public boolean L = true;
    public boolean M = false;
    public boolean N = false;
    public final in.swiggy.android.widget.horizontal.menu.item.compose.factory.a T = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(17);

    @Override // in.swiggy.android.dish.customisation.viewmodels.a0
    public final void E1() {
        MenuItemInCart menuItemInCartV;
        if (this.f43502k || (menuItemInCartV = this.f43501j) == null) {
            menuItemInCartV = this.J.getCart().v(this.f43503l);
        }
        this.T.H(this.f43503l, 1, menuItemInCartV.mAddons, menuItemInCartV.mVariants, menuItemInCartV.n(), this.f43500i);
        this.T.y();
    }

    @Override // in.swiggy.android.dish.customisation.viewmodels.a0
    public final void H() {
        this.B.f(true);
    }

    @Override // in.swiggy.android.dish.customisation.viewmodels.g0
    public final void P0(h0 h0Var) {
    }

    @Override // in.swiggy.android.dish.customisation.viewmodels.c
    public final void T1(d dVar, e eVar) {
        int i2 = this.f43503l.mMaxAddons;
        LinkedHashMap linkedHashMap = this.f43497f;
        if (i2 > 0) {
            Iterator it = linkedHashMap.values().iterator();
            int size = 0;
            while (it.hasNext()) {
                size += ((List) it.next()).size();
            }
            if (this.f43503l.mMaxAddons >= size) {
                e2(this.O.getString(in.swiggy.android.dish.j.item_max_addon_breached));
                eVar.f43415g.f(false);
                dVar.a4(eVar);
                return;
            }
        }
        if (this.f43503l.mMaxFreeAddons > 0) {
            Iterator it2 = linkedHashMap.values().iterator();
            int i3 = 0;
            while (it2.hasNext()) {
                Iterator it3 = ((List) it2.next()).iterator();
                int i4 = 0;
                while (it3.hasNext()) {
                    if (((e) it3.next()).f43414f.c()) {
                        i4++;
                    }
                }
                i3 += i4;
            }
            if (this.f43503l.mMaxFreeAddons >= i3) {
                e2(this.O.getString(in.swiggy.android.dish.j.item_max_free_addon_breached));
                eVar.f43415g.f(false);
                dVar.a4(eVar);
                return;
            }
        }
        if (linkedHashMap.containsKey(dVar)) {
            ((List) linkedHashMap.get(dVar)).add(eVar);
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add(eVar);
            linkedHashMap.put(dVar, arrayList);
        }
        ObservableDouble observableDouble = this.u;
        observableDouble.e(eVar.f43414f.a() + observableDouble.b);
        ObservableDouble observableDouble2 = this.v;
        observableDouble2.e(eVar.f43414f.a() + observableDouble2.b);
        f4();
        U3(113);
    }

    public final boolean V3() {
        ObservableArrayList observableArrayList = this.r;
        return observableArrayList == null || observableArrayList.isEmpty() || this.s.b == this.K.b;
    }

    public final HashMap W3() {
        LinkedHashMap linkedHashMap = this.f43497f;
        if (linkedHashMap == null || linkedHashMap.size() <= 0) {
            return null;
        }
        HashMap map = new HashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) entry.getValue()).iterator();
            while (it.hasNext()) {
                arrayList.add(((e) it.next()).f43414f);
            }
            map.put(((d) entry.getKey()).r.mId, arrayList);
        }
        return map;
    }

    public final LinkedHashMap X3() {
        LinkedHashMap linkedHashMap = this.f43498g;
        if (linkedHashMap == null || linkedHashMap.size() <= 0) {
            return null;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(((h0) entry.getKey()).n.mId, ((i0) entry.getValue()).f43449f);
        }
        return linkedHashMap2;
    }

    public final String Y3() {
        String string = "";
        for (Map.Entry entry : this.f43498g.entrySet()) {
            if (!string.isEmpty()) {
                string = string.concat("-");
            }
            StringBuilder sbY = androidx.camera.camera2.internal.l.y(string);
            sbY.append(((h0) entry.getKey()).n.mId);
            sbY.append("&");
            sbY.append(((i0) entry.getValue()).f43449f.mId);
            string = sbY.toString();
        }
        return string;
    }

    public void Z3() {
        int i2 = this.s.b;
        int i3 = i2 - 2;
        int i4 = i2 - 3;
        ObservableField observableField = this.q;
        ObservableField observableField2 = this.o;
        ArrayList arrayList = this.n;
        if (i4 < 0 || i4 >= arrayList.size()) {
            observableField2.f(null);
            observableField.f(null);
        } else {
            h0 h0Var = (h0) arrayList.get(i4);
            observableField2.f((i0) this.f43498g.get(h0Var));
            observableField.f(h0Var.n.mName);
        }
        if (i3 < 0 || i3 >= arrayList.size()) {
            g4(null);
        } else {
            g4((h0) arrayList.get(i3));
        }
        ObservableInt observableInt = this.s;
        int i5 = observableInt.b;
        if (i5 > 1) {
            observableInt.f(i5 - 1);
        }
        U3(13);
        U3(214);
        this.t.f(true);
    }

    public final boolean a4() {
        return (this.R.getValue("enable_addon_fix_on_cart") != null ? this.R.getValue("enable_addon_fix_on_cart") : in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT).equals("true");
    }

    public final void b4() {
        HashMap<String, List<Addon>> map;
        MenuItemInCart menuItemInCart = this.f43501j;
        if (menuItemInCart == null || (map = menuItemInCart.mAddons) == null || map.isEmpty()) {
            return;
        }
        for (in.swiggy.android.mvvm.base.a aVar : this.f43504m) {
            if (aVar instanceof d) {
                d dVar = (d) aVar;
                AddonGroup addonGroup = dVar.r;
                if (map.containsKey(addonGroup.mId)) {
                    Iterator<Addon> it = map.get(addonGroup.mId).iterator();
                    while (it.hasNext()) {
                        new b(dVar, 0).a(0, dVar.V3(it.next().mId));
                    }
                }
            }
        }
    }

    @Override // in.swiggy.android.dish.customisation.viewmodels.c
    public final void c0(d dVar, e eVar) {
        LinkedHashMap linkedHashMap = this.f43497f;
        if (linkedHashMap.containsKey(dVar) && ((List) linkedHashMap.get(dVar)).contains(eVar)) {
            ((List) linkedHashMap.get(dVar)).remove(eVar);
            ObservableDouble observableDouble = this.u;
            observableDouble.e(observableDouble.b - eVar.f43414f.a());
            ObservableDouble observableDouble2 = this.v;
            observableDouble2.e(observableDouble2.b - eVar.f43414f.a());
            f4();
            U3(113);
        }
    }

    public final void c4(h0 h0Var) {
        Map<String, Variation> map;
        MenuItemInCart menuItemInCart = this.f43501j;
        if (menuItemInCart == null || (map = menuItemInCart.mVariants) == null || map.isEmpty() || !map.containsKey(h0Var.n.mId)) {
            return;
        }
        String str = map.get(h0Var.n.mId).mId;
        i0 i0VarX3 = a4() ? h0Var.X3(str) : h0Var.W3(str);
        if (i0VarX3 != null) {
            new b(h0Var, 1).a(0, i0VarX3);
        }
    }

    public final void d4() {
        w wVar = this;
        CombinationalPricingModel combinationalPricingModel = (CombinationalPricingModel) wVar.f43503l.mVariantsV2.a().get(wVar.Y3());
        if (combinationalPricingModel != null) {
            double dC = combinationalPricingModel.c();
            ObservableDouble observableDouble = wVar.u;
            observableDouble.e(dC);
            double d2 = combinationalPricingModel.d();
            ObservableDouble observableDouble2 = wVar.v;
            observableDouble2.e(d2);
            wVar.w.f(observableDouble.b != observableDouble2.b);
            wVar.f4();
            ArrayList arrayListA = combinationalPricingModel.a();
            ObservableArrayList observableArrayList = wVar.f43504m;
            observableArrayList.clear();
            wVar.f43497f.clear();
            wVar.z.f(0);
            if (arrayListA.size() <= 0) {
                return;
            }
            MenuItemInCart menuItemInCart = wVar.f43501j;
            HashMap<String, List<Addon>> map = menuItemInCart != null ? menuItemInCart.mAddons : null;
            d dVar = null;
            for (AddonGroup addonGroup : wVar.f43503l.mAddonGroups) {
                ArrayList arrayList = new ArrayList();
                for (Addon addon : addonGroup.mChoices) {
                    if (arrayListA.contains(addonGroup.mId + "&" + addon.mId)) {
                        arrayList.add(addon);
                    }
                }
                if (arrayList.size() > 0) {
                    AddonGroup addonGroup2 = new AddonGroup();
                    addonGroup2.mId = addonGroup.mId;
                    addonGroup2.mMaxAddons = addonGroup.mMaxAddons;
                    addonGroup2.mMinAddons = addonGroup.mMinAddons;
                    addonGroup2.mName = addonGroup.mName;
                    addonGroup2.mMaxFreeAddons = addonGroup.mMaxFreeAddons;
                    addonGroup2.mChoices = arrayList;
                    addonGroup2.availabilityMessage = addonGroup.availabilityMessage;
                    in.swiggy.android.mvvm.services.k kVar = wVar.O;
                    boolean z = wVar.M;
                    boolean z2 = wVar.N;
                    boolean zD0 = com.payu.otpparser.d.d0(wVar.R);
                    in.swiggy.android.analytics.interfaces.a aVar = wVar.Q;
                    String str = wVar.E;
                    Restaurant restaurant = wVar.f43500i;
                    dVar = new d(addonGroup2, wVar, kVar, z, z2, zD0, map, false, aVar, str, restaurant != null ? restaurant.dishStyle : null, wVar.S, wVar.R);
                    if (!dVar.s.isEmpty()) {
                        observableArrayList.add(dVar);
                    }
                }
                wVar = this;
            }
            if (dVar != null) {
                dVar.v = Boolean.TRUE;
            }
        }
    }

    @Override // in.swiggy.android.dish.customisation.viewmodels.c
    public final void e2(String str) {
        this.T.G(str);
    }

    public final void e4(h0 h0Var, i0 i0Var, boolean z, String str) {
        Variation variation = i0Var.f43449f;
        ObservableBoolean observableBoolean = i0Var.f43452i;
        ObservableBoolean observableBoolean2 = i0Var.f43455l;
        boolean z2 = false;
        if (!z) {
            observableBoolean.f(false);
            observableBoolean2.f(false);
            return;
        }
        StringBuilder sbY = androidx.camera.camera2.internal.l.y(com.bumptech.glide.d.d0(str) ? str.concat("-") : "");
        sbY.append(h0Var.n.mId);
        sbY.append("&");
        sbY.append(variation.mId);
        CombinationalPricingModel combinationalPricingModel = (CombinationalPricingModel) this.f43503l.mVariantsV2.a().get(sbY.toString());
        if (combinationalPricingModel != null) {
            i0Var.V3(combinationalPricingModel.b());
            if (combinationalPricingModel.mFinalPrice != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                double d2 = combinationalPricingModel.mPrice;
                if (variation != null) {
                    i0Var.f43454k.f(in.swiggy.android.dish.dishviewmodels.s.y(d2 / 100.0d));
                }
                observableBoolean2.f(this.w.b & (combinationalPricingModel.mFinalPrice < combinationalPricingModel.mPrice));
            }
        }
        boolean z3 = this.M ? i0Var.f43451h.b : true;
        if (combinationalPricingModel != null && z3) {
            z2 = true;
        }
        observableBoolean.f(z2);
    }

    public final void f4() {
        boolean z = this.f43502k;
        ObservableField observableField = this.x;
        ObservableDouble observableDouble = this.v;
        ObservableDouble observableDouble2 = this.u;
        ObservableInt observableInt = this.G;
        if (!z || this.f43501j == null) {
            if (this.f43503l.isStrikeThrough.booleanValue()) {
                double d2 = observableDouble2.b;
                double d3 = observableInt.b;
                if (d2 * d3 < observableDouble.b * d3) {
                    String strD = this.O.d(in.swiggy.android.dish.j.add_item_text, in.swiggy.android.dish.dishviewmodels.s.q(observableDouble2.b * ((double) observableInt.b)) + " " + in.swiggy.android.dish.dishviewmodels.s.q(observableDouble.b * ((double) observableInt.b)));
                    String strQ = in.swiggy.android.dish.dishviewmodels.s.q(observableDouble.b * ((double) observableInt.b));
                    SpannableString spannableString = new SpannableString(strD);
                    if (!TextUtils.isEmpty(strQ)) {
                        int iIndexOf = strD.indexOf(strQ);
                        spannableString.setSpan(new StrikethroughSpan(), iIndexOf, strQ.length() + iIndexOf, 17);
                        in.swiggy.android.mvvm.services.k kVar = this.O;
                        in.swiggy.android.differentialapps.b bVar = this.S;
                        kVar.getClass();
                        bVar.getClass();
                        spannableString.setSpan(new ForegroundColorSpan(kVar.t(TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE.getColorAttr(), in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light)), iIndexOf, strQ.length() + iIndexOf, 18);
                    }
                    observableField.f(spannableString);
                    return;
                }
            }
            observableField.f(SpannableString.valueOf(this.O.d(in.swiggy.android.dish.j.add_item_text, in.swiggy.android.dish.dishviewmodels.s.q(observableDouble2.b * ((double) observableInt.b)))));
            return;
        }
        if (this.f43503l.isStrikeThrough.booleanValue()) {
            double d4 = observableDouble2.b;
            double d5 = observableInt.b;
            if (d4 * d5 < observableDouble.b * d5) {
                String strD2 = this.O.d(in.swiggy.android.dish.j.update_item_text, in.swiggy.android.dish.dishviewmodels.s.q(observableDouble2.b * ((double) observableInt.b)) + " " + in.swiggy.android.dish.dishviewmodels.s.q(observableDouble.b * ((double) observableInt.b)));
                String strQ2 = in.swiggy.android.dish.dishviewmodels.s.q(observableDouble.b * ((double) observableInt.b));
                SpannableString spannableString2 = new SpannableString(strD2);
                if (!TextUtils.isEmpty(strQ2)) {
                    int iIndexOf2 = strD2.indexOf(strQ2);
                    spannableString2.setSpan(new StrikethroughSpan(), iIndexOf2, strQ2.length() + iIndexOf2, 17);
                    in.swiggy.android.mvvm.services.k kVar2 = this.O;
                    in.swiggy.android.differentialapps.b bVar2 = this.S;
                    kVar2.getClass();
                    bVar2.getClass();
                    spannableString2.setSpan(new ForegroundColorSpan(kVar2.t(TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE.getColorAttr(), in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light)), iIndexOf2, strQ2.length() + iIndexOf2, 18);
                }
                observableField.f(spannableString2);
                return;
            }
        }
        observableField.f(SpannableString.valueOf(this.O.d(in.swiggy.android.dish.j.update_item_text, in.swiggy.android.dish.dishviewmodels.s.q(observableDouble2.b * ((double) observableInt.b)))));
    }

    public final void g4(h0 h0Var) {
        ObservableArrayList observableArrayList = this.r;
        observableArrayList.clear();
        if (h0Var != null) {
            observableArrayList.add(h0Var);
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public void init() {
        this.u.z(new androidx.databinding.b(this, 12));
        this.M = "true".equals(this.R.getValue("customisation_unavailable_title") != null ? this.R.getValue("customisation_unavailable_title") : "true");
        MenuItemInCart menuItemInCart = this.f43501j;
        Map<String, Variation> map = menuItemInCart != null ? menuItemInCart.mVariants : null;
        boolean zX = this.f43503l.x();
        ArrayList arrayList = this.n;
        if (zX) {
            for (VariantGroup variantGroup : this.f43503l.mVariantsV2.mVariantGroups) {
                in.swiggy.android.mvvm.services.k kVar = this.O;
                boolean z = this.M;
                boolean z2 = this.N;
                boolean zD0 = com.payu.otpparser.d.d0(this.R);
                Boolean bool = Boolean.FALSE;
                Restaurant restaurant = this.f43500i;
                arrayList.add(new h0(variantGroup, this, 1, kVar, z, z2, zD0, map, bool, restaurant != null ? restaurant.dishStyle : null, this.S, this.R));
            }
        }
        int size = this.f43503l.mAddonGroups.size();
        ObservableInt observableInt = this.K;
        if (size > 0) {
            observableInt.f(arrayList.size() + 1);
        } else {
            observableInt.f(arrayList.size());
        }
        boolean z3 = false;
        if (arrayList != null && arrayList.size() > 0) {
            this.s.f(1);
            h0 h0Var = (h0) arrayList.get(0);
            g4(h0Var);
            h0Var.Z3();
            if (arrayList.size() == 1) {
                for (in.swiggy.android.mvvm.base.a aVar : h0Var.p) {
                    if (aVar instanceof i0) {
                        e4(h0Var, (i0) aVar, true, "");
                    }
                }
            }
        }
        boolean z4 = this.I;
        ObservableBoolean observableBoolean = this.B;
        if (z4) {
            observableBoolean.f(true);
        } else {
            if (!this.f43502k) {
                if (this.J.getCart().J(this.f43503l)) {
                    this.C = new b0(this.f43503l, this.J, this, this.Q);
                    z3 = true;
                }
                b0 b0Var = this.C;
                if (b0Var != null) {
                    b0Var.init();
                }
            }
            observableBoolean.f(!z3);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            c4((h0) it.next());
        }
        if (!a4()) {
            b4();
        }
        f4();
    }

    @Override // in.swiggy.android.dish.customisation.viewmodels.g0
    public final void n2(h0 h0Var, i0 i0Var) {
        LinkedHashMap linkedHashMap = this.f43498g;
        if (linkedHashMap.containsKey(h0Var)) {
            i0 i0Var2 = (i0) linkedHashMap.get(h0Var);
            if (i0Var2 != null) {
                i0Var2.f43450g.f(false);
            }
            linkedHashMap.remove(h0Var);
        }
        i0Var.f43450g.f(true);
        linkedHashMap.put(h0Var, i0Var);
        U3(113);
        if (V3()) {
            d4();
        }
    }

    @Override // in.swiggy.android.dish.customisation.viewmodels.a0
    public final void z0() {
        MenuItem menuItem = this.f43503l;
        this.T.H(menuItem, 1, null, menuItem.d(), "", this.f43500i);
        this.T.y();
    }
}
