package in.swiggy.android.dish.customisation.viewmodels;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import androidx.camera.camera2.internal.d2;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableDouble;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.yf;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.dish.customisation.fragments.SingleStepCustomizationFragment;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Addon;
import in.swiggy.android.tejas.commons.oldapi.models.menu.AddonGroup;
import in.swiggy.android.tejas.commons.oldapi.models.menu.CombinationalPricingModel;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.VariantGroup;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variation;
import in.swiggy.android.tejas.commons.oldapi.models.menu.VariationIdentifier;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.SocialMarkerType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class f0 extends in.swiggy.android.commonsui.ui.base.a implements c, g0, a0 {
    public static final /* synthetic */ int X1 = 0;
    public boolean A;
    public final ObservableField A0;
    public final Lazy A1;
    public String B;
    public final ObservableInt C;
    public final ObservableField C0;
    public final Lazy C1;
    public boolean D;
    public final ObservableBoolean E;
    public final ObservableBoolean F;
    public boolean G;
    public ICartService H;
    public boolean I;
    public boolean J;
    public boolean K;
    public final ObservableBoolean L;
    public final ObservableField M;
    public final ObservableBoolean N;
    public final in.swiggy.android.dash.timeline.list.viewModel.a O;
    public in.swiggy.android.mvvm.services.k P;
    public in.swiggy.android.commons.utils.contextservice.c Q;
    public in.swiggy.android.analytics.interfaces.a R;
    public in.swiggy.android.commons.utils.a S;
    public SharedPreferences T;
    public final Lazy T1;
    public in.swiggy.android.differentialapps.b U;
    public final Lazy U1;
    public in.swiggy.android.apputils.c0 V;
    public final ObservableBoolean V1;
    public in.swiggy.android.apputils.f W;
    public final Lazy W1;
    public IFeatureFlags X;
    public boolean Y;
    public final in.swiggy.android.widget.horizontal.menu.item.compose.factory.a Z;
    public Bundle c0;
    public final ObservableBoolean c1;
    public final ObservableBoolean e1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ThemeType f43424f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Restaurant f43425g;
    public final Lazy g1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public MenuItemInCart f43426h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f43427i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public MenuItem f43428j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.customisationsheets.utils.b f43429k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LinkedHashMap f43430l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableInt f43431m;
    public final LinkedHashMap n;
    public final ObservableArrayList o;
    public final ObservableArrayList p;
    public final ObservableField p0;
    public final ObservableField p1;
    public final ArrayList q;
    public final ObservableDouble r;
    public final ObservableDouble s;
    public final ObservableBoolean t;
    public final ObservableField u;
    public final ObservableInt v;
    public final ObservableBoolean w;
    public ObservableBoolean x;
    public final ObservableField x1;
    public b0 y;
    public final Lazy y1;
    public String z;

    public f0() {
        ThemeType themeType = ThemeType.DEFAULT;
        this.f43424f = themeType;
        new LinkedHashMap();
        this.f43430l = new LinkedHashMap();
        this.f43431m = new ObservableInt(0);
        this.n = new LinkedHashMap();
        this.o = new ObservableArrayList();
        this.p = new ObservableArrayList();
        this.q = new ArrayList();
        this.r = new ObservableDouble(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        this.s = new ObservableDouble(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        this.t = new ObservableBoolean(false);
        this.u = new ObservableField();
        this.v = new ObservableInt(-1);
        this.w = new ObservableBoolean(false);
        this.x = new ObservableBoolean();
        this.C = new ObservableInt(1);
        this.E = new ObservableBoolean(true);
        this.F = new ObservableBoolean(false);
        this.I = true;
        this.L = new ObservableBoolean(false);
        this.M = new ObservableField("");
        this.N = new ObservableBoolean(false);
        this.O = new in.swiggy.android.dash.timeline.list.viewModel.a(this, 2);
        this.Y = true;
        this.Z = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(17);
        this.p0 = new ObservableField("");
        this.A0 = new ObservableField();
        this.C0 = new ObservableField();
        this.c1 = new ObservableBoolean(false);
        this.e1 = new ObservableBoolean();
        this.g1 = LazyKt.lazy(new d0(this, 3));
        this.p1 = new ObservableField();
        this.x1 = new ObservableField(themeType);
        this.y1 = LazyKt.lazy(new d0(this, 4));
        this.A1 = LazyKt.lazy(new d0(this, 5));
        this.C1 = LazyKt.lazy(new d0(this, 6));
        this.T1 = LazyKt.lazy(new d0(this, 7));
        this.U1 = LazyKt.lazy(new d0(this, 8));
        this.V1 = new ObservableBoolean(false);
        this.W1 = LazyKt.lazy(new in.swiggy.android.discovery.utils.cache.c(4));
    }

    public static String W3(f0 f0Var, int i2) {
        boolean z = (i2 & 1) != 0;
        boolean z2 = (i2 & 2) != 0;
        boolean z3 = (i2 & 4) == 0;
        f0Var.getClass();
        try {
            Restaurant restaurant = f0Var.f43425g;
            String str = null;
            if ((restaurant != null ? restaurant.mId : null) == null) {
                str = f0Var.B;
            } else if (restaurant != null) {
                str = restaurant.mId;
            }
            in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
            HashMap mapE = p0.e(new Pair(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str), new Pair("item_id", f0Var.c4().mId), new Pair("veg_filter_applied", f0Var.K ? "1" : "0"), new Pair("is_edit_cust", f0Var.f43427i ? "1" : "0"), new Pair(z2 ? "pre_selected" : "selected", z ? f0Var.h4(z2) : ""));
            if (z3) {
                Pair pairV3 = f0Var.V3();
                mapE.put("calledout", pairV3.f87263a);
                mapE.put("high_protein", pairV3.b);
            }
            if (!z && mapE.containsKey("selected")) {
                mapE.remove("selected");
            }
            String strC = dVarA.c(mapE);
            strC.getClass();
            return strC;
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // in.swiggy.android.dish.customisation.viewmodels.a0
    public final void E1() {
        MenuItemInCart menuItemInCartV;
        if (this.f43427i || (menuItemInCartV = this.f43426h) == null) {
            ICartService iCartService = this.H;
            if (iCartService == null) {
                Intrinsics.l("cartService");
                throw null;
            }
            menuItemInCartV = iCartService.getCart().v(c4());
        }
        this.Z.H(c4(), 1, menuItemInCartV != null ? menuItemInCartV.mAddons : null, menuItemInCartV != null ? menuItemInCartV.mVariants : null, menuItemInCartV != null ? menuItemInCartV.n() : null, this.f43425g);
        this.Z.y();
    }

    @Override // in.swiggy.android.dish.customisation.viewmodels.a0
    public final void H() {
        this.x.f(true);
    }

    @Override // in.swiggy.android.dish.customisation.viewmodels.g0
    public final void P0(h0 h0Var) {
    }

    @Override // in.swiggy.android.dish.customisation.viewmodels.c
    public final void T1(d dVar, e eVar) {
        dVar.getClass();
        eVar.getClass();
        Addon addon = eVar.f43414f;
        ObservableBoolean observableBoolean = eVar.f43415g;
        int i2 = c4().mMaxAddons;
        ObservableBoolean observableBoolean2 = this.E;
        LinkedHashMap linkedHashMap = this.f43430l;
        if (i2 > 0) {
            int size = 0;
            for (Object obj : linkedHashMap.values()) {
                obj.getClass();
                size += ((List) obj).size();
            }
            if (c4().mMaxAddons >= size) {
                if (observableBoolean2.b) {
                    dVar.c4(f4().getString(in.swiggy.android.dish.j.category_max_addon_breached_for_menu_customization), true);
                } else {
                    e2(f4().getString(in.swiggy.android.dish.j.item_max_addon_breached));
                }
                observableBoolean.f(false);
                dVar.a4(eVar);
                return;
            }
        }
        if (c4().mMaxFreeAddons > 0) {
            int i3 = 0;
            for (Object obj2 : linkedHashMap.values()) {
                obj2.getClass();
                Iterator it = ((List) obj2).iterator();
                int i4 = 0;
                while (it.hasNext()) {
                    if (((e) it.next()).f43414f.c()) {
                        i4++;
                    }
                }
                i3 += i4;
            }
            if (c4().mMaxFreeAddons >= i3) {
                if (observableBoolean2.b) {
                    dVar.c4(f4().getString(in.swiggy.android.dish.j.item_max_free_addon_breached), true);
                } else {
                    e2(f4().getString(in.swiggy.android.dish.j.item_max_free_addon_breached));
                }
                observableBoolean.f(false);
                dVar.a4(eVar);
                return;
            }
        }
        if (linkedHashMap.containsKey(dVar)) {
            List list = (List) linkedHashMap.get(dVar);
            if (list != null) {
                list.add(eVar);
            }
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add(eVar);
            linkedHashMap.put(dVar, arrayList);
        }
        ObservableDouble observableDouble = this.r;
        observableDouble.e(addon.a() + observableDouble.b);
        ObservableDouble observableDouble2 = this.s;
        observableDouble2.e(addon.a() + observableDouble2.b);
        s4();
        U3(113);
    }

    public final Pair V3() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (h0 h0Var : this.q) {
            ObservableArrayList<in.swiggy.android.mvvm.base.a> observableArrayList = h0Var.p;
            VariantGroup variantGroup = h0Var.n;
            observableArrayList.getClass();
            for (in.swiggy.android.mvvm.base.a aVar : observableArrayList) {
                if (aVar instanceof i0) {
                    Variation variation = ((i0) aVar).f43449f;
                    if (variation.getSocialMarkerType() != null && variation.getSocialMarkerType() == SocialMarkerType.SOCIAL_MARKER_TYPE_BESTSELLER) {
                        com.appsflyer.internal.k.x(variantGroup.mId, "~", variation.mId, arrayList);
                    } else if (variation.getSocialMarkerType() != null && variation.getSocialMarkerType() == SocialMarkerType.SOCIAL_MARKER_TYPE_HIGH_PROTEIN) {
                        com.appsflyer.internal.k.x(variantGroup.mId, "~", variation.mId, arrayList2);
                    }
                }
            }
        }
        for (in.swiggy.android.mvvm.base.a aVar2 : this.p) {
            if (aVar2 instanceof d) {
                AddonGroup addonGroup = ((d) aVar2).r;
                List<Addon> list = addonGroup.mChoices;
                list.getClass();
                for (Addon addon : list) {
                    SocialMarkerType socialMarkerType = addon.socialMarkerType;
                    if (socialMarkerType != null && socialMarkerType == SocialMarkerType.SOCIAL_MARKER_TYPE_BESTSELLER) {
                        com.appsflyer.internal.k.x(addonGroup.mId, "~", addon.mId, arrayList);
                    } else if (socialMarkerType != null && socialMarkerType == SocialMarkerType.SOCIAL_MARKER_TYPE_HIGH_PROTEIN) {
                        com.appsflyer.internal.k.x(addonGroup.mId, "~", addon.mId, arrayList2);
                    }
                }
            }
        }
        return new Pair(arrayList, arrayList2);
    }

    public final in.swiggy.android.widget.horizontal.menu.item.compose.factory.a X3() {
        return this.Z;
    }

    public final int Y3() {
        return ((Number) this.g1.getF87262a()).intValue();
    }

    public final in.swiggy.android.differentialapps.b Z3() {
        in.swiggy.android.differentialapps.b bVar = this.U;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("differentialAppExperienceProvider");
        throw null;
    }

    public final IFeatureFlags a4() {
        IFeatureFlags iFeatureFlags = this.X;
        if (iFeatureFlags != null) {
            return iFeatureFlags;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    public final ObservableInt b4() {
        return this.v;
    }

    @Override // in.swiggy.android.dish.customisation.viewmodels.c
    public final void c0(d dVar, e eVar) {
        dVar.getClass();
        eVar.getClass();
        Addon addon = eVar.f43414f;
        LinkedHashMap linkedHashMap = this.f43430l;
        if (linkedHashMap.containsKey(dVar)) {
            Object obj = linkedHashMap.get(dVar);
            obj.getClass();
            if (((List) obj).contains(eVar)) {
                Object obj2 = linkedHashMap.get(dVar);
                obj2.getClass();
                ((List) obj2).remove(eVar);
                ObservableDouble observableDouble = this.r;
                observableDouble.e(observableDouble.b - addon.a());
                ObservableDouble observableDouble2 = this.s;
                observableDouble2.e(observableDouble2.b - addon.a());
                s4();
                U3(113);
            }
        }
    }

    public final MenuItem c4() {
        MenuItem menuItem = this.f43428j;
        if (menuItem != null) {
            return menuItem;
        }
        Intrinsics.l("mMenuItem");
        throw null;
    }

    public final HashMap d4() {
        HashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = this.f43430l;
        if (linkedHashMap2.size() > 0) {
            linkedHashMap = new HashMap();
            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                d dVar = (d) entry.getKey();
                List list = (List) entry.getValue();
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Addon addon = ((e) it.next()).f43414f;
                    addon.getClass();
                    arrayList.add(addon);
                }
                linkedHashMap.put(dVar.r.mId, CollectionsKt.E0(arrayList));
            }
        }
        return linkedHashMap;
    }

    @Override // in.swiggy.android.dish.customisation.viewmodels.c
    public final void e2(String str) {
        str.getClass();
        this.Z.G(str);
    }

    public final LinkedHashMap e4() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = this.n;
        if (linkedHashMap2.size() > 0) {
            linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                linkedHashMap.put(((h0) entry.getKey()).n.mId, ((i0) entry.getValue()).f43449f);
            }
        }
        return linkedHashMap;
    }

    public final in.swiggy.android.mvvm.services.k f4() {
        in.swiggy.android.mvvm.services.k kVar = this.P;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    public final String g4() {
        String str = this.z;
        if (Intrinsics.e(str, "isp-explore-similar-carts-page")) {
            return "isp-explore-similar-carts-page";
        }
        if (Intrinsics.e(str, "modular-cart")) {
            return "modular-cart";
        }
        String str2 = this.z;
        if (str2 == null || StringsKt.T(str2)) {
            return "customization";
        }
        String str3 = this.z;
        return str3 == null ? "" : str3;
    }

    public final ArrayList h4(boolean z) {
        Variation variation;
        Variation variation2;
        Variation variation3;
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = this.n;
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
        LinkedHashMap linkedHashMap2 = this.f43430l;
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

    public final String i4() {
        String strP = "";
        for (Map.Entry entry : this.n.entrySet()) {
            h0 h0Var = (h0) entry.getKey();
            i0 i0Var = (i0) entry.getValue();
            if (strP.length() > 0) {
                strP = strP.concat("-");
            }
            strP = androidx.camera.camera2.internal.l.p(strP, h0Var.n.mId, "&", i0Var.f43449f.mId);
        }
        return strP;
    }

    /* JADX WARN: Code duplicated, block: B:280:0x05b4  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r4v50, types: [in.swiggy.android.dish.customisation.viewmodels.b] */
    /* JADX WARN: Type inference failed for: r7v21, types: [in.swiggy.android.dish.customisation.viewmodels.i0] */
    /* JADX WARN: Type inference failed for: r7v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() throws Throwable {
        boolean z;
        boolean zJ;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        b0 b0Var;
        ObservableBoolean observableBoolean;
        MenuItemInCart menuItemInCart;
        HashMap<String, List<Addon>> map;
        String str;
        Map<String, Variation> map2;
        boolean z6;
        ?? r7;
        int iIntValue;
        MenuItemInCart menuItemInCart2;
        String str2 = "sharedPreferences";
        ObservableField observableField = this.M;
        Z3();
        Throwable th = null;
        this.p1.f(null);
        ThemeType themeType = this.f43424f;
        if (themeType == ThemeType.GOURMET_DARK) {
            themeType = ThemeType.DARK;
        }
        this.x1.f(themeType);
        IFeatureFlags iFeatureFlagsA4 = a4();
        ObservableBoolean observableBoolean2 = this.E;
        observableBoolean2.getClass();
        String value = iFeatureFlagsA4.getValue("single_step_item_customization_v2");
        String str3 = "true";
        if (value == null) {
            value = "true";
        }
        boolean z7 = false;
        boolean z8 = true;
        if (com.facebook.appevents.j.O(value, false)) {
            String value2 = iFeatureFlagsA4.getValue("item_customization_preselect_socialmarker");
            if (value2 == null) {
                value2 = "test";
            }
            observableBoolean2.f(!value2.equals("control"));
        } else {
            observableBoolean2.f(false);
        }
        Bundle bundle = this.c0;
        if (bundle != null) {
            String string = bundle.getString(SingleStepCustomizationFragment.i2);
            if (string != null) {
                Object objA = kotlin.jvm.internal.m.t().a(string, MenuItem.class);
                objA.getClass();
                this.f43428j = (MenuItem) objA;
            }
            String string2 = bundle.getString(SingleStepCustomizationFragment.j2);
            if (string2 != null && (menuItemInCart2 = (MenuItemInCart) kotlin.jvm.internal.m.t().a(string2, MenuItemInCart.class)) != null) {
                this.f43426h = menuItemInCart2;
                MenuItem menuItemM = menuItemInCart2.m();
                menuItemM.getClass();
                this.f43428j = menuItemM;
                this.V1.f((com.bumptech.glide.d.a0(menuItemInCart2.comboId) || com.bumptech.glide.d.a0(menuItemInCart2.comboHash)) ? false : true);
            }
            String string3 = bundle.getString(SingleStepCustomizationFragment.l2);
            if (string3 != null) {
                Restaurant restaurant = (Restaurant) kotlin.jvm.internal.m.t().a(string3, Restaurant.class);
                this.f43425g = restaurant;
                this.I = restaurant != null ? restaurant.enableBulkEditQuantity : false;
            }
            String string4 = bundle.getString(SingleStepCustomizationFragment.n2);
            if (string4 != null) {
                this.z = string4;
            }
            this.A = bundle.getBoolean(SingleStepCustomizationFragment.q2);
            String string5 = bundle.getString(SingleStepCustomizationFragment.o2);
            if (string5 != null) {
                this.B = string5;
            }
            this.f43427i = bundle.getBoolean(SingleStepCustomizationFragment.k2, false);
            this.G = bundle.getBoolean("shouldNotRepeatViewForWebCart", false);
            this.D = bundle.getBoolean(SingleStepCustomizationFragment.m2, false);
            this.K = Intrinsics.e(bundle.getString(SingleStepCustomizationFragment.p2, MenuItem.NON_VEG), MenuItem.VEG);
        }
        MenuItemInCart menuItemInCart3 = this.f43426h;
        this.C.f(menuItemInCart3 != null ? menuItemInCart3.p() : 1);
        double dL = k4() ? c4().l() : c4().n();
        ObservableDouble observableDouble = this.r;
        observableDouble.e(dL);
        Boolean bool = c4().isStrikeThrough;
        bool.getClass();
        this.t.f(bool.booleanValue());
        this.x = new ObservableBoolean(false);
        boolean zBooleanValue = ((Boolean) this.A1.getF87262a()).booleanValue();
        IFeatureFlags iFeatureFlagsA5 = a4();
        try {
            JSONObject jSONObject = new JSONObject(zBooleanValue ? iFeatureFlagsA5.getValue("item_customization_preselect_lottie_toing") : iFeatureFlagsA5.getValue("item_customization_preselect_lottie"));
            String strOptString = jSONObject.optString(PaymentConstants.URL, "");
            int iOptInt = jSONObject.optInt("threshold", 10000);
            SharedPreferences sharedPreferences = this.T;
            if (sharedPreferences == null) {
                Intrinsics.l("sharedPreferences");
                throw null;
            }
            int i2 = sharedPreferences.getInt("PREFERENCE_KEY_FOR_LOTTIE", 0);
            Integer numValueOf = Integer.valueOf(i2);
            if (i2 <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                SharedPreferences sharedPreferences2 = this.T;
                if (sharedPreferences2 == null) {
                    Intrinsics.l("sharedPreferences");
                    throw null;
                }
                com.facebook.appevents.internal.e.P(sharedPreferences2, "PREFERENCE_KEY_FOR_LOTTIE", 1);
                iIntValue = 1;
            }
            if (iIntValue > iOptInt) {
                strOptString = "";
            }
            observableField.f(strOptString);
            HashMap mapE = p0.e(new Pair("id", c4().mId), new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, c4().mRestaurantId));
            int iN = f4().n(in.swiggy.android.commonsui.ui.g.dimen_40dp);
            in.swiggy.android.commons.utils.contextservice.c cVar = this.Q;
            if (cVar == null) {
                Intrinsics.l("contextService");
                throw null;
            }
            this.A0.f(((in.swiggy.android.commons.utils.contextservice.b) cVar).z(iN, iN, c4().mImagePath, false, false, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar).r() : null, mapE, false, false));
            String str4 = c4().mName;
            ObservableField observableField2 = this.p0;
            observableField2.f(str4);
            this.e1.f(!this.D);
            observableDouble.z(new androidx.databinding.b(this, 13));
            SharedPreferences sharedPreferences3 = this.T;
            if (sharedPreferences3 == null) {
                Intrinsics.l("sharedPreferences");
                throw null;
            }
            this.J = "true".equals(sharedPreferences3.getString("customisation_unavailable_title", "true"));
            MenuItemInCart menuItemInCart4 = this.f43426h;
            Map<String, Variation> map3 = menuItemInCart4 != null ? menuItemInCart4.mVariants : null;
            boolean zX = c4().x();
            ArrayList arrayList = this.q;
            if (zX) {
                for (VariantGroup variantGroup : c4().mVariantsV2.mVariantGroups) {
                    ObservableField observableField3 = observableField2;
                    Map<String, Variation> map4 = map3;
                    in.swiggy.android.mvvm.services.k kVarF4 = f4();
                    String str5 = str3;
                    boolean z9 = this.J;
                    boolean z10 = this.K;
                    boolean zD0 = com.payu.otpparser.d.d0(a4());
                    Boolean boolValueOf = Boolean.valueOf(observableBoolean2.b);
                    Restaurant restaurant2 = this.f43425g;
                    String str6 = str2;
                    ArrayList arrayList2 = arrayList;
                    arrayList2.add(new h0(variantGroup, this, 1, kVarF4, z9, z10, zD0, map4, boolValueOf, restaurant2 != null ? restaurant2.dishStyle : null, Z3(), a4()));
                    map3 = map4;
                    arrayList = arrayList2;
                    z8 = true;
                    str2 = str6;
                    observableField = observableField;
                    th = null;
                    observableField2 = observableField3;
                    str3 = str5;
                    observableBoolean2 = observableBoolean2;
                    z7 = false;
                }
            }
            Throwable th2 = th;
            ObservableBoolean observableBoolean3 = observableBoolean2;
            String str7 = str3;
            ObservableField observableField4 = observableField2;
            String str8 = str2;
            ObservableField observableField5 = observableField;
            boolean z11 = z8;
            ArrayList<h0> arrayList3 = arrayList;
            boolean z12 = this.G;
            ObservableBoolean observableBoolean4 = this.x;
            if (z12) {
                observableBoolean4.f(z11);
            } else {
                if (this.f43427i) {
                    z = false;
                } else {
                    in.swiggy.android.apputils.f fVar = this.W;
                    if (fVar == null) {
                        Intrinsics.l("flowUtil");
                        throw th2;
                    }
                    boolean z13 = fVar.b.b;
                    ICartService iCartService = this.H;
                    if (z13) {
                        if (iCartService == null) {
                            Intrinsics.l("cartService");
                            throw th2;
                        }
                        in.swiggy.android.repositories.cart.interfaces.cart.b dineoutCart = iCartService.getDineoutCart();
                        zJ = (dineoutCart != null ? ((in.swiggy.android.docart.cart.a) dineoutCart).e(c4()) : 0) > 0 ? z11 ? 1 : 0 : false;
                    } else {
                        if (iCartService == null) {
                            Intrinsics.l("cartService");
                            throw th2;
                        }
                        zJ = iCartService.getCart().J(c4());
                    }
                    if (zJ) {
                        MenuItem menuItemC4 = c4();
                        ICartService iCartService2 = this.H;
                        if (iCartService2 == null) {
                            Intrinsics.l("cartService");
                            throw th2;
                        }
                        this.y = new b0(menuItemC4, iCartService2, this, j4());
                        z = z11 ? 1 : 0;
                    } else {
                        z = false;
                    }
                    b0 b0Var2 = this.y;
                    if (b0Var2 != null) {
                        b0Var2.init();
                    }
                }
                observableBoolean4.f(!z);
            }
            int size = arrayList3.size();
            ObservableBoolean observableBoolean5 = this.F;
            if (size > 0) {
                h0 h0Var = (h0) arrayList3.get(0);
                in.swiggy.android.apputils.c0 c0Var = this.V;
                if (c0Var == null) {
                    Intrinsics.l("swiggyDataSourceHandler");
                    throw th2;
                }
                boolean zBooleanValue2 = ((Boolean) c0Var.f30307k.getF87262a()).booleanValue();
                ObservableArrayList observableArrayList = this.o;
                if (zBooleanValue2) {
                    observableArrayList.add(h0Var);
                    q4(z11 ? 1 : 0);
                    z6 = z11 ? 1 : 0;
                } else {
                    z6 = false;
                }
                if (!observableBoolean3.b) {
                    r7 = th2;
                    break;
                }
                ObservableArrayList observableArrayList2 = h0Var.p;
                observableArrayList2.getClass();
                Iterator it = observableArrayList2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        r7 = th2;
                        break;
                    }
                    in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) it.next();
                    if (aVar instanceof i0) {
                        r7 = (i0) aVar;
                        Variation variation = r7.f43449f;
                        if (variation.getIsPreSelected() && variation.mIsEnabled && variation.getIsAvailable()) {
                            break;
                        }
                    }
                }
                if (r7 == 0) {
                    h0Var.Z3();
                } else if (!Intrinsics.e(this.n.get(h0Var), r7)) {
                    h0Var.getClass();
                    new b(h0Var, z11 ? 1 : 0).a(0, r7);
                    observableBoolean5.f(z11);
                }
                if (arrayList3.size() == z11) {
                    Iterator it2 = h0Var.p.iterator();
                    it2.getClass();
                    while (it2.hasNext()) {
                        in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) it2.next();
                        if (aVar2 instanceof i0) {
                            p4(h0Var, (i0) aVar2, z11, "");
                        }
                    }
                }
                in.swiggy.android.apputils.c0 c0Var2 = this.V;
                if (c0Var2 == null) {
                    Intrinsics.l("swiggyDataSourceHandler");
                    throw th2;
                }
                z2 = z6;
                if (!((Boolean) c0Var2.f30307k.getF87262a()).booleanValue()) {
                    observableArrayList.add(h0Var);
                    z2 = z6;
                }
            } else {
                z2 = false;
            }
            in.swiggy.android.apputils.c0 c0Var3 = this.V;
            if (c0Var3 == null) {
                Intrinsics.l("swiggyDataSourceHandler");
                throw th2;
            }
            if (!((Boolean) c0Var3.f30307k.getF87262a()).booleanValue()) {
                q4(z11 ? 1 : 0);
            } else if (!z2) {
                q4(z11 ? 1 : 0);
            }
            for (h0 h0Var2 : arrayList3) {
                MenuItemInCart menuItemInCart5 = this.f43426h;
                if (menuItemInCart5 == null || (map2 = menuItemInCart5.mVariants) == null || map2.isEmpty() || !map2.containsKey(h0Var2.n.mId)) {
                    str = str7;
                } else {
                    Variation variation2 = map2.get(h0Var2.n.mId);
                    variation2.getClass();
                    String str9 = variation2.mId;
                    SharedPreferences sharedPreferences4 = this.T;
                    if (sharedPreferences4 == null) {
                        Intrinsics.l(str8);
                        throw th2;
                    }
                    str = str7;
                    i0 i0VarX3 = Intrinsics.e(sharedPreferences4.getString("enable_addon_fix_on_cart", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), str) ? h0Var2.X3(str9) : h0Var2.W3(str9);
                    if (i0VarX3 != null) {
                        new b(h0Var2, z11 ? 1 : 0).a(0, i0VarX3);
                    }
                }
                str7 = str;
            }
            String str10 = str7;
            SharedPreferences sharedPreferences5 = this.T;
            if (sharedPreferences5 == null) {
                Intrinsics.l(str8);
                throw th2;
            }
            boolean zE = Intrinsics.e(sharedPreferences5.getString("enable_addon_fix_on_cart", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), str10);
            ObservableArrayList<in.swiggy.android.mvvm.base.a> observableArrayList3 = this.p;
            if (zE && (menuItemInCart = this.f43426h) != null && (map = menuItemInCart.mAddons) != null && !map.isEmpty()) {
                for (in.swiggy.android.mvvm.base.a aVar3 : observableArrayList3) {
                    if (aVar3 instanceof d) {
                        d dVar = (d) aVar3;
                        AddonGroup addonGroup = dVar.r;
                        if (map.containsKey(addonGroup.mId)) {
                            List<Addon> list = map.get(addonGroup.mId);
                            list.getClass();
                            for (Addon addon : list) {
                                if (!dVar.V3(addon.mId).f43415g.b) {
                                    new b(dVar, 0).a(0, dVar.V3(addon.mId));
                                }
                            }
                        }
                    }
                }
            }
            if (this.f43427i) {
                this.Y = false;
            }
            s4();
            if (!this.x.b) {
                observableField4.f(f4().getString(in.swiggy.android.dish.j.repeat_previous_customisation));
            }
            this.C0.f(f4().getString(in.swiggy.android.dish.j.customized_half_cut_view_customized_items));
            if (!this.G && (b0Var = this.y) != null && (observableBoolean = b0Var.f43405k) != null) {
                observableBoolean.f(z11);
            }
            Iterator it3 = observableArrayList3.iterator();
            loop5: while (true) {
                z3 = false;
                while (true) {
                    if (!it3.hasNext()) {
                        break loop5;
                    }
                    in.swiggy.android.mvvm.base.a aVar4 = (in.swiggy.android.mvvm.base.a) it3.next();
                    if (aVar4 instanceof d) {
                        d dVar2 = (d) aVar4;
                        if (z3 || dVar2.D.b) {
                            z3 = z11 ? 1 : 0;
                        }
                    }
                }
            }
            Iterator it4 = arrayList3.iterator();
            loop7: while (true) {
                while (true) {
                    if (!it4.hasNext()) {
                        break loop7;
                    }
                    z4 = (z4 || ((h0) it4.next()).s.b) ? z11 ? 1 : 0 : false;
                }
            }
            if (observableBoolean5.b || z4 || z3) {
                String str11 = (String) observableField5.b;
                ?? string6 = str11 != null ? StringsKt.u0(str11).toString() : th2;
                if (string6 == 0 || string6.length() == 0 || this.f43427i) {
                    z5 = false;
                } else {
                    z5 = z11 ? 1 : 0;
                }
            } else {
                z5 = false;
            }
            this.N.f(z5);
            if (z5) {
                j4().a(j4().q(this.z, "impression-customization-half-card-lottie", "pre_select_customiztion_lottie", "", ""));
            }
            j4().a(j4().q(this.z, "impression-customization-half-card", "item-customization", "", W3(this, 3)));
        } catch (JSONException e2) {
            in.swiggy.android.commons.utils.w.l("in.swiggy.android.dish.customisation.viewmodels.f0", e2);
        }
    }

    public final in.swiggy.android.analytics.interfaces.a j4() {
        in.swiggy.android.analytics.interfaces.a aVar = this.R;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("swiggyEventHandler");
        throw null;
    }

    public final boolean k4() {
        return this.f43428j != null && c4().mIsMealItem;
    }

    public final void l4() {
        this.Z.y();
        j4().d(j4().q(this.z, "click-customization-half-card-item", "close-button", "", W3(this, 4)));
        ICartService iCartService = this.H;
        if (iCartService == null || iCartService.getCustomizationSheetDismissCallback() == null) {
            return;
        }
        ICartService iCartService2 = this.H;
        if (iCartService2 == null) {
            Intrinsics.l("cartService");
            throw null;
        }
        iCartService2.getCustomizationSheetDismissCallback().f(true);
        ICartService iCartService3 = this.H;
        if (iCartService3 != null) {
            iCartService3.getCustomizationSheetDismissCallback().b();
        } else {
            Intrinsics.l("cartService");
            throw null;
        }
    }

    public final void m4(in.swiggy.android.customisationsheets.utils.b bVar) {
        this.f43429k = bVar;
    }

    @Override // in.swiggy.android.dish.customisation.viewmodels.g0
    public final void n2(h0 h0Var, i0 i0Var) {
        int i2;
        ObservableBoolean observableBoolean;
        h0Var.getClass();
        i0Var.getClass();
        LinkedHashMap linkedHashMap = this.n;
        if (linkedHashMap.containsKey(h0Var)) {
            i0 i0Var2 = (i0) linkedHashMap.get(h0Var);
            if (i0Var2 != null && (observableBoolean = i0Var2.f43450g) != null) {
                observableBoolean.f(false);
            }
            linkedHashMap.remove(h0Var);
        }
        i0Var.f43450g.f(true);
        linkedHashMap.put(h0Var, i0Var);
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i2 = 0;
                break;
            } else {
                if (Intrinsics.e(((h0) arrayList.get(i3)).n.mId, h0Var.n.mId)) {
                    i2 = i3 + 1;
                    break;
                }
                i3++;
            }
        }
        ObservableArrayList observableArrayList = this.o;
        if (observableArrayList.size() > i2) {
            observableArrayList.subList(i2, observableArrayList.size()).clear();
            q4(i2);
        } else {
            in.swiggy.android.apputils.c0 c0Var = this.V;
            if (c0Var == null) {
                Intrinsics.l("swiggyDataSourceHandler");
                throw null;
            }
            if (((Boolean) c0Var.f30307k.getF87262a()).booleanValue() && observableArrayList.size() >= i2) {
                q4(i2);
            }
        }
        CombinationalPricingModel combinationalPricingModel = (CombinationalPricingModel) c4().mVariantsV2.a().get(i4());
        if (combinationalPricingModel != null) {
            double dC = combinationalPricingModel.c();
            ObservableDouble observableDouble = this.r;
            observableDouble.e(dC);
            double d2 = combinationalPricingModel.d();
            ObservableDouble observableDouble2 = this.s;
            observableDouble2.e(d2);
            this.t.f(!(observableDouble.b == observableDouble2.b));
            s4();
        }
        U3(113);
    }

    public final void n4(Bundle bundle) {
        this.c0 = bundle;
    }

    public final void o4(ThemeType themeType) {
        themeType.getClass();
        this.f43424f = themeType;
    }

    public final void p4(h0 h0Var, i0 i0Var, boolean z, String str) {
        Variation variation = i0Var.f43449f;
        ObservableBoolean observableBoolean = i0Var.f43452i;
        ObservableBoolean observableBoolean2 = i0Var.f43455l;
        boolean z2 = false;
        if (!z) {
            observableBoolean.f(false);
            observableBoolean2.f(false);
            return;
        }
        CombinationalPricingModel combinationalPricingModel = (CombinationalPricingModel) c4().mVariantsV2.a().get(androidx.camera.camera2.internal.l.p(com.bumptech.glide.d.d0(str) ? str.concat("-") : "", h0Var.n.mId, "&", variation.mId));
        if (combinationalPricingModel != null) {
            i0Var.V3(combinationalPricingModel.b());
            if (combinationalPricingModel.mFinalPrice != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                double d2 = combinationalPricingModel.mPrice;
                if (variation != null) {
                    i0Var.f43454k.f(in.swiggy.android.dish.dishviewmodels.s.y(d2 / 100.0d));
                }
                observableBoolean2.f(this.t.b & (combinationalPricingModel.mFinalPrice < combinationalPricingModel.mPrice));
            }
        }
        boolean z3 = this.J ? i0Var.f43451h.b : true;
        if (combinationalPricingModel != null && z3) {
            z2 = true;
        }
        observableBoolean.f(z2);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x006b  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void q4(int i2) {
        LinkedHashMap linkedHashMap;
        in.swiggy.android.mvvm.base.a aVar;
        List<Variation> list;
        String str;
        Object obj;
        Variation variation;
        boolean z;
        boolean zEquals;
        Variation variation2;
        VariationIdentifier variationIdentifier;
        ObservableBoolean observableBoolean;
        ObservableArrayList observableArrayList;
        ObservableArrayList observableArrayList2;
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        String str2 = "&";
        ObservableBoolean observableBoolean2 = this.E;
        ObservableArrayList observableArrayList3 = this.o;
        if (i2 >= size) {
            CombinationalPricingModel combinationalPricingModel = (CombinationalPricingModel) c4().mVariantsV2.a().get(i4());
            ObservableArrayList observableArrayList4 = this.p;
            if (combinationalPricingModel != null) {
                double dC = combinationalPricingModel.c();
                ObservableDouble observableDouble = this.r;
                observableDouble.e(dC);
                double d2 = combinationalPricingModel.d();
                ObservableDouble observableDouble2 = this.s;
                observableDouble2.e(d2);
                this.t.f(!(observableDouble.b == observableDouble2.b));
                s4();
                ArrayList arrayListA = combinationalPricingModel.a();
                observableArrayList4.clear();
                this.f43430l.clear();
                this.f43431m.f(0);
                if (arrayListA.size() <= 0) {
                    observableArrayList = observableArrayList4;
                    observableArrayList2 = observableArrayList3;
                } else {
                    MenuItemInCart menuItemInCart = this.f43426h;
                    HashMap<String, List<Addon>> map = menuItemInCart != null ? menuItemInCart.mAddons : null;
                    d dVar = null;
                    for (AddonGroup addonGroup : c4().mAddonGroups) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Addon addon : addonGroup.mChoices) {
                            if (arrayListA.contains(addonGroup.mId + str2 + addon.mId)) {
                                arrayList2.add(addon);
                            }
                        }
                        if (arrayList2.size() > 0) {
                            ObservableArrayList observableArrayList5 = observableArrayList4;
                            AddonGroup addonGroup2 = new AddonGroup();
                            addonGroup2.mId = addonGroup.mId;
                            addonGroup2.mMaxAddons = addonGroup.mMaxAddons;
                            addonGroup2.mMinAddons = addonGroup.mMinAddons;
                            addonGroup2.mName = addonGroup.mName;
                            addonGroup2.mMaxFreeAddons = addonGroup.mMaxFreeAddons;
                            addonGroup2.mChoices = arrayList2;
                            addonGroup2.availabilityMessage = addonGroup.availabilityMessage;
                            ArrayList arrayList3 = arrayListA;
                            in.swiggy.android.mvvm.services.k kVarF4 = f4();
                            boolean z2 = this.J;
                            boolean z3 = this.K;
                            boolean zD0 = com.payu.otpparser.d.d0(a4());
                            boolean z4 = observableBoolean2.b;
                            in.swiggy.android.analytics.interfaces.a aVarJ4 = j4();
                            ObservableArrayList observableArrayList6 = observableArrayList3;
                            String strG4 = g4();
                            Restaurant restaurant = this.f43425g;
                            String str3 = str2;
                            d dVar2 = new d(addonGroup2, this, kVarF4, z2, z3, zD0, map, z4, aVarJ4, strG4, restaurant != null ? restaurant.dishStyle : null, Z3(), a4());
                            if (observableBoolean2.b && (!this.f43427i || !this.Y)) {
                                dVar2.Y3();
                            }
                            ObservableArrayList observableArrayList7 = dVar2.s;
                            if (!observableArrayList7.isEmpty()) {
                                observableArrayList5.add(dVar2);
                            }
                            if (this.f43427i && observableBoolean2.b) {
                                Collections.sort(observableArrayList7, new d2(26));
                            }
                            dVar = dVar2;
                            observableArrayList4 = observableArrayList5;
                            arrayListA = arrayList3;
                            str2 = str3;
                            observableArrayList3 = observableArrayList6;
                        }
                    }
                    observableArrayList = observableArrayList4;
                    observableArrayList2 = observableArrayList3;
                    if (dVar != null) {
                        dVar.v = Boolean.TRUE;
                    }
                }
            } else {
                observableArrayList = observableArrayList4;
                observableArrayList2 = observableArrayList3;
            }
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : observableArrayList2) {
                if (((in.swiggy.android.mvvm.base.a) obj2) instanceof d) {
                    arrayList4.add(obj2);
                }
            }
            ObservableArrayList observableArrayList8 = observableArrayList2;
            observableArrayList8.removeAll(arrayList4);
            observableArrayList8.addAll(observableArrayList);
            return;
        }
        String str4 = "&";
        int size2 = arrayList.size();
        int i3 = i2;
        while (true) {
            linkedHashMap = this.n;
            if (i3 >= size2) {
                break;
            }
            h0 h0Var = (h0) arrayList.get(i3);
            i0 i0Var = (i0) linkedHashMap.get(h0Var);
            if (i0Var != null && (observableBoolean = i0Var.f43450g) != null) {
                observableBoolean.f(false);
            }
            linkedHashMap.remove(h0Var);
            h0Var.o.clear();
            i3++;
        }
        h0 h0Var2 = (h0) arrayList.get(i2);
        ObservableArrayList observableArrayList9 = h0Var2.o;
        String strI4 = i4();
        T t = observableArrayList3.get(i2 - 1);
        t.getClass();
        h0 h0Var3 = (h0) t;
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        HashMap mapA = c4().mVariantsV2.a();
        mapA.getClass();
        arrayList5.addAll(androidx.camera.core.impl.utils.executor.i.u(strI4, mapA));
        if (arrayList5.size() > 0) {
            i0 i0Var2 = (i0) linkedHashMap.get(h0Var3);
            String strB = (i0Var2 == null || (variation2 = i0Var2.f43449f) == null || (variationIdentifier = variation2.mDependentVariation) == null) ? "" : variationIdentifier.b();
            boolean z5 = i2 + 1 == arrayList.size();
            Iterator it = arrayList5.iterator();
            while (it.hasNext()) {
                String str5 = (String) it.next();
                ObservableArrayList observableArrayList10 = h0Var2.p;
                observableArrayList10.getClass();
                Iterator it2 = observableArrayList10.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        it = it;
                        str = str4;
                        obj = null;
                        break;
                    }
                    Object next = it2.next();
                    in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) next;
                    Iterator it3 = it2;
                    if (aVar2 instanceof i0) {
                        String str6 = h0Var2.n.mId;
                        String str7 = ((i0) aVar2).f43449f.mId;
                        StringBuilder sb = new StringBuilder();
                        sb.append(str6);
                        str = str4;
                        sb.append(str);
                        sb.append(str7);
                        zEquals = sb.toString().equals(str5);
                    } else {
                        str = str4;
                        zEquals = false;
                    }
                    if (zEquals) {
                        obj = next;
                        break;
                    } else {
                        str4 = str;
                        it2 = it3;
                        it = it;
                    }
                }
                i0 i0Var3 = obj instanceof i0 ? (i0) obj : null;
                if (i0Var3 == null) {
                    str4 = str;
                } else {
                    Variation variation3 = i0Var3.f43449f;
                    str4 = str;
                    if (observableBoolean2.b) {
                        if (variation3 != null) {
                            variation = variation3;
                            z = variation3.getIsPreSelected();
                            if (z && !i0Var3.f43450g.b && linkedHashMap.containsKey(h0Var2) && !Intrinsics.e(linkedHashMap.get(h0Var2), i0Var3)) {
                                new b(h0Var2, 1).a(0, i0Var3);
                                this.F.f(true);
                            }
                        } else {
                            variation = variation3;
                        }
                        if (z) {
                            new b(h0Var2, 1).a(0, i0Var3);
                            this.F.f(true);
                        }
                    } else {
                        variation = variation3;
                    }
                    if (!this.K || MenuItem.VEG.equals(variation.e())) {
                        p4(h0Var2, i0Var3, z5, strI4);
                        arrayList6.add(i0Var3);
                        if (strB.equals(str5)) {
                            if (i0Var3.f43451h.b) {
                                n2(h0Var2, i0Var3);
                            } else {
                                in.swiggy.android.mvvm.base.a aVar3 = h0Var2.f43444j;
                                if ((aVar3 instanceof i0 ? (i0) aVar3 : null) != null) {
                                    i0 i0Var4 = aVar3 instanceof i0 ? (i0) aVar3 : null;
                                    i0Var4.getClass();
                                    n2(h0Var2, i0Var4);
                                }
                            }
                        }
                    }
                }
                it = it;
            }
        }
        if (this.J) {
            final yf yfVar = new yf(24);
            Collections.sort(arrayList6, new Comparator() { // from class: in.swiggy.android.dish.customisation.viewmodels.e0
                @Override // java.util.Comparator
                public final int compare(Object obj3, Object obj4) {
                    return ((Number) yfVar.invoke(obj3, obj4)).intValue();
                }
            });
            int size3 = arrayList6.size();
            for (int i4 = 0; i4 < size3; i4++) {
                Object obj3 = arrayList6.get(i4);
                obj3.getClass();
                if (!((i0) obj3).f43451h.b) {
                    arrayList6.add(i4, new in.swiggy.android.menucommons.viewmodel.e(f4().getString(in.swiggy.android.dish.j.unavailable_at_the_moment), true, false, TextColor.COLOR_HIGHLIGHT));
                    break;
                }
            }
        }
        ArrayList<String> arrayList7 = new ArrayList();
        if (c4().mVariantsV2 != null && c4().mVariantsV2.mVariantGroups != null && c4().mVariantsV2.mVariantGroups.size() >= 2) {
            List<VariantGroup> list2 = c4().mVariantsV2.mVariantGroups;
            list2.getClass();
            VariantGroup variantGroup = (VariantGroup) CollectionsKt.W(i2, list2);
            if (variantGroup != null && (list = variantGroup.mVariations) != null) {
                Iterator<T> it4 = list.iterator();
                while (it4.hasNext()) {
                    String str8 = ((Variation) it4.next()).mId;
                    if (str8 == null) {
                        str8 = "";
                    }
                    arrayList7.add(str8);
                }
            }
        }
        ArrayList arrayList8 = new ArrayList();
        for (String str9 : arrayList7) {
            str9.getClass();
            Iterator it5 = arrayList6.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    aVar = null;
                    break;
                }
                aVar = (in.swiggy.android.mvvm.base.a) it5.next();
                if ((aVar instanceof i0) && Intrinsics.e(((i0) aVar).f43449f.mId, str9)) {
                    break;
                }
            }
            if (aVar != null) {
                arrayList8.add(aVar);
            }
        }
        observableArrayList9.addAll(arrayList8);
        if (observableArrayList3.size() > i2) {
            observableArrayList3.remove(i2);
        }
        observableArrayList3.add(i2, h0Var2);
        q4(i2 + 1);
    }

    public final void r4(ICartService iCartService) {
        iCartService.getClass();
        this.H = iCartService;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:23:0x0153  */
    public final void s4() {
        boolean z = this.f43427i;
        ObservableField observableField = this.u;
        ObservableDouble observableDouble = this.s;
        ObservableDouble observableDouble2 = this.r;
        ObservableInt observableInt = this.C;
        if (!z || this.f43426h == null) {
            if (c4().isStrikeThrough.booleanValue()) {
                double d2 = observableDouble2.b;
                double d3 = observableInt.b;
                if (d2 * d3 < observableDouble.b * d3) {
                    String strD = f4().d(in.swiggy.android.dish.j.add_item_text, defpackage.w.m(in.swiggy.android.dish.dishviewmodels.s.q(observableDouble2.b * ((double) observableInt.b)), " ", in.swiggy.android.dish.dishviewmodels.s.q(observableDouble.b * ((double) observableInt.b))));
                    String strQ = in.swiggy.android.dish.dishviewmodels.s.q(observableDouble.b * ((double) observableInt.b));
                    SpannableString spannableString = new SpannableString(strD);
                    if (!TextUtils.isEmpty(strQ)) {
                        int iR = StringsKt.R(strD, strQ, 0, false, 6);
                        spannableString.setSpan(new StrikethroughSpan(), iR, strQ.length() + iR, 17);
                        in.swiggy.android.mvvm.services.k kVarF4 = f4();
                        Z3();
                        spannableString.setSpan(new ForegroundColorSpan(kVarF4.t(TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE.getColorAttr(), in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light)), iR, strQ.length() + iR, 18);
                    }
                    observableField.f(spannableString);
                } else {
                    observableField.f(SpannableString.valueOf(f4().d(in.swiggy.android.dish.j.add_item_text, in.swiggy.android.dish.dishviewmodels.s.q(observableDouble2.b * ((double) observableInt.b)))));
                }
            } else {
                observableField.f(SpannableString.valueOf(f4().d(in.swiggy.android.dish.j.add_item_text, in.swiggy.android.dish.dishviewmodels.s.q(observableDouble2.b * ((double) observableInt.b)))));
            }
        } else if (c4().isStrikeThrough.booleanValue()) {
            double d4 = observableDouble2.b;
            double d5 = observableInt.b;
            if (d4 * d5 < observableDouble.b * d5) {
                String strD2 = f4().d(in.swiggy.android.dish.j.update_item_text, defpackage.w.m(in.swiggy.android.dish.dishviewmodels.s.q(observableDouble2.b * ((double) observableInt.b)), " ", in.swiggy.android.dish.dishviewmodels.s.q(observableDouble.b * ((double) observableInt.b))));
                String strQ2 = in.swiggy.android.dish.dishviewmodels.s.q(observableDouble.b * ((double) observableInt.b));
                SpannableString spannableString2 = new SpannableString(strD2);
                if (!TextUtils.isEmpty(strQ2)) {
                    int iR2 = StringsKt.R(strD2, strQ2, 0, false, 6);
                    spannableString2.setSpan(new StrikethroughSpan(), iR2, strQ2.length() + iR2, 17);
                    in.swiggy.android.mvvm.services.k kVarF5 = f4();
                    Z3();
                    spannableString2.setSpan(new ForegroundColorSpan(kVarF5.t(TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE.getColorAttr(), in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light)), iR2, strQ2.length() + iR2, 18);
                }
                observableField.f(spannableString2);
            } else {
                observableField.f(SpannableString.valueOf(f4().d(in.swiggy.android.dish.j.update_item_text, in.swiggy.android.dish.dishviewmodels.s.q(observableDouble2.b * ((double) observableInt.b)))));
            }
        } else {
            observableField.f(SpannableString.valueOf(f4().d(in.swiggy.android.dish.j.update_item_text, in.swiggy.android.dish.dishviewmodels.s.q(observableDouble2.b * ((double) observableInt.b)))));
        }
        if (k4() && this.e1.b) {
            Lazy lazy = this.y1;
            if (lazy.isInitialized()) {
                ((in.swiggy.android.dish.customisation.utils.a) lazy.getF87262a()).a(observableInt.b, observableDouble2.b);
            }
        }
    }

    @Override // in.swiggy.android.dish.customisation.viewmodels.a0
    public final void z0() {
        this.Z.H(c4(), 1, null, c4().d(), "", this.f43425g);
        this.Z.y();
    }
}
