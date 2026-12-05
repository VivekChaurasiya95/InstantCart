package androidx.databinding;

import android.text.SpannableString;
import android.util.DisplayMetrics;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w2;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.compose.search.result.filters.t0;
import in.swiggy.android.databinding.n0;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.discovery.reorder.SearchOnReorderViewModel$filterItems$$inlined$ioScope$1;
import in.swiggy.android.discovery.usecases.k1;
import in.swiggy.android.discovery.usecases.y1;
import in.swiggy.android.dish.customisation.fragments.SingleStepCustomizationFragment;
import in.swiggy.android.dish.customisation.fragments.V2CustomizationHalfFragment;
import in.swiggy.android.dish.customisation.viewmodels.f0;
import in.swiggy.android.dish.databinding.x0;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.feature.rating.sampling.ui.RatingSampleHalfCardFragment;
import in.swiggy.android.fragments.scenesOnboarding.ScenesOnboardingDialogFragment;
import in.swiggy.android.instamart.discovery.landing.compose.screen.g2;
import in.swiggy.android.menupage.view.CartFabV4;
import in.swiggy.android.searchutils.marketplace.MarketPlaces;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.u1;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10115a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i2) {
        this.f10115a = i2;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:324:0x075f  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.m
    public final void d(int i2, n nVar) throws JSONException {
        String str;
        boolean z;
        String strG;
        String string;
        in.swiggy.android.discovery.interfaces.f fVar;
        in.swiggy.android.mvvm.base.a aVar;
        k1 k1Var;
        y1 y1Var;
        ObservableField observableField;
        in.swiggy.android.tejas.feature.listing.splitcard.model.g gVarB;
        String strE;
        in.swiggy.koordinates.core.e eVar;
        h1 h1Var;
        ViewStub viewStub;
        Object value;
        ObservableBoolean observableBoolean;
        int i3 = this.f10115a;
        String strE2 = "";
        Object obj = null;
        int i4 = 0;
        Object obj2 = this.b;
        switch (i3) {
            case 0:
                ((c) obj2).b();
                return;
            case 1:
                in.swiggy.android.commonapp.search.compose.result.actions.b bVar = (in.swiggy.android.commonapp.search.compose.result.actions.b) obj2;
                if (bVar.f31448i) {
                    return;
                }
                q0 q0Var = bVar.f31449j;
                boolean z2 = bVar.f31446g.b;
                String str2 = (String) bVar.f31445f.b;
                in.swiggy.android.compose.search.result.actions.d dVar = new in.swiggy.android.compose.search.result.actions.d(z2, str2 != null ? str2 : "");
                q0Var.getClass();
                q0Var.l(null, dVar);
                return;
            case 2:
                in.swiggy.android.commonapp.search.compose.result.filters.l lVar = (in.swiggy.android.commonapp.search.compose.result.filters.l) obj2;
                if (lVar.f31542g) {
                    return;
                }
                lVar.d();
                q0 q0Var2 = lVar.n;
                t0 t0VarE = lVar.e();
                q0Var2.getClass();
                q0Var2.l(null, t0VarE);
                return;
            case 3:
                in.swiggy.android.commonapp.search.compose.result.overlays.a aVar2 = (in.swiggy.android.commonapp.search.compose.result.overlays.a) obj2;
                if (aVar2.f31610c) {
                    return;
                }
                q0 q0Var3 = aVar2.f31611d;
                in.swiggy.android.compose.search.result.overlays.f fVarA = aVar2.a();
                q0Var3.getClass();
                q0Var3.l(null, fVarA);
                return;
            case 4:
                in.swiggy.android.commonapp.search.compose.result.overlays.f fVar2 = (in.swiggy.android.commonapp.search.compose.result.overlays.f) obj2;
                if (fVar2.f31621f) {
                    return;
                }
                in.swiggy.android.searchresults.categories.b bVar2 = fVar2.n;
                SpannableString spannableString = (SpannableString) bVar2.f63980l.b;
                String string2 = spannableString != null ? spannableString.toString() : null;
                if (string2 == null) {
                    string2 = "";
                }
                Integer num = (Integer) bVar2.o.b;
                boolean z3 = num != null && num.intValue() == 1;
                in.swiggy.android.tejas.feature.listing.navigation.model.a aVar3 = bVar2.f63981m;
                Object[] objArr = (aVar3 != null ? aVar3.d() : null) == null || Intrinsics.e(aVar3.d(), MarketPlaces.FOOD.getMarketplace());
                if (z3 && objArr == true) {
                    if (aVar3 == null || (strG = aVar3.g()) == null) {
                        strG = "Food";
                    }
                    str = strG;
                } else {
                    str = null;
                }
                if (str != null && kotlin.text.x.p(string2, str.concat("  "), false)) {
                    strE2 = kotlin.text.b0.E(str.length() + 2, string2);
                }
                String str3 = strE2;
                q0 q0Var4 = fVar2.f31623h;
                in.swiggy.android.compose.search.result.overlays.n nVar2 = (in.swiggy.android.compose.search.result.overlays.n) q0Var4.getValue();
                String string3 = StringsKt.w0(string2).toString();
                if (str == null) {
                    z = false;
                } else {
                    List list = bVar2.n;
                    if (list == null) {
                        list = EmptyList.f87280a;
                    }
                    if (list.size() > 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                q0Var4.l(null, in.swiggy.android.compose.search.result.overlays.n.a(nVar2, new in.swiggy.android.compose.search.result.overlays.o(string3, str, str3, z, z3), null, false, 6));
                return;
            case 5:
                in.swiggy.android.commonapp.search.compose.result.overlays.k kVar = (in.swiggy.android.commonapp.search.compose.result.overlays.k) obj2;
                if (kVar.f31646i) {
                    return;
                }
                kVar.d();
                return;
            case 6:
                in.swiggy.android.commonapp.search.compose.result.veg.b bVar3 = (in.swiggy.android.commonapp.search.compose.result.veg.b) obj2;
                if (bVar3.b) {
                    return;
                }
                q0 q0Var5 = bVar3.f31709i;
                in.swiggy.android.compose.search.result.veg.f fVarR = bVar3.r();
                q0Var5.getClass();
                q0Var5.l(null, fVarR);
                return;
            case 7:
                in.swiggy.android.discovery.reorder.u uVar = (in.swiggy.android.discovery.reorder.u) obj2;
                ObservableField observableField2 = uVar.F;
                String str4 = (String) observableField2.b;
                if (str4 == null || (string = StringsKt.u0(str4).toString()) == null) {
                    string = "";
                }
                string.length();
                in.swiggy.android.dls.icon.a aVar4 = Icon.Companion;
                ObservableField observableField3 = uVar.K;
                in.swiggy.dls.componentkit.searchbar.hint.b bVar4 = (in.swiggy.dls.componentkit.searchbar.hint.b) observableField3.b;
                if (bVar4 != null) {
                    in.swiggy.dls.componentkit.searchbar.hint.a aVar5 = bVar4.b;
                    String str5 = (String) observableField2.b;
                    boolean z4 = (str5 != null ? str5 : "").length() == 0;
                    String str6 = aVar5.b;
                    String str7 = aVar5.f82011c;
                    List list2 = aVar5.f82012d;
                    boolean z5 = aVar5.f82013e;
                    String str8 = aVar5.f82014f;
                    str6.getClass();
                    str7.getClass();
                    list2.getClass();
                    observableField3.f(in.swiggy.dls.componentkit.searchbar.hint.b.b(bVar4, new in.swiggy.dls.componentkit.searchbar.hint.a(str6, str7, str8, list2, z4, z5), null, 253));
                }
                uVar.w.f(string.length() > 0);
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(uVar), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new SearchOnReorderViewModel$filterItems$$inlined$ioScope$1(null, uVar), 2);
                return;
            case 8:
                in.swiggy.android.discovery.splitpage.s sVar = (in.swiggy.android.discovery.splitpage.s) obj2;
                HashMap map = sVar.Z1;
                in.swiggy.android.tejas.feature.listing.splitcard.model.b bVar5 = sVar.f42590d;
                ObservableField observableField4 = sVar.h2;
                ObservableArrayList observableArrayList = sVar.y1;
                ObservableArrayList<in.swiggy.android.mvvm.base.a> observableArrayList2 = sVar.A1;
                ObservableInt observableInt = sVar.T1;
                int i5 = observableInt.b;
                if (i5 < 0 || i5 >= observableArrayList2.size()) {
                    return;
                }
                in.swiggy.android.mxn.instamart.crossitems.b bVar6 = (in.swiggy.android.mxn.instamart.crossitems.b) sVar.U3().get();
                u1 u1Var = bVar6.r;
                if (u1Var != null) {
                    u1Var.e(null);
                }
                bVar6.r = null;
                sVar.p2 = true;
                sVar.P.f(false);
                for (in.swiggy.android.mvvm.base.a aVar6 : observableArrayList2) {
                    if (aVar6 instanceof in.swiggy.android.discovery.splitpage.l) {
                        ((in.swiggy.android.discovery.splitpage.l) aVar6).R3(true);
                    } else if (aVar6 instanceof in.swiggy.android.discovery.splitpage.m) {
                        ((in.swiggy.android.discovery.splitpage.m) aVar6).R3();
                    } else if (aVar6 instanceof in.swiggy.android.discovery.splitpage.j) {
                        ((in.swiggy.android.discovery.splitpage.j) aVar6).R3();
                    } else if (aVar6 instanceof in.swiggy.android.discovery.splitpage.o) {
                        ((in.swiggy.android.discovery.splitpage.o) aVar6).R3();
                    }
                }
                observableArrayList.clear();
                observableField4.f(null);
                T t = observableArrayList2.get(i5);
                t.getClass();
                in.swiggy.android.tejas.feature.listing.splitcard.model.f fVar3 = ((in.swiggy.android.discovery.splitpage.a) t).f42508d;
                AnalyticsData analyticsData = sVar.f42591e;
                if (Intrinsics.e(analyticsData != null ? analyticsData.getScreenName() : null, "store-menu-items-browse-instamart")) {
                    in.swiggy.android.tejas.feature.listing.splitcard.model.f fVar4 = (in.swiggy.android.tejas.feature.listing.splitcard.model.f) CollectionsKt.W(i5, bVar5.a().a());
                    if (fVar4 != null && (gVarB = fVar4.b()) != null && (strE = gVarB.getName()) != null) {
                        strE2 = strE;
                    }
                    sVar.g4(sVar.D2, strE2);
                }
                ArrayList arrayList = (ArrayList) map.get(Integer.valueOf(i5));
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                sVar.r2 = null;
                sVar.u2 = null;
                sVar.s2 = null;
                k1 k1Var2 = sVar.O;
                if (k1Var2 != null) {
                    k1Var2.D = null;
                }
                if (arrayList.isEmpty()) {
                    sVar.i4(observableInt.b, fVar3, ApiSource.Others);
                    return;
                }
                sVar.C1.d(new in.swiggy.android.tejas.feature.home.model.m(fVar3.b().getApiEndPoint() != null, (String) null, 1, (in.swiggy.android.tejas.feature.listing.pagination.model.a) null, fVar3.b().getApiEndPoint(), 32), bVar5.a().a(), true);
                ArrayList arrayList2 = (ArrayList) map.get(Integer.valueOf(observableInt.b));
                if (arrayList2 != null) {
                    ObservableBoolean observableBoolean2 = sVar.x2;
                    observableArrayList.addAll(arrayList2);
                    sVar.o4();
                    observableBoolean2.f(true);
                    observableBoolean2.b();
                    sVar.m4(fVar3.a());
                    for (Object obj3 : arrayList2) {
                        if (((in.swiggy.android.mvvm.base.a) obj3) instanceof in.swiggy.android.discovery.viewmodels.e) {
                            obj = obj3;
                            aVar = (in.swiggy.android.mvvm.base.a) obj;
                            if (aVar != null && (aVar instanceof in.swiggy.android.discovery.viewmodels.e)) {
                                observableField4.f(aVar);
                                k1Var = sVar.O;
                                if (k1Var != null && (y1Var = k1Var.C) != null && (observableField = y1Var.f43029i) != null) {
                                    observableField.f(aVar);
                                }
                                sVar.q2 = arrayList2.indexOf(aVar);
                            }
                            sVar.R3();
                            in.swiggy.android.pagination.d.e(sVar.C1, false, null, 0, null, null, false, 0, 0, 0, 510);
                        }
                    }
                    aVar = (in.swiggy.android.mvvm.base.a) obj;
                    if (aVar != null) {
                        observableField4.f(aVar);
                        k1Var = sVar.O;
                        if (k1Var != null) {
                            observableField.f(aVar);
                        }
                        sVar.q2 = arrayList2.indexOf(aVar);
                    }
                    sVar.R3();
                    in.swiggy.android.pagination.d.e(sVar.C1, false, null, 0, null, null, false, 0, 0, 0, 510);
                }
                WeakReference weakReference = sVar.d2;
                if (weakReference == null || (fVar = (in.swiggy.android.discovery.interfaces.f) weakReference.get()) == null) {
                    return;
                }
                fVar.f1((in.swiggy.android.tejas.feature.listing.splitcard.model.a) sVar.a2.get(Integer.valueOf(i5)));
                return;
            case 9:
                nVar.getClass();
                in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) obj2;
                ObservableField observableField5 = iVar.J;
                in.swiggy.koordinates.core.e eVar2 = (in.swiggy.koordinates.core.e) observableField5.b;
                if (eVar2 != null) {
                    if (eVar2.f85061a == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && eVar2.b == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                        return;
                    }
                    List listP = ((in.swiggy.android.repositories.saveablecontexts.f) iVar.f43255d).p();
                    listP.getClass();
                    List listE0 = CollectionsKt.E0(listP);
                    in.swiggy.koordinates.compass.core.b bVar7 = iVar.b;
                    String strL = in.swiggy.android.utils.toolargetool.d.l(bVar7, listE0);
                    String strK = in.swiggy.android.utils.toolargetool.d.k(bVar7, listE0);
                    if (strK == null || strL == null) {
                        iVar.i(((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar7).f85010f.getValue()).f84864a, new in.swiggy.android.discovery.viewmodels.g(iVar, i4));
                    } else {
                        iVar.t(strL, strK);
                    }
                    iVar.u(true);
                    iVar.s();
                    in.swiggy.koordinates.core.e eVar3 = (in.swiggy.koordinates.core.e) observableField5.b;
                    if (eVar3 == null || (eVar = iVar.P) == null || eVar3.f85061a != eVar.f85061a || eVar3.b != eVar.b) {
                        iVar.q0 = "";
                        iVar.e0.f(false);
                        iVar.N.t(eVar2);
                    }
                    in.swiggy.android.analytics.impl.a aVar7 = iVar.V;
                    if (aVar7 == null) {
                        Intrinsics.l("mSwiggyEventLogger");
                        throw null;
                    }
                    double dT = com.bumptech.glide.e.t(bVar7);
                    double dU = com.bumptech.glide.e.u(bVar7);
                    try {
                        ((in.swiggy.android.analytics.thirdparty.a) aVar7.b()).getClass();
                        ((in.swiggy.android.analytics.thirdparty.a) aVar7.b()).t(dT, dU);
                    } catch (Throwable th) {
                        in.swiggy.android.analytics.impl.a.i(th);
                    }
                    if (!g0.f30332e) {
                        g0.f30331d = true;
                        return;
                    } else {
                        g0.f30331d = false;
                        g0.f30332e = false;
                        return;
                    }
                }
                return;
            case 10:
                SingleStepCustomizationFragment singleStepCustomizationFragment = (SingleStepCustomizationFragment) obj2;
                int i6 = ((f0) singleStepCustomizationFragment.E1()).v.b + 1;
                RecyclerView recyclerView = ((in.swiggy.android.dish.databinding.t0) singleStepCustomizationFragment.D1()).P;
                recyclerView.getClass();
                NestedScrollView nestedScrollView = ((in.swiggy.android.dish.databinding.t0) singleStepCustomizationFragment.D1()).L;
                nestedScrollView.getClass();
                if (recyclerView.getChildAt(i6) != null) {
                    float y = recyclerView.getChildAt(i6).getY();
                    nestedScrollView.h(0);
                    nestedScrollView.v((int) y);
                    return;
                }
                return;
            case 11:
                V2CustomizationHalfFragment v2CustomizationHalfFragment = (V2CustomizationHalfFragment) obj2;
                int i7 = ((in.swiggy.android.dish.customisation.viewmodels.s) v2CustomizationHalfFragment.E1()).x.b;
                RecyclerView recyclerView2 = ((x0) v2CustomizationHalfFragment.D1()).y;
                recyclerView2.getClass();
                NestedScrollView nestedScrollView2 = ((x0) v2CustomizationHalfFragment.D1()).O;
                nestedScrollView2.getClass();
                if (recyclerView2.getChildAt(i7) != null) {
                    float y2 = recyclerView2.getChildAt(i7).getY();
                    nestedScrollView2.h(0);
                    nestedScrollView2.v(((int) y2) - 150);
                    return;
                }
                return;
            case 12:
                in.swiggy.android.dish.customisation.viewmodels.w wVar = (in.swiggy.android.dish.customisation.viewmodels.w) obj2;
                wVar.f43503l.variantsV2PriceInRupees = Double.valueOf(wVar.u.b);
                return;
            case 13:
                nVar.getClass();
                f0 f0Var = (f0) obj2;
                f0Var.c4().variantsV2PriceInRupees = Double.valueOf(f0Var.r.b);
                return;
            case 14:
                in.swiggy.android.dodigitalmenu.viewmodel.r rVar = (in.swiggy.android.dodigitalmenu.viewmodel.r) obj2;
                ObservableBoolean observableBoolean3 = rVar.n;
                ObservableField observableField6 = rVar.f46486l;
                String str9 = (String) observableField6.b;
                strE2 = str9 != null ? str9 : "";
                if (strE2.length() == 0) {
                    UUID.randomUUID().toString().getClass();
                }
                if (strE2.length() > 50) {
                    observableField6.f(strE2.substring(0, 50));
                    observableBoolean3.f(true);
                    observableBoolean3.b();
                    return;
                }
                return;
            case 15:
                nVar.getClass();
                androidx.browser.customtabs.d dVar2 = (androidx.browser.customtabs.d) obj2;
                ((in.swiggy.android.dls.span.d) dVar2.f897d).invoke(Boolean.valueOf(((ObservableBoolean) dVar2.f896c).b));
                return;
            case 16:
                ObservableBoolean observableBoolean4 = nVar instanceof ObservableBoolean ? (ObservableBoolean) nVar : null;
                in.swiggy.android.feature.landing.viewmodel.u uVar2 = (in.swiggy.android.feature.landing.viewmodel.u) obj2;
                uVar2.X5(uVar2.k4, (observableBoolean4 == null || observableBoolean4.b) ? false : true);
                return;
            case 17:
                RatingSampleHalfCardFragment ratingSampleHalfCardFragment = (RatingSampleHalfCardFragment) obj2;
                if (((in.swiggy.android.feature.rating.sampling.viewmodel.c) ratingSampleHalfCardFragment.E1()).q.b) {
                    ratingSampleHalfCardFragment.L1();
                    return;
                }
                return;
            case 18:
                in.swiggy.android.feature.rating.viewmodel.b bVar8 = (in.swiggy.android.feature.rating.viewmodel.b) obj2;
                in.swiggy.android.analytics.interfaces.a aVar8 = bVar8.f50001g;
                ObservableFloat observableFloat = bVar8.f50006l;
                int i8 = (int) observableFloat.b;
                aVar8.getClass();
                aVar8.d(in.swiggy.android.overlays.imRatingCrouton.util.a.b("click-delivery-rating", aVar8, "store-rating-instamart", String.valueOf(i8), null, null, 48));
                bVar8.f50002h.invoke(bVar8.f49997c.f49902a, Float.valueOf(observableFloat.b));
                bVar8.c(observableFloat.b);
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.feature.rating.viewmodel.i iVar2 = (in.swiggy.android.feature.rating.viewmodel.i) obj2;
                ObservableFloat observableFloat2 = iVar2.o;
                in.swiggy.android.analytics.interfaces.a aVar9 = iVar2.f50036e;
                String str10 = iVar2.f50041j;
                String str11 = iVar2.f50034c.f50031h;
                in.swiggy.android.overlays.imRatingCrouton.util.a.e(aVar9, str10, str11 != null ? str11 : "", (int) observableFloat2.b, iVar2.f50042k);
                float f2 = observableFloat2.b;
                observableFloat2.f(f2);
                in.swiggy.android.feature.rating.viewmodel.g gVarA = in.swiggy.android.feature.rating.viewmodel.g.a(iVar2.f50034c, Float.valueOf(f2), null, 239);
                iVar2.f50034c = gVarA;
                iVar2.f50038g.invoke(gVarA.f50025a, Float.valueOf(f2));
                iVar2.p.f(f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                return;
            case 20:
                in.swiggy.android.feature.scratchCards.ui.p pVar = (in.swiggy.android.feature.scratchCards.ui.p) obj2;
                if (Boolean.valueOf(pVar.y.b).equals(Boolean.TRUE)) {
                    pVar.R.f(new in.swiggy.android.feature.scratchCards.ui.o(pVar));
                    MapBuilder mapBuilder = (MapBuilder) pVar.T3();
                    in.swiggy.android.analytics.interfaces.a aVar10 = pVar.f50128i;
                    aVar10.a(aVar10.v(9999, pVar.q, "impression-scratch-card-item", "-", mapBuilder));
                    return;
                }
                return;
            case 21:
                ((in.swiggy.android.feature.search.v) obj2).c5().v0();
                return;
            case 22:
                in.swiggy.android.food.pathways.e eVar4 = (in.swiggy.android.food.pathways.e) obj2;
                ObservableField observableField7 = eVar4.f50984d;
                ObservableBoolean observableBoolean5 = eVar4.f50983c;
                if (!Intrinsics.e(nVar, observableBoolean5)) {
                    if (!Intrinsics.e(nVar, observableField7) || (h1Var = eVar4.f50992l) == null) {
                        return;
                    }
                    ((w2) h1Var).setValue(Boolean.valueOf(Intrinsics.e(observableField7.e(), Boolean.TRUE)));
                    return;
                }
                if (!observableBoolean5.b) {
                    eVar4.c(false);
                    return;
                }
                in.swiggy.android.food.pathways.d dVar3 = eVar4.s;
                ViewGroup viewGroup = eVar4.f50982a;
                if (eVar4.f50993m) {
                    return;
                }
                viewGroup.removeCallbacks(dVar3);
                viewGroup.post(dVar3);
                return;
            case 23:
                ScenesOnboardingDialogFragment scenesOnboardingDialogFragment = (ScenesOnboardingDialogFragment) obj2;
                in.swiggy.android.commonapp.navigator.d dVar4 = ScenesOnboardingDialogFragment.A0;
                if (!((in.swiggy.android.fragments.scenesOnboarding.d) scenesOnboardingDialogFragment.v1()).y.b || ((n0) scenesOnboardingDialogFragment.u1()).z.m() || (viewStub = (ViewStub) ((n0) scenesOnboardingDialogFragment.u1()).z.f6552a) == null) {
                    return;
                }
                viewStub.inflate();
                return;
            case 24:
                in.swiggy.android.imshoppinglist.shoppingListV2.popup.j jVar = (in.swiggy.android.imshoppinglist.shoppingListV2.popup.j) obj2;
                q0 q0Var6 = jVar.u;
                CharSequence charSequence = (CharSequence) jVar.s.b;
                in.swiggy.android.dls.compose.superbutton.f fVar5 = in.swiggy.android.dls.compose.superbutton.d.f44487a;
                if (charSequence != null && !StringsKt.T(charSequence) && !Intrinsics.e(((in.swiggy.android.dls.compose.superbutton.y) q0Var6.getValue()).f44523e, in.swiggy.android.dls.compose.superbutton.v.f44518a)) {
                    fVar5 = in.swiggy.android.dls.compose.superbutton.e.f44492a;
                }
                in.swiggy.android.dls.compose.superbutton.f fVar6 = fVar5;
                do {
                    value = q0Var6.getValue();
                } while (!q0Var6.j(value, in.swiggy.android.dls.compose.superbutton.y.a((in.swiggy.android.dls.compose.superbutton.y) value, null, fVar6, null, null, null, 4087)));
                return;
            case 25:
                g2 g2Var = (g2) obj2;
                float f3 = ((DisplayMetrics) ((in.swiggy.android.commons.utils.contextservice.b) g2Var.x).u().f12685c).density;
                q0 q0Var7 = g2Var.p0;
                Integer numValueOf = Integer.valueOf(Math.round(g2Var.Z.b / f3));
                q0Var7.getClass();
                q0Var7.l(null, numValueOf);
                return;
            case 26:
                in.swiggy.android.instamart_widgets.featuredproducts.d dVar5 = (in.swiggy.android.instamart_widgets.featuredproducts.d) obj2;
                q0 q0Var8 = dVar5.f54545j;
                Boolean boolValueOf = Boolean.valueOf(dVar5.f54538c.b);
                q0Var8.getClass();
                q0Var8.l(null, boolValueOf);
                dVar5.c();
                return;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                nVar.getClass();
                in.swiggy.android.menupage.subpages.fasteroutletnudge.viewmodel.a aVar11 = (in.swiggy.android.menupage.subpages.fasteroutletnudge.viewmodel.a) obj2;
                if (Intrinsics.e(aVar11.v.b, Boolean.TRUE)) {
                    ObservableField observableField8 = aVar11.f56608m;
                    ObservableField observableField9 = aVar11.f56607l;
                    StringBuilder sb = new StringBuilder();
                    if (aVar11.p.b) {
                        sb.append(aVar11.S3().getString(in.swiggy.android.menupage.k.current_text));
                        sb.append(" " + aVar11.f56605j.b);
                        sb.append(" " + aVar11.f56606k.b);
                        sb.append(" " + aVar11.S3().getString(in.swiggy.android.menupage.k.faster_text));
                        sb.append(" " + observableField9.b);
                        sb.append(" " + observableField8.b);
                    } else {
                        sb.append(aVar11.S3().getString(in.swiggy.android.menupage.k.faster_text));
                        sb.append(" " + observableField9.b);
                        sb.append(" " + observableField8.b);
                    }
                    String string4 = sb.toString();
                    in.swiggy.android.commons.utils.contextservice.c cVar = aVar11.z;
                    if (cVar != null) {
                        ((in.swiggy.android.commons.utils.contextservice.b) cVar).M(in.swiggy.android.menupage.subpages.fasteroutletnudge.viewmodel.a.class, string4);
                        return;
                    } else {
                        Intrinsics.l("contextService");
                        throw null;
                    }
                }
                return;
            case 28:
                CartFabV4 cartFabV4 = (CartFabV4) obj2;
                in.swiggy.android.mvvm.viewmodels.k kVar2 = cartFabV4.f56797c;
                cartFabV4.a((kVar2 == null || (observableBoolean = kVar2.H) == null || !observableBoolean.b) ? false : true);
                return;
            default:
                in.swiggy.android.menupage.viewmodel.v vVar = (in.swiggy.android.menupage.viewmodel.v) obj2;
                ObservableBoolean observableBoolean6 = vVar.B;
                ObservableField observableField10 = vVar.y;
                String str12 = (String) observableField10.b;
                strE2 = str12 != null ? str12 : "";
                if (strE2.length() == 0) {
                    vVar.U = androidx.compose.ui.unit.a.g();
                }
                if (strE2.length() > 50) {
                    observableField10.f(strE2.substring(0, 50));
                    observableBoolean6.f(true);
                    observableBoolean6.b();
                    return;
                }
                return;
        }
    }
}
