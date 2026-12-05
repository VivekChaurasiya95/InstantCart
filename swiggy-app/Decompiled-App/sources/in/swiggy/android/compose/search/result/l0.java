package in.swiggy.android.compose.search.result;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.layout.s1;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.node.c1;
import androidx.compose.ui.platform.f2;
import androidx.compose.ui.platform.j1;
import androidx.databinding.ObservableInt;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.compose.search.core.f1;
import in.swiggy.android.compose.search.result.filters.r0;
import in.swiggy.android.compose.search.result.filters.t0;
import in.swiggy.android.compose.search.result.overlays.q0;
import in.swiggy.android.compose.search.result.overlays.s0;
import in.swiggy.android.dagger.s9;
import in.swiggy.android.discovery.fragment.DiscoveryFragment;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.typography.TextAppearanceSpanCompat;
import in.swiggy.android.mndutils.navigation.c4;
import in.swiggy.android.searchutils.marketplace.MarketPlaces;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.feature.listing.marketplace.model.MarketPlace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class l0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36902a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f36903c;

    public /* synthetic */ l0(int i2, Object obj, Object obj2) {
        this.f36902a = i2;
        this.b = obj;
        this.f36903c = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        b0 b0Var;
        int i2 = this.f36902a;
        float fFloatValue = 1.0f;
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        int i3 = 0;
        Object obj2 = this.f36903c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                n0 n0Var = (n0) obj3;
                in.swiggy.android.commonapp.search.compose.result.overlays.g gVar = (in.swiggy.android.commonapp.search.compose.result.overlays.g) obj2;
                z zVar = (z) obj;
                zVar.getClass();
                f1 f1Var = (f1) n0Var.o.getValue();
                f0 f0Var = f1Var.f36101g;
                if (f0Var != null && (b0Var = f0Var.f36592c) != null) {
                    n0Var.f36930d.a(true);
                    String str = f1Var.f36096a.f36156a;
                    SearchRoute searchRoute = gVar.f31630c;
                    str.getClass();
                    AppCompatActivity appCompatActivity = gVar.f31629a;
                    if (!appCompatActivity.isFinishing() && !appCompatActivity.isDestroyed() && appCompatActivity.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)) {
                        MarketPlace marketPlace = new MarketPlace(zVar.f37215a, zVar.b);
                        if (marketPlace.equals(MarketPlaces.INSTAMART.getMarketplace()) && com.facebook.appevents.j.O(gVar.f31632e.getValue("navigate_to_im_srp_from_gs"), true)) {
                            in.swiggy.android.listingkit.interfaces.k.v(gVar.b, "deeplink", "swiggy://stores/instamart/search?query=".concat(str), null, 4);
                        } else {
                            Bundle bundle = new Bundle();
                            bundle.putString("query", b0Var.f36559a);
                            bundle.putString("screenSource", "food");
                            bundle.putString("randomTrackingId", b0Var.f36561d);
                            bundle.putString("submitAction", b0Var.f36562e);
                            bundle.putString("marketplace", kotlinx.serialization.json.b.f88604d.d(MarketPlace.INSTANCE.serializer(), marketPlace));
                            bundle.putBoolean("is_pre_search_xp_enabled", searchRoute.f34588e);
                            bundle.putString("launchReferrer", searchRoute.f34586c);
                            String str2 = b0Var.o;
                            if (str2 != null) {
                                bundle.putString("trySpellCorrection", str2);
                            }
                            String str3 = b0Var.p;
                            if (str3 != null) {
                                bundle.putString("category", str3);
                            }
                            String str4 = b0Var.q;
                            if (str4 != null) {
                                bundle.putString("searchOperation", str4);
                            }
                            appCompatActivity.startActivity(org.slf4j.helpers.g.q(appCompatActivity, org.slf4j.helpers.g.r(appCompatActivity, bundle), gVar.f31631d));
                        }
                    }
                }
                return Unit.f87273a;
            case 1:
                t0 t0Var = (t0) obj3;
                h1 h1Var = (h1) obj2;
                ((androidx.compose.runtime.d0) obj).getClass();
                Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                String str5 = t0Var.b;
                if (str5.length() > 0) {
                    t0Var.f36836j.b.R(str5, new com.google.net.cronet.okhttptransport.b(ref$BooleanRef, h1Var));
                }
                return new r0(ref$BooleanRef, 0);
            case 2:
                in.swiggy.android.compose.search.result.overlays.p pVar = (in.swiggy.android.compose.search.result.overlays.p) obj3;
                androidx.compose.ui.semantics.b0 b0Var2 = (androidx.compose.ui.semantics.b0) obj;
                b0Var2.getClass();
                androidx.compose.ui.semantics.y.h(b0Var2, pVar.f37100a);
                androidx.compose.ui.semantics.y.m(b0Var2, pVar.f37101c);
                androidx.compose.ui.semantics.y.l(b0Var2, 3);
                androidx.compose.ui.semantics.y.e(b0Var2, null, new androidx.compose.foundation.lazy.o(19, (h1) obj2));
                return Unit.f87273a;
            case 3:
                s0 s0Var = (s0) obj2;
                float f3 = s0Var.n;
                w0 w0Var = (w0) obj;
                w0Var.getClass();
                w0Var.b(((in.swiggy.android.compose.search.result.overlays.q) obj3).f37121m ? s0Var.b : s0Var.f37143m);
                w0Var.o(f3);
                w0Var.t(f3);
                return Unit.f87273a;
            case 4:
                in.swiggy.android.compose.search.result.overlays.q qVar = (in.swiggy.android.compose.search.result.overlays.q) obj3;
                ((androidx.compose.runtime.d0) obj).getClass();
                Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
                ref$BooleanRef2.f87424a = true;
                qVar.p.b.R(qVar.f37119k, new in.swiggy.android.mndutils.m(16, ref$BooleanRef2, (h1) obj2));
                return new r0(ref$BooleanRef2, 1);
            case 5:
                ArrayList arrayList = (ArrayList) obj2;
                s1 s1Var = (s1) obj;
                s1Var.getClass();
                for (Object obj4 : (ArrayList) obj3) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    Object obj5 = arrayList.get(i3);
                    obj5.getClass();
                    Pair pair = (Pair) obj5;
                    s1.k(s1Var, (t1) obj4, ((Number) pair.f87263a).intValue(), ((Number) pair.b).intValue());
                    i3 = i4;
                }
                return Unit.f87273a;
            case 6:
                in.swiggy.android.compose.search.result.veg.f fVar = (in.swiggy.android.compose.search.result.veg.f) obj3;
                androidx.compose.animation.core.b bVar = (androidx.compose.animation.core.b) obj2;
                w0 w0Var2 = (w0) obj;
                w0Var2.getClass();
                if (!fVar.f37194a) {
                    fFloatValue = 0.0f;
                } else if (!fVar.f37198f) {
                    fFloatValue = ((Number) bVar.d()).floatValue();
                }
                w0Var2.b(fFloatValue);
                return Unit.f87273a;
            case 7:
                in.swiggy.android.compose.search.result.veg.f fVar2 = (in.swiggy.android.compose.search.result.veg.f) obj3;
                Function0 function0 = (Function0) obj2;
                androidx.compose.ui.semantics.b0 b0Var3 = (androidx.compose.ui.semantics.b0) obj;
                b0Var3.getClass();
                if (fVar2.f37194a) {
                    androidx.compose.ui.semantics.y.h(b0Var3, fVar2.b);
                    androidx.compose.ui.semantics.y.e(b0Var3, fVar2.f37195c, new in.swiggy.android.accounts.components.ui.screen.d(9, function0));
                }
                return Unit.f87273a;
            case 8:
                androidx.compose.ui.node.h0 h0Var = (androidx.compose.ui.node.h0) obj;
                h0Var.getClass();
                h0Var.a();
                androidx.compose.ui.graphics.drawscope.b bVar2 = h0Var.f7814a;
                float fS = bVar2.S(1.0f);
                float f4 = fS / 2.0f;
                long jC = androidx.compose.ui.graphics.a0.c(((int) (((Number) ((androidx.compose.animation.core.b) obj2).d()).floatValue() * 255.0f)) / 255.0f, ((in.swiggy.android.dls.compose.theme.w) obj3).k(), 14);
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L);
                long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (bVar2.h() & 4294967295L)) - fS)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (bVar2.h() >> 32)) - fS)) << 32);
                float fV0 = h0Var.v0(12.0f) - f4;
                if (fV0 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    f2 = fV0;
                }
                androidx.compose.ui.graphics.drawscope.d.T(h0Var, jC, jFloatToRawIntBits, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (((long) Float.floatToRawIntBits(f2)) << 32), new androidx.compose.ui.graphics.drawscope.h(fS, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, null, 30), 224);
                return Unit.f87273a;
            case 9:
                ((in.swiggy.android.compose.search.screen.w) obj3).f37445k.setValue(new androidx.compose.ui.unit.g(((androidx.compose.ui.unit.d) obj2).n0((int) (((androidx.compose.ui.unit.m) obj).f8737a & 4294967295L))));
                return Unit.f87273a;
            case 10:
                q0 q0Var = (q0) obj;
                q0Var.getClass();
                ((Function1) obj3).invoke(new in.swiggy.android.compose.search.core.w((in.swiggy.android.compose.search.result.overlays.r0) obj2, q0Var.f37122a));
                return Unit.f87273a;
            case 11:
                Function1 function1 = (Function1) obj3;
                androidx.compose.foundation.lazy.staggeredgrid.t tVar = (androidx.compose.foundation.lazy.staggeredgrid.t) obj2;
                in.swiggy.android.search.navigation.tabs.compose.g gVar2 = (in.swiggy.android.search.navigation.tabs.compose.g) obj;
                gVar2.getClass();
                if (gVar2.equals(in.swiggy.android.search.navigation.tabs.compose.d.f63400a)) {
                    function1.invoke(in.swiggy.android.compose.search.core.u.f36146a);
                } else if (gVar2 instanceof in.swiggy.android.search.navigation.tabs.compose.f) {
                    function1.invoke(new in.swiggy.android.compose.search.core.i0(tVar, ((in.swiggy.android.search.navigation.tabs.compose.f) gVar2).f63402a));
                } else {
                    if (!(gVar2 instanceof in.swiggy.android.search.navigation.tabs.compose.e)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    function1.invoke(new in.swiggy.android.compose.search.core.g0(tVar, ((in.swiggy.android.search.navigation.tabs.compose.e) gVar2).f63401a));
                }
                return Unit.f87273a;
            case 12:
                String str6 = (String) obj3;
                androidx.compose.ui.semantics.b0 b0Var4 = (androidx.compose.ui.semantics.b0) obj;
                b0Var4.getClass();
                androidx.compose.ui.semantics.y.l(b0Var4, 0);
                androidx.compose.ui.semantics.y.h(b0Var4, str6);
                androidx.compose.ui.semantics.y.e(b0Var4, str6, new in.swiggy.android.accounts.components.ui.screen.d(10, (Function0) obj2));
                return Unit.f87273a;
            case 13:
                androidx.compose.ui.layout.c0 c0Var = (androidx.compose.ui.layout.c0) obj;
                c0Var.getClass();
                ((in.swiggy.android.compose.search.screen.g) obj3).f37333c = com.facebook.internal.x.O(c0Var).G(c0Var, true);
                ((Function1) obj2).invoke(Float.valueOf(com.facebook.internal.x.O(c0Var).G(c0Var, true).f6995d));
                return Unit.f87273a;
            case 14:
                h1 h1Var2 = (h1) obj2;
                if (((Integer) obj).intValue() > ((String) obj3).length()) {
                    h1Var2.setValue(Boolean.valueOf(!((Boolean) h1Var2.getValue()).booleanValue()));
                }
                return Unit.f87273a;
            case 15:
                ObservableInt observableInt = (ObservableInt) obj3;
                ((androidx.compose.runtime.d0) obj).getClass();
                in.swiggy.android.composer.common.o oVar = new in.swiggy.android.composer.common.o(0, (h1) obj2);
                observableInt.z(oVar);
                return new androidx.activity.compose.l(13, observableInt, oVar);
            case 16:
                ((Boolean) obj).booleanValue();
                in.swiggy.android.widget.grid.meals.view.di.a.C((View) obj3, Haptic.Weak);
                ((Function0) obj2).invoke();
                return Unit.f87273a;
            case 17:
                f2 f2Var = (f2) obj2;
                ((Integer) obj).getClass();
                androidx.compose.ui.focus.r.a((androidx.compose.ui.focus.r) obj3);
                if (f2Var != null) {
                    ((j1) f2Var).b();
                }
                return Unit.f87273a;
            case 18:
                t1 t1Var = (t1) obj3;
                s1 s1Var2 = (s1) obj;
                s1Var2.getClass();
                s1Var2.f(t1Var, 0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                int i5 = t1Var.b;
                for (t1 t1Var2 : (ArrayList) obj2) {
                    s1Var2.f(t1Var2, 0, i5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    i5 += t1Var2.b;
                }
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                String str7 = (String) obj;
                str7.getClass();
                ((Function1) obj3).invoke(str7);
                ((in.swiggy.android.referral.k0) obj2).f62616a.d4("share-ticket");
                return Unit.f87273a;
            case 20:
                String str8 = (String) obj;
                str8.getClass();
                ((Function1) obj3).invoke(str8);
                ((in.swiggy.android.composer.feature.referral.data.h0) obj2).f38229e.invoke("share-ticket");
                return Unit.f87273a;
            case 21:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                ((Function2) obj3).invoke(bool, ((in.swiggy.android.composer.feature.settings.ui.state.a) obj2).f38887c);
                return Unit.f87273a;
            case 22:
                SnapshotStateList snapshotStateList = (SnapshotStateList) obj2;
                List list = (List) obj;
                list.getClass();
                int iIntValue = 25 - ((Number) ((y2) obj3).getValue()).intValue();
                if (iIntValue < 0) {
                    iIntValue = 0;
                }
                List list2 = list;
                ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(list2, 10));
                int i6 = 0;
                for (Object obj6 : list2) {
                    int i7 = i6 + 1;
                    if (i6 < 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    arrayList2.add(new Pair((String) obj6, Boolean.valueOf(i6 < iIntValue)));
                    i6 = i7;
                }
                snapshotStateList.addAll(arrayList2);
                return Unit.f87273a;
            case 23:
                in.swiggy.android.customisationsheets.sheets.viewmodels.k kVar = (in.swiggy.android.customisationsheets.sheets.viewmodels.k) obj3;
                String str9 = (String) obj2;
                MenuItemInCart menuItemInCart = (MenuItemInCart) obj;
                menuItemInCart.getClass();
                boolean z = kVar.M3().b.b;
                LinkedHashMap linkedHashMap = kVar.y;
                if (!z || kVar.p == null) {
                    MenuItemInCart menuItemInCart2 = (MenuItemInCart) linkedHashMap.get(menuItemInCart.i());
                    if (menuItemInCart.p() != 0 || menuItemInCart2 == null || !Intrinsics.e(menuItemInCart.i(), str9)) {
                        str9.getClass();
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        ArrayList arrayList3 = new ArrayList(linkedHashMap.size());
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            arrayList3.add((MenuItemInCart) (Intrinsics.e(entry.getKey(), str9) ? linkedHashMap2.put(menuItemInCart.i(), menuItemInCart) : linkedHashMap2.put(entry.getKey(), entry.getValue())));
                        }
                        linkedHashMap.clear();
                        ArrayList arrayList4 = new ArrayList(linkedHashMap2.size());
                        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                            arrayList4.add((MenuItemInCart) linkedHashMap.put(entry2.getKey(), entry2.getValue()));
                        }
                    }
                } else {
                    List<MenuItemInCart> listO3 = kVar.O3();
                    linkedHashMap.clear();
                    if (listO3 != null) {
                        for (MenuItemInCart menuItemInCart3 : listO3) {
                            String strI = menuItemInCart3.i();
                            if (strI != null) {
                                linkedHashMap.put(strI, menuItemInCart3);
                            }
                        }
                    }
                }
                kVar.c4();
                kVar.T3();
                if (kVar.R3()) {
                    kVar.D.f(false);
                    if (menuItemInCart.p() > 0) {
                        kVar.A.dispose();
                        kVar.J3();
                    }
                }
                return Unit.f87273a;
            case 24:
                ((Unit) obj).getClass();
                return ((s9) obj3).getActiveCartEntriesForScope((String) obj2);
            case 25:
                DiscoveryFragment discoveryFragment = (DiscoveryFragment) obj3;
                ArrayList arrayList5 = (ArrayList) obj2;
                String str10 = (String) obj;
                int i8 = DiscoveryFragment.v2;
                if (in.swiggy.android.commons.utils.p.f(str10) != null) {
                    if (str10 == null) {
                        str10 = "";
                    }
                    FragmentActivity activity = discoveryFragment.getActivity();
                    if (activity != null) {
                        String strS = ((in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()).f42242d.s();
                        Bundle bundle2 = new Bundle();
                        bundle2.putParcelableArrayList("shared_file_uris_for_print", new ArrayList<>(arrayList5));
                        bundle2.putString("screenName", strS);
                        bundle2.putString("storeId", str10);
                        bundle2.putBoolean("from_share", true);
                        c1 c1Var = discoveryFragment.A1;
                        if (c1Var == null) {
                            Intrinsics.l("homeActivityNavigatorService");
                            throw null;
                        }
                        c1Var.b0(activity, bundle2);
                    }
                }
                return Unit.f87273a;
            case 26:
                in.swiggy.android.discovery.viewmodels.e eVar = (in.swiggy.android.discovery.viewmodels.e) obj3;
                in.swiggy.android.tejas.feature.listing.facets.model.e eVar2 = (in.swiggy.android.tejas.feature.listing.facets.model.e) obj2;
                List list3 = (List) obj;
                list3.getClass();
                eVar.D = eVar2.k();
                HashMap map = eVar.c0;
                List list4 = (List) map.get(eVar2.j());
                if (list4 != null) {
                    list4.clear();
                }
                ArrayList arrayList6 = new ArrayList();
                arrayList6.addAll(list3);
                map.put(eVar2.j(), arrayList6);
                in.swiggy.android.facets.a aVar = eVar.d2;
                if (aVar != null) {
                    in.swiggy.android.facets.a.Y(aVar, map, eVar.e1, eVar.p0, false, 16);
                }
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.discovery.viewmodels.n nVar = (in.swiggy.android.discovery.viewmodels.n) obj2;
                in.swiggy.dls.componentkit.snackbar.datamodels.g gVar3 = (in.swiggy.dls.componentkit.snackbar.datamodels.g) obj;
                gVar3.getClass();
                if (((Boolean) ((Function0) obj3).invoke()).booleanValue()) {
                    nVar.H.f(true);
                    if (!Intrinsics.e(nVar.E, "food-page")) {
                        nVar.f43269d.setValue(new in.swiggy.android.commons.utils.l(new c4(gVar3)));
                    }
                }
                return Unit.f87273a;
            case 28:
                String str11 = (String) obj2;
                androidx.compose.ui.semantics.b0 b0Var5 = (androidx.compose.ui.semantics.b0) obj;
                b0Var5.getClass();
                in.swiggy.android.commons.utils.c cVar = ((in.swiggy.android.dls.compose.filterchip.model.d) obj3).f44273a;
                StringBuilder sb = new StringBuilder();
                if (cVar instanceof in.swiggy.android.dls.compose.filterchip.model.a) {
                    sb.append(((in.swiggy.android.dls.compose.filterchip.model.a) cVar).f44265d);
                } else if (cVar instanceof in.swiggy.android.dls.compose.filterchip.model.b) {
                    in.swiggy.android.dls.compose.filterchip.model.b bVar3 = (in.swiggy.android.dls.compose.filterchip.model.b) cVar;
                    String str12 = bVar3.f44266d;
                    sb.append(bVar3.f44268f);
                    if (str12 != null && !StringsKt.T(str12)) {
                        sb.append(" ".concat(str12));
                    }
                }
                sb.append(" " + str11);
                androidx.compose.ui.semantics.y.h(b0Var5, sb.toString());
                return Unit.f87273a;
            default:
                in.swiggy.android.dls.span.e eVar3 = (in.swiggy.android.dls.span.e) obj3;
                Context context = (Context) obj;
                context.getClass();
                SpannableStringBuilder spannableStringBuilder = eVar3.b;
                TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{((TextStyleV2) obj2).getFontStyleAttr()});
                typedArrayObtainStyledAttributes.getClass();
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
                typedArrayObtainStyledAttributes.recycle();
                spannableStringBuilder.setSpan(new TextAppearanceSpanCompat(context, resourceId), eVar3.f45195a, spannableStringBuilder.length(), 33);
                return Unit.f87273a;
        }
    }
}
