package in.swiggy.android.customisationsheets.sheets.viewmodels;

import android.os.Handler;
import android.text.SpannableString;
import android.text.style.StrikethroughSpan;
import androidx.camera.core.impl.utils.p;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w2;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.search.result.filters.j0;
import in.swiggy.android.composer.feature.customisationsheets.data.AddButtonClickType;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Addon;
import in.swiggy.android.tejas.commons.oldapi.models.menu.CustomisationCategory;
import in.swiggy.android.tejas.commons.oldapi.models.menu.DishCustomisation;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variation;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.oldapi.models.cart.m0;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes5.dex */
public final class k extends ViewModel {
    public io.reactivex.disposables.a A;
    public LambdaSubscriber B;
    public final ArrayList C;
    public final ObservableBoolean D;
    public final MutableLiveData E;
    public final MutableLiveData F;
    public final ObservableField G;
    public final ObservableBoolean H;
    public final ObservableField I;
    public boolean J;
    public int K;
    public boolean L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.customisationsheets.analytics.interfaces.a f39254a;
    public final in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f39255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public IFeatureFlags f39256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f39257e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.differentialapps.b f39258f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.commons.utils.a f39259g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.apputils.f f39260h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.customisationsheets.utils.b f39261i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f39262j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f39263k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f39264l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ThemeType f39265m;
    public boolean n;
    public in.swiggy.android.commonsFeature.interfaces.a o;
    public MenuItem p;
    public Restaurant q;
    public MenuItemInCart r;
    public boolean s;
    public in.swiggy.android.commonsFeature.interfaces.a t;
    public final ArrayList u;
    public final ObservableArrayList v;
    public final MutableLiveData w;
    public final MutableLiveData x;
    public final LinkedHashMap y;
    public final MutableLiveData z;

    public k(in.swiggy.android.customisationsheets.analytics.interfaces.a aVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar) {
        kVar.getClass();
        cVar.getClass();
        this.f39254a = aVar;
        this.b = kVar;
        this.f39255c = cVar;
        this.f39262j = new ObservableField();
        ThemeType themeType = ThemeType.DEFAULT;
        this.f39263k = new ObservableField(themeType);
        this.f39265m = themeType;
        this.u = new ArrayList();
        this.v = new ObservableArrayList();
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.w = mutableLiveData;
        this.x = mutableLiveData;
        this.y = new LinkedHashMap();
        this.z = new MutableLiveData(new SnapshotStateList());
        this.A = new io.reactivex.disposables.a();
        this.C = new ArrayList();
        this.D = new ObservableBoolean(false);
        this.E = new MutableLiveData();
        this.F = new MutableLiveData();
        this.G = new ObservableField(kVar.getString(in.swiggy.android.composer.d.your_customisations));
        this.H = new ObservableBoolean(false);
        this.I = new ObservableField(ButtonType.Positive);
        this.K = -1;
    }

    public final void J3() {
        in.swiggy.android.commonsFeature.interfaces.a aVar;
        ICartService iCartServiceR;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart;
        ICartService iCartServiceR2;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart2;
        ICartService iCartServiceR3;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart3;
        in.swiggy.android.commonsFeature.interfaces.a aVar2;
        ICartService iCartServiceR4;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart4;
        ICartService iCartServiceR5;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart5;
        ICartService iCartServiceR6;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart6;
        in.swiggy.android.commonsFeature.interfaces.a aVar3 = this.o;
        m0 m0VarO = (aVar3 == null || (iCartServiceR6 = aVar3.r()) == null || (cart6 = iCartServiceR6.getCart()) == null) ? null : cart6.o();
        Restaurant restaurant = this.q;
        m0 m0VarA = m0.a(m0VarO, restaurant != null ? restaurant.occasionDate : 0L);
        in.swiggy.android.composer.feature.customisationsheets.data.a aVar4 = (in.swiggy.android.composer.feature.customisationsheets.data.a) CollectionsKt.firstOrNull(this.C);
        int iIntValue = aVar4 != null ? ((Number) ((w2) aVar4.f37849c).getValue()).intValue() : 0;
        in.swiggy.android.commonsFeature.interfaces.a aVar5 = this.o;
        if (aVar5 != null && (iCartServiceR5 = aVar5.r()) != null && (cart5 = iCartServiceR5.getCart()) != null) {
            for (MenuItemInCart menuItemInCart : cart5.b0(this.p)) {
                in.swiggy.android.commonsFeature.interfaces.a aVar6 = this.o;
                if (aVar6 != null) {
                    aVar6.l(this.p, 0, menuItemInCart.mAddons, menuItemInCart.mVariants, menuItemInCart.n(), null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                }
            }
        }
        in.swiggy.android.commonsFeature.interfaces.a aVar7 = this.t;
        if (aVar7 != null && (iCartServiceR2 = aVar7.r()) != null && (cart2 = iCartServiceR2.getCart()) != null) {
            for (MenuItemInCart menuItemInCart2 : cart2.b0(this.p)) {
                in.swiggy.android.commonsFeature.interfaces.a aVar8 = this.o;
                if (aVar8 != null && (iCartServiceR3 = aVar8.r()) != null && (cart3 = iCartServiceR3.getCart()) != null && cart3.a() == 0 && (aVar2 = this.o) != null && (iCartServiceR4 = aVar2.r()) != null && (cart4 = iCartServiceR4.getCart()) != null) {
                    cart4.h(m0VarA);
                }
                in.swiggy.android.commonsFeature.interfaces.a aVar9 = this.o;
                if (aVar9 != null) {
                    aVar9.l(menuItemInCart2.m(), menuItemInCart2.p(), menuItemInCart2.mAddons, menuItemInCart2.mVariants, menuItemInCart2.n(), this.q, menuItemInCart2.k());
                }
                iIntValue = 0;
            }
        }
        int i2 = iIntValue;
        if (this.J && i2 > 0) {
            in.swiggy.android.commonsFeature.interfaces.a aVar10 = this.o;
            if (aVar10 != null && (iCartServiceR = aVar10.r()) != null && (cart = iCartServiceR.getCart()) != null) {
                cart.h(m0VarA);
            }
            MenuItemInCart menuItemInCart3 = this.r;
            if (menuItemInCart3 != null && (aVar = this.o) != null) {
                aVar.l(menuItemInCart3.m(), i2, menuItemInCart3.mAddons, menuItemInCart3.mVariants, menuItemInCart3.n(), this.q, menuItemInCart3.k());
            }
        }
        in.swiggy.android.customisationsheets.utils.b bVar = this.f39261i;
        if (bVar != null) {
            bVar.a();
        }
    }

    public final String K3() {
        try {
            in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
            Restaurant restaurant = this.q;
            Pair pair = new Pair(CollectionLinkProcessor.QUERY_PARAM_REST_ID, restaurant != null ? restaurant.mId : null);
            MenuItem menuItem = this.p;
            String strC = dVarA.c(p0.e(pair, new Pair("item_id", menuItem != null ? menuItem.mId : null), new Pair("veg_filter_applied", this.n ? "1" : "0")));
            strC.getClass();
            return strC;
        } catch (Exception unused) {
            return "";
        }
    }

    public final MutableLiveData L3() {
        return this.x;
    }

    public final in.swiggy.android.apputils.f M3() {
        in.swiggy.android.apputils.f fVar = this.f39260h;
        if (fVar != null) {
            return fVar;
        }
        Intrinsics.l("flowUtil");
        throw null;
    }

    public final io.reactivex.d N3(String str) {
        ICartService iCartServiceR;
        ICartService iCartServiceR2;
        if (M3().b.b) {
            in.swiggy.android.commonsFeature.interfaces.a aVar = this.o;
            if (aVar == null || (iCartServiceR2 = aVar.r()) == null) {
                return null;
            }
            return iCartServiceR2.subscribeDineoutItemChanged(str);
        }
        in.swiggy.android.commonsFeature.interfaces.a aVar2 = this.t;
        if (aVar2 == null || (iCartServiceR = aVar2.r()) == null) {
            return null;
        }
        return iCartServiceR.subscribeMenuItemChanged(str);
    }

    public final List O3() {
        ICartService iCartServiceR;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart;
        MenuItem menuItem = this.p;
        if (menuItem != null) {
            if (M3().b.b) {
                in.swiggy.android.commonsFeature.interfaces.a aVar = this.o;
                ICartService iCartServiceR2 = aVar != null ? aVar.r() : null;
                in.swiggy.android.repositories.cart.interfaces.cart.b dineoutCart = iCartServiceR2 != null ? iCartServiceR2.getDineoutCart() : null;
                if (dineoutCart != null) {
                    return ((in.swiggy.android.docart.cart.a) dineoutCart).d(menuItem);
                }
            } else {
                in.swiggy.android.commonsFeature.interfaces.a aVar2 = this.t;
                if (aVar2 != null && (iCartServiceR = aVar2.r()) != null && (cart = iCartServiceR.getCart()) != null) {
                    return cart.b0(menuItem);
                }
            }
        }
        return null;
    }

    public final MutableLiveData P3() {
        return this.E;
    }

    public final in.swiggy.android.analytics.interfaces.a Q3() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f39257e;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("swiggyEventHandler");
        throw null;
    }

    public final boolean R3() {
        if (((in.swiggy.android.commons.utils.contextservice.b) this.f39255c).r() == BusinessLine.Food) {
            in.swiggy.android.commons.utils.a aVar = this.f39259g;
            if (aVar == null) {
                Intrinsics.l("appBuildDetails");
                throw null;
            }
            if (com.bumptech.glide.d.g0(((in.swiggy.android.dependencyconfig.d) aVar).a()) && !M3().b.b) {
                IFeatureFlags iFeatureFlags = this.f39256d;
                if (iFeatureFlags == null) {
                    Intrinsics.l("featureFlags");
                    throw null;
                }
                String value = iFeatureFlags.getValue("xp_enable_customisation_half_card_instant_commit");
                if (value == null) {
                    value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                }
                if (com.facebook.appevents.j.O(value, false)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void S3() {
        MenuItemInCart menuItemInCart;
        O3();
        List<MenuItemInCart> listO3 = O3();
        LinkedHashMap linkedHashMap = this.y;
        if (listO3 != null) {
            for (MenuItemInCart menuItemInCart2 : listO3) {
                linkedHashMap.put(menuItemInCart2.i(), menuItemInCart2);
            }
        }
        if (linkedHashMap.isEmpty() && this.J && (menuItemInCart = this.r) != null) {
            linkedHashMap.put(menuItemInCart.i(), menuItemInCart);
            this.G.f(this.b.getString(in.swiggy.android.composer.d.add_qty_message));
        }
        T3();
    }

    /* JADX WARN: Code duplicated, block: B:171:0x041b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v46, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.util.List] */
    public final void T3() {
        ?? arrayList;
        boolean z;
        String str;
        Unit unit;
        String str2;
        boolean z2;
        boolean z3;
        boolean z4;
        ArrayList arrayList2 = this.u;
        boolean zIsEmpty = arrayList2.isEmpty();
        ArrayList arrayList3 = this.C;
        if (zIsEmpty) {
            arrayList2.addAll(arrayList3);
        }
        arrayList3.clear();
        List listO3 = O3();
        if (listO3 != null) {
            List list = listO3;
            arrayList = new ArrayList(b0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((MenuItemInCart) it.next()).i());
            }
        } else {
            arrayList = EmptyList.f87280a;
        }
        ?? r9 = arrayList;
        LinkedHashMap linkedHashMap = this.y;
        ArrayList arrayList4 = new ArrayList(linkedHashMap.size());
        Iterator it2 = linkedHashMap.entrySet().iterator();
        while (true) {
            String str3 = "featureFlags";
            boolean z5 = false;
            if (!it2.hasNext()) {
                arrayList3.addAll(arrayList4);
                boolean z6 = this.J;
                ObservableArrayList observableArrayList = this.v;
                if (!z6 || (z6 && arrayList3.size() != observableArrayList.size())) {
                    observableArrayList.clear();
                    int i2 = 0;
                    for (Object obj : arrayList3) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            a0.p();
                            throw null;
                        }
                        in.swiggy.android.composer.feature.customisationsheets.data.a aVar = (in.swiggy.android.composer.feature.customisationsheets.data.a) obj;
                        boolean z7 = i2 == arrayList3.size() + (-1);
                        boolean z8 = this.s;
                        IFeatureFlags iFeatureFlags = this.f39256d;
                        if (iFeatureFlags == null) {
                            Intrinsics.l("featureFlags");
                            throw null;
                        }
                        boolean z9 = this.J;
                        MenuItem menuItem = this.p;
                        boolean zY = menuItem != null ? menuItem.y() : false;
                        int i4 = this.K;
                        in.swiggy.android.differentialapps.b bVar = this.f39258f;
                        if (bVar == null) {
                            Intrinsics.l("differentialAppExperienceProvider");
                            throw null;
                        }
                        observableArrayList.add(new c(aVar, i2, z7, z8, this.w, iFeatureFlags, this.b, z9, zY, i4, bVar, this.f39265m));
                        i2 = i3;
                    }
                }
                ObservableBoolean observableBoolean = this.D;
                if (observableBoolean.b) {
                    z = true;
                } else {
                    arrayList2.getClass();
                    boolean z10 = arrayList2.size() == arrayList3.size();
                    if (arrayList2.size() == arrayList3.size()) {
                        z2 = true;
                        int i5 = 0;
                        for (Object obj2 : arrayList3) {
                            int i6 = i5 + 1;
                            if (i5 < 0) {
                                a0.p();
                                throw null;
                            }
                            z2 &= ((Number) ((w2) ((in.swiggy.android.composer.feature.customisationsheets.data.a) arrayList3.get(i5)).f37849c).getValue()).intValue() == ((Number) ((w2) ((in.swiggy.android.composer.feature.customisationsheets.data.a) arrayList2.get(i5)).f37849c).getValue()).intValue() && Intrinsics.e(((in.swiggy.android.composer.feature.customisationsheets.data.a) arrayList3.get(i5)).f37851e.b, ((in.swiggy.android.composer.feature.customisationsheets.data.a) arrayList2.get(i5)).f37851e.b) && Intrinsics.e(((in.swiggy.android.composer.feature.customisationsheets.data.a) arrayList3.get(i5)).f37848a, ((in.swiggy.android.composer.feature.customisationsheets.data.a) arrayList2.get(i5)).f37848a) && Intrinsics.e(((in.swiggy.android.composer.feature.customisationsheets.data.a) arrayList3.get(i5)).f37850d, ((in.swiggy.android.composer.feature.customisationsheets.data.a) arrayList2.get(i5)).f37850d);
                            i5 = i6;
                        }
                    } else {
                        z2 = true;
                    }
                    if ((z10 && z2) || arrayList2.isEmpty()) {
                        z = false;
                    } else {
                        z = true;
                    }
                }
                observableBoolean.f(z);
                SnapshotStateList snapshotStateList = new SnapshotStateList();
                snapshotStateList.addAll(arrayList3);
                this.z.setValue(snapshotStateList);
                int size = linkedHashMap.size();
                String str4 = "";
                MutableLiveData mutableLiveData = this.F;
                if (size != 1 || !this.J) {
                    MenuItem menuItem2 = this.p;
                    if (menuItem2 != null && (str = menuItem2.mName) != null) {
                        str4 = str;
                    }
                    mutableLiveData.setValue(str4);
                    return;
                }
                Iterator it3 = linkedHashMap.entrySet().iterator();
                if (it3.hasNext()) {
                    Map.Entry entry = (Map.Entry) it3.next();
                    double dL = ((MenuItemInCart) entry.getValue()).m().l();
                    if (!((MenuItemInCart) entry.getValue()).m().x()) {
                        dL += ((MenuItemInCart) entry.getValue()).j();
                    }
                    MenuItem menuItem3 = this.p;
                    if (menuItem3 != null && (str2 = menuItem3.mName) != null) {
                        str4 = str2;
                    }
                    mutableLiveData.setValue(str4 + " • " + s.q(s.a0(dL)));
                    unit = Unit.f87273a;
                } else {
                    unit = null;
                }
                if (unit != null) {
                    return;
                }
                com.google.gson.internal.c.u("No element of the map was transformed to a non-null value.");
                return;
            }
            Map.Entry entry2 = (Map.Entry) it2.next();
            String strV = in.swiggy.android.widget.griddishfirst.view.di.a.v((MenuItemInCart) entry2.getValue());
            if (strV.length() == 0) {
                strV = this.b.getString(in.swiggy.android.customisationsheets.f.no_customisations_added);
            }
            String str5 = strV;
            MenuItemInCart menuItemInCart = (MenuItemInCart) entry2.getValue();
            menuItemInCart.getClass();
            String string = StringsKt.u0(CollectionsKt.b0(StringsKt__StringsKt.split$default(in.swiggy.android.widget.griddishfirst.view.di.a.v(menuItemInCart), new String[]{", "}, false, 0, 6, null), " • ", null, null, null, 62)).toString();
            SpannableString spannableString = new SpannableString(string);
            Map<String, Variation> map = menuItemInCart.mVariants;
            if (map != null) {
                for (Variation variation : map.values()) {
                    String str6 = variation.mName;
                    if (str6 != null) {
                        String str7 = str3;
                        if (!variation.getIsAvailable()) {
                            int iR = StringsKt.R(string, str6, z5 ? 1 : 0, z5, 6);
                            spannableString.setSpan(new StrikethroughSpan(), iR, str6.length() + iR, 33);
                        }
                        str3 = str7;
                        z5 = false;
                    }
                }
            }
            String str8 = str3;
            HashMap<String, List<Addon>> map2 = menuItemInCart.mAddons;
            if (map2 != null) {
                Iterator<List<Addon>> it4 = map2.values().iterator();
                while (it4.hasNext()) {
                    for (Addon addon : it4.next()) {
                        String str9 = addon.mName;
                        if (str9 != null && !addon.isAvailable) {
                            int iR2 = StringsKt.R(string, str9, 0, false, 6);
                            spannableString.setSpan(new StrikethroughSpan(), iR2, str9.length() + iR2, 33);
                        }
                    }
                }
            }
            h1 h1VarP = t.p(Integer.valueOf(r9.contains(entry2.getKey()) ? ((MenuItemInCart) entry2.getValue()).p() : 0));
            String str10 = (String) entry2.getKey();
            IFeatureFlags iFeatureFlags2 = this.f39256d;
            if (iFeatureFlags2 == null) {
                Intrinsics.l(str8);
                throw null;
            }
            ObservableField observableField = new ObservableField(com.payu.otpparser.d.d0(iFeatureFlags2) ? m.Q(s.s(((MenuItemInCart) entry2.getValue()).l())) : m.Q(s.q(((MenuItemInCart) entry2.getValue()).l())));
            boolean zD = in.swiggy.android.widget.griddishfirst.view.di.a.D((MenuItemInCart) entry2.getValue());
            MenuItemInCart menuItemInCart2 = (MenuItemInCart) entry2.getValue();
            menuItemInCart2.getClass();
            Map<String, Variation> map3 = menuItemInCart2.mVariants;
            if (map3 != null) {
                z3 = true;
                for (Variation variation2 : map3.values()) {
                    if (variation2.mName != null && !variation2.getIsAvailable()) {
                        z3 = false;
                    }
                }
            } else {
                z3 = true;
            }
            HashMap<String, List<Addon>> map4 = menuItemInCart2.mAddons;
            if (map4 != null) {
                Iterator<List<Addon>> it5 = map4.values().iterator();
                while (it5.hasNext()) {
                    for (Addon addon2 : it5.next()) {
                        if (addon2.mName != null && !addon2.isAvailable) {
                            z3 = false;
                        }
                    }
                }
            }
            boolean z11 = z3;
            IndividualItemsBottomSheetViewModel$mapMenuItemInCartToIndividualList$1$2 individualItemsBottomSheetViewModel$mapMenuItemInCartToIndividualList$1$2 = new IndividualItemsBottomSheetViewModel$mapMenuItemInCartToIndividualList$1$2(0, this, k.class, "sendClickEventForOnEditItemClicked", "sendClickEventForOnEditItemClicked()V", 0);
            MenuItemInCart menuItemInCart3 = (MenuItemInCart) entry2.getValue();
            menuItemInCart3.getClass();
            ArrayList arrayList5 = new ArrayList();
            Map<String, Variation> map5 = menuItemInCart3.mVariants;
            if (map5 != null) {
                Iterator<Variation> it6 = map5.values().iterator();
                while (it6.hasNext()) {
                    arrayList5.add(it6.next().e());
                }
            }
            HashMap<String, List<Addon>> map6 = menuItemInCart3.mAddons;
            if (map6 != null) {
                Iterator<List<Addon>> it7 = map6.values().iterator();
                while (it7.hasNext()) {
                    Iterator<Addon> it8 = it7.next().iterator();
                    while (it8.hasNext()) {
                        String strB = it8.next().b();
                        strB.getClass();
                        arrayList5.add(strB);
                    }
                }
            }
            if (arrayList5.isEmpty()) {
                z4 = true;
            } else {
                if (!arrayList5.isEmpty()) {
                    Iterator it9 = arrayList5.iterator();
                    while (true) {
                        if (it9.hasNext()) {
                            if (!Intrinsics.e((String) it9.next(), MenuItem.NOT_APPLICABLE)) {
                                z4 = true;
                            }
                        }
                    }
                }
                z4 = false;
            }
            arrayList4.add(new in.swiggy.android.composer.feature.customisationsheets.data.a(str5, spannableString, h1VarP, str10, observableField, zD, z11, individualItemsBottomSheetViewModel$mapMenuItemInCartToIndividualList$1$2, z4));
        }
    }

    public final void U3(final int i2, AddButtonClickType addButtonClickType, int i3) {
        ICartService iCartServiceR;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart;
        in.swiggy.android.repositories.cart.interfaces.b bVar;
        ICartService iCartServiceR2;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart2;
        ICartService iCartServiceR3;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart3;
        addButtonClickType.getClass();
        if (this.L) {
            return;
        }
        final int i4 = 0;
        final int i5 = 1;
        boolean z = R3() && addButtonClickType != AddButtonClickType.ChangeQuantity;
        f fVar = new f(addButtonClickType, this, i2, i3, z);
        this.L = true;
        new Handler().postDelayed(new in.swiggy.android.commonsui.swipeslider.e(this, 4), 200L);
        this.A.dispose();
        this.A = new io.reactivex.disposables.a();
        in.swiggy.android.commonsFeature.interfaces.a aVar = this.t;
        MenuItem menuItem = this.p;
        if (aVar != null && menuItem != null) {
            String str = menuItem.mId;
            str.getClass();
            io.reactivex.d dVarN3 = N3(str);
            if (dVarN3 != null) {
                this.A.b(dVarN3.i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.commonsui.utils.dls.f(fVar, 6), new in.swiggy.android.commonsui.utils.dls.f(new e(this, 1), 7)));
            }
        }
        ArrayList arrayList = this.C;
        String str2 = ((in.swiggy.android.composer.feature.customisationsheets.data.a) arrayList.get(i2)).f37850d;
        final int iIntValue = ((Number) ((w2) ((in.swiggy.android.composer.feature.customisationsheets.data.a) arrayList.get(i2)).f37849c).getValue()).intValue();
        AddButtonClickType addButtonClickType2 = AddButtonClickType.ChangeQuantity;
        ObservableBoolean observableBoolean = this.H;
        LinkedHashMap linkedHashMap = this.y;
        if (addButtonClickType == addButtonClickType2) {
            observableBoolean.f(true);
            in.swiggy.android.commonsFeature.interfaces.a aVar2 = this.t;
            if (aVar2 != null && (iCartServiceR3 = aVar2.r()) != null && (cart3 = iCartServiceR3.getCart()) != null) {
                cart3.e0((MenuItemInCart) linkedHashMap.get(str2), i3);
            }
        } else {
            if (addButtonClickType == AddButtonClickType.Increment) {
                observableBoolean.f(true);
                MenuItemInCart menuItemInCart = (MenuItemInCart) linkedHashMap.get(str2);
                if (menuItemInCart != null) {
                    if (M3().b.b) {
                        in.swiggy.android.commonsFeature.interfaces.a aVar3 = this.o;
                        ICartService iCartServiceR4 = aVar3 != null ? aVar3.r() : null;
                        bVar = iCartServiceR4 instanceof in.swiggy.android.repositories.cart.interfaces.b ? (in.swiggy.android.repositories.cart.interfaces.b) iCartServiceR4 : null;
                        if (bVar != null) {
                            bVar.incrementQuantityForMenuItemFromCart(menuItemInCart);
                        }
                    } else {
                        in.swiggy.android.commonsFeature.interfaces.a aVar4 = this.t;
                        if (aVar4 != null && (iCartServiceR2 = aVar4.r()) != null && (cart2 = iCartServiceR2.getCart()) != null) {
                            cart2.incrementQuantityForMenuItemFromCart(menuItemInCart);
                        }
                    }
                }
                String str3 = this.f39264l;
                MenuItem menuItem2 = this.p;
                Function2 function2 = new Function2(this) { // from class: in.swiggy.android.customisationsheets.sheets.viewmodels.g
                    public final /* synthetic */ k b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        String str4;
                        String str5;
                        int i6 = i4;
                        String str6 = "";
                        int i7 = i2;
                        int i8 = iIntValue;
                        k kVar = this.b;
                        switch (i6) {
                            case 0:
                                String str7 = (String) obj;
                                MenuItem menuItem3 = (MenuItem) obj2;
                                str7.getClass();
                                menuItem3.getClass();
                                in.swiggy.android.customisationsheets.analytics.interfaces.a aVar5 = kVar.f39254a;
                                String str8 = menuItem3.mId;
                                str8.getClass();
                                int i9 = i8 + 1;
                                List listA = ((in.swiggy.android.composer.feature.customisationsheets.data.a) kVar.C.get(i7)).a();
                                Restaurant restaurant = kVar.q;
                                if (restaurant != null && (str4 = restaurant.mId) != null) {
                                    str6 = str4;
                                }
                                aVar5.getClass();
                                listA.getClass();
                                JSONArray jSONArray = new JSONArray();
                                Iterator it = listA.iterator();
                                while (it.hasNext()) {
                                    jSONArray.put((String) it.next());
                                }
                                aVar5.f39206a.d(aVar5.f39206a.f(i9, str7, "click-customize-item-increment", str8, in.swiggy.android.customisationsheets.analytics.interfaces.a.h(jSONArray, str7, str6)));
                                break;
                            default:
                                String str9 = (String) obj;
                                MenuItem menuItem4 = (MenuItem) obj2;
                                str9.getClass();
                                menuItem4.getClass();
                                in.swiggy.android.customisationsheets.analytics.interfaces.a aVar6 = kVar.f39254a;
                                String str10 = menuItem4.mId;
                                str10.getClass();
                                int i10 = i8 - 1;
                                List listA2 = ((in.swiggy.android.composer.feature.customisationsheets.data.a) kVar.C.get(i7)).a();
                                Restaurant restaurant2 = kVar.q;
                                if (restaurant2 != null && (str5 = restaurant2.mId) != null) {
                                    str6 = str5;
                                }
                                aVar6.getClass();
                                listA2.getClass();
                                JSONArray jSONArray2 = new JSONArray();
                                Iterator it2 = listA2.iterator();
                                while (it2.hasNext()) {
                                    jSONArray2.put((String) it2.next());
                                }
                                aVar6.f39206a.d(aVar6.f39206a.f(i10, str9, "click-customize-item-decrement", str10, in.swiggy.android.customisationsheets.analytics.interfaces.a.h(jSONArray2, str9, str6)));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                if (str3 != null && menuItem2 != null) {
                    function2.invoke(str3, menuItem2);
                }
            } else {
                MenuItemInCart menuItemInCart2 = (MenuItemInCart) linkedHashMap.get(str2);
                if (menuItemInCart2 != null) {
                    if (M3().b.b) {
                        in.swiggy.android.commonsFeature.interfaces.a aVar5 = this.o;
                        ICartService iCartServiceR5 = aVar5 != null ? aVar5.r() : null;
                        bVar = iCartServiceR5 instanceof in.swiggy.android.repositories.cart.interfaces.b ? (in.swiggy.android.repositories.cart.interfaces.b) iCartServiceR5 : null;
                        if (bVar != null) {
                            bVar.decrementQuantityForMenuItemFromCart(menuItemInCart2);
                        }
                    } else {
                        in.swiggy.android.commonsFeature.interfaces.a aVar6 = this.t;
                        if (aVar6 != null && (iCartServiceR = aVar6.r()) != null && (cart = iCartServiceR.getCart()) != null) {
                            cart.decrementQuantityForMenuItemFromCart(menuItemInCart2);
                        }
                    }
                }
                c4();
                String str4 = this.f39264l;
                MenuItem menuItem3 = this.p;
                Function2 function3 = new Function2(this) { // from class: in.swiggy.android.customisationsheets.sheets.viewmodels.g
                    public final /* synthetic */ k b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        String str5;
                        String str6;
                        int i6 = i5;
                        String str7 = "";
                        int i7 = i2;
                        int i8 = iIntValue;
                        k kVar = this.b;
                        switch (i6) {
                            case 0:
                                String str8 = (String) obj;
                                MenuItem menuItem4 = (MenuItem) obj2;
                                str8.getClass();
                                menuItem4.getClass();
                                in.swiggy.android.customisationsheets.analytics.interfaces.a aVar7 = kVar.f39254a;
                                String str9 = menuItem4.mId;
                                str9.getClass();
                                int i9 = i8 + 1;
                                List listA = ((in.swiggy.android.composer.feature.customisationsheets.data.a) kVar.C.get(i7)).a();
                                Restaurant restaurant = kVar.q;
                                if (restaurant != null && (str5 = restaurant.mId) != null) {
                                    str7 = str5;
                                }
                                aVar7.getClass();
                                listA.getClass();
                                JSONArray jSONArray = new JSONArray();
                                Iterator it = listA.iterator();
                                while (it.hasNext()) {
                                    jSONArray.put((String) it.next());
                                }
                                aVar7.f39206a.d(aVar7.f39206a.f(i9, str8, "click-customize-item-increment", str9, in.swiggy.android.customisationsheets.analytics.interfaces.a.h(jSONArray, str8, str7)));
                                break;
                            default:
                                String str10 = (String) obj;
                                MenuItem menuItem5 = (MenuItem) obj2;
                                str10.getClass();
                                menuItem5.getClass();
                                in.swiggy.android.customisationsheets.analytics.interfaces.a aVar8 = kVar.f39254a;
                                String str11 = menuItem5.mId;
                                str11.getClass();
                                int i10 = i8 - 1;
                                List listA2 = ((in.swiggy.android.composer.feature.customisationsheets.data.a) kVar.C.get(i7)).a();
                                Restaurant restaurant2 = kVar.q;
                                if (restaurant2 != null && (str6 = restaurant2.mId) != null) {
                                    str7 = str6;
                                }
                                aVar8.getClass();
                                listA2.getClass();
                                JSONArray jSONArray2 = new JSONArray();
                                Iterator it2 = listA2.iterator();
                                while (it2.hasNext()) {
                                    jSONArray2.put((String) it2.next());
                                }
                                aVar8.f39206a.d(aVar8.f39206a.f(i10, str10, "click-customize-item-decrement", str11, in.swiggy.android.customisationsheets.analytics.interfaces.a.h(jSONArray2, str10, str7)));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                if (str4 != null && menuItem3 != null) {
                    function3.invoke(str4, menuItem3);
                }
            }
        }
        if (addButtonClickType == addButtonClickType2) {
            S3();
            return;
        }
        ObservableBoolean observableBoolean2 = this.D;
        if (z) {
            observableBoolean2.f(false);
        } else {
            observableBoolean2.f(true);
        }
    }

    public final void V3() {
        String str = this.f39264l;
        MenuItem menuItem = this.p;
        d dVar = new d(this, 0);
        if (str == null || menuItem == null) {
            return;
        }
        dVar.invoke(str, menuItem);
    }

    public final void W3() {
        ArrayList arrayList = this.C;
        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((in.swiggy.android.composer.feature.customisationsheets.data.a) it.next()).a());
        }
        List listE0 = CollectionsKt.E0(arrayList2);
        String str = this.f39264l;
        MenuItem menuItem = this.p;
        j0 j0Var = new j0(29, this, listE0);
        if (str != null && menuItem != null) {
            j0Var.invoke(str, menuItem);
        }
        if (this.s) {
            Q3().a(Q3().q(Intrinsics.e(this.f39264l, "MenuFragmentV4") ? "menu" : this.f39264l, "impression-customization-previously-ordered-half-card", "", "", K3()));
        }
    }

    public final void X3(in.swiggy.android.customisationsheets.utils.b bVar) {
        this.f39261i = bVar;
    }

    public final void Y3(in.swiggy.android.commonsFeature.interfaces.a aVar) {
        this.o = aVar;
    }

    public final void Z3(in.swiggy.android.commonsFeature.interfaces.a aVar) {
        this.t = aVar;
    }

    public final void a4(MenuItem menuItem) {
        this.p = menuItem;
    }

    public final void b4(MenuItemInCart menuItemInCart) {
        this.r = menuItemInCart;
    }

    public final void c4() {
        List listO3 = O3();
        boolean z = false;
        if (listO3 != null) {
            Iterator it = listO3.iterator();
            while (it.hasNext()) {
                if (((MenuItemInCart) it.next()).p() > 0) {
                    z = true;
                }
            }
        }
        this.H.f(z);
    }

    public final void d4(boolean z) {
        this.s = z;
    }

    public final void e4(Restaurant restaurant) {
        this.q = restaurant;
    }

    public final void f4(String str) {
        this.f39264l = str;
    }

    public final void g4(ThemeType themeType) {
        themeType.getClass();
        this.f39265m = themeType;
    }

    public final void h4(boolean z) {
        this.n = z;
    }

    public final void i4() {
        ICartService iCartServiceR;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart;
        List<CustomisationCategory> list;
        CustomisationCategory customisationCategory;
        in.swiggy.android.commonsFeature.interfaces.a aVar = this.t;
        if (aVar != null) {
            aVar.r().wipe();
            if (!this.s) {
                in.swiggy.android.commonsFeature.interfaces.a aVar2 = this.o;
                if (aVar2 == null || (iCartServiceR = aVar2.r()) == null || (cart = iCartServiceR.getCart()) == null) {
                    return;
                }
                for (MenuItemInCart menuItemInCart : cart.b0(this.p)) {
                    aVar.l(menuItemInCart.m(), menuItemInCart.p(), menuItemInCart.mAddons, menuItemInCart.mVariants, menuItemInCart.n(), this.q, menuItemInCart.k());
                }
                return;
            }
            this.v.clear();
            MenuItem menuItem = this.p;
            if (menuItem == null || (list = menuItem.customisationCategory) == null || (customisationCategory = (CustomisationCategory) CollectionsKt.firstOrNull(list)) == null) {
                return;
            }
            this.G.f(customisationCategory.getTitle());
            this.H.f(customisationCategory.getData().size() == 1);
            int size = customisationCategory.getData().size();
            List<DishCustomisation> data = customisationCategory.getData();
            if (data != null) {
                for (DishCustomisation dishCustomisation : data) {
                    dishCustomisation.getClass();
                    MenuItem menuItem2 = (MenuItem) m.t().a(this.p.toString(), MenuItem.class);
                    if (menuItem2.x()) {
                        menuItem2.variantsV2PriceInRupees = Double.valueOf(dishCustomisation.getPrice() / 100.0d);
                    }
                    if (size == 1) {
                        in.swiggy.android.commonsFeature.interfaces.a aVar3 = this.t;
                        if (aVar3 != null) {
                            aVar3.l(menuItem2, size, p.E(this.p, dishCustomisation), p.F(this.p, dishCustomisation), "", this.q, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                        }
                    } else {
                        MenuItemInCart menuItemInCart2 = new MenuItemInCart();
                        menuItemInCart2.v(menuItem2);
                        menuItemInCart2.x(1);
                        menuItemInCart2.y(p.E(this.p, dishCustomisation));
                        menuItemInCart2.z(p.F(this.p, dishCustomisation));
                        menuItemInCart2.w("");
                        this.y.put(menuItemInCart2.i(), menuItemInCart2);
                    }
                }
            }
            S3();
        }
    }

    public final void init() {
        ThemeType themeType;
        String str;
        if (this.f39258f == null) {
            Intrinsics.l("differentialAppExperienceProvider");
            throw null;
        }
        this.f39262j.f(null);
        if (this.f39265m == ThemeType.GOURMET_DARK) {
            themeType = ThemeType.DARK;
        } else {
            if (this.f39258f == null) {
                Intrinsics.l("differentialAppExperienceProvider");
                throw null;
            }
            themeType = ThemeType.DEFAULT;
        }
        this.f39263k.f(themeType);
        Restaurant restaurant = this.q;
        this.J = restaurant != null ? restaurant.enableBulkEditQuantity : false;
        this.E.setValue(Integer.valueOf((int) (((double) ((in.swiggy.android.commons.utils.contextservice.b) this.f39255c).b.c()) * 0.8d)));
        MenuItem menuItem = this.p;
        if (menuItem == null || (str = menuItem.mName) == null) {
            str = "";
        }
        this.F.setValue(str);
        in.swiggy.android.commons.utils.a aVar = this.f39259g;
        if (aVar == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar).a())) {
            this.I.f(ButtonType.Primary);
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.A.dispose();
    }
}
