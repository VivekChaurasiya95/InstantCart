package in.swiggy.android.compose.screen.host;

import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.feature.filters.ui.FiltersActivityV3;
import in.swiggy.android.feature.offers.newsortfilter.FilterBottomSheetDiscoveryFragment;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.mxn.feature.instamart.TooltipHighlightFragment;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.oldapi.models.cart.CartType;
import in.swiggy.android.widget.compose.kit.UiEvent$DiscoveryFacetPopupType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class t7 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35607a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f35608c;

    public /* synthetic */ t7(l6 l6Var, Context context, j1 j1Var) {
        this.f35607a = 7;
        this.b = context;
        this.f35608c = j1Var;
    }

    /* JADX WARN: Code duplicated, block: B:88:0x0299  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object obj2;
        int i2;
        String str;
        int i3;
        in.swiggy.android.tejas.feature.listing.facets.model.e eVar;
        FragmentManager supportFragmentManager;
        Dialog dialog;
        int i4 = 2;
        int i5 = 3;
        Object obj3 = null;
        int i6 = 0;
        switch (this.f35607a) {
            case 0:
                x7 x7Var = (x7) this.b;
                u7 u7Var = (u7) this.f35608c;
                ToolTipTargetData toolTipTargetData = (ToolTipTargetData) obj;
                toolTipTargetData.getClass();
                in.swiggy.android.dagger.j7 j7Var = x7Var.f35869e;
                MealTooltipCoordinator$showIfEligibleNow$1$1 mealTooltipCoordinator$showIfEligibleNow$1$1 = new MealTooltipCoordinator$showIfEligibleNow$1$1(0, x7Var, x7.class, "onTooltipDismissed", "onTooltipDismissed()V", 0);
                j7Var.getClass();
                FragmentManager supportFragmentManager2 = j7Var.f39813a.getSupportFragmentManager();
                supportFragmentManager2.getClass();
                if (!supportFragmentManager2.isDestroyed() && !supportFragmentManager2.isStateSaved()) {
                    String str2 = TooltipHighlightFragment.C0;
                    if (supportFragmentManager2.findFragmentByTag(str2) == null) {
                        TooltipHighlightFragment tooltipHighlightFragmentH = in.swiggy.android.nux.fragments.b.H(toolTipTargetData);
                        tooltipHighlightFragmentH.T = mealTooltipCoordinator$showIfEligibleNow$1$1;
                        tooltipHighlightFragmentH.Q = j7Var.b;
                        in.swiggy.android.dodineoutwidgets.di.a.M(tooltipHighlightFragmentH, supportFragmentManager2, str2, false);
                        x7Var.f35876l = u7Var.f35697a;
                    }
                }
                return Unit.f87273a;
            case 1:
                List list = (List) this.b;
                Function1 function1 = (Function1) this.f35608c;
                androidx.compose.foundation.lazy.l lVar = (androidx.compose.foundation.lazy.l) obj;
                lVar.getClass();
                MenuPreSearchContentKt$MenuPreSearchBody$2$1$1 menuPreSearchContentKt$MenuPreSearchBody$2$1$1 = MenuPreSearchContentKt$MenuPreSearchBody$2$1$1.b;
                lVar.n(list.size(), new ne(list), new ne(new le(2), list, 3), new androidx.compose.runtime.internal.f(new oe(list, function1), true, 802480018));
                return Unit.f87273a;
            case 2:
                ig igVar = (ig) this.b;
                String str3 = (String) this.f35608c;
                ToolTipTargetData toolTipTargetData2 = (ToolTipTargetData) obj;
                toolTipTargetData2.getClass();
                if (igVar.f35073e.a(toolTipTargetData2, new MenuTooltipCoordinator$showValueSaverIfVisible$1$1(0, igVar, ig.class, "onTooltipDismissed", "onTooltipDismissed()V", 0))) {
                    igVar.f35081m = true;
                    igVar.o = str3;
                }
                return Unit.f87273a;
            case 3:
                Context context = (Context) this.b;
                in.swiggy.android.partialcart.z zVar = (in.swiggy.android.partialcart.z) this.f35608c;
                FrameLayout frameLayout = (FrameLayout) obj;
                frameLayout.getClass();
                FragmentActivity fragmentActivity = context instanceof FragmentActivity ? (FragmentActivity) context : null;
                if (fragmentActivity != null) {
                    FragmentManager supportFragmentManager3 = fragmentActivity.getSupportFragmentManager();
                    supportFragmentManager3.getClass();
                    zVar.k(frameLayout, supportFragmentManager3);
                }
                return Unit.f87273a;
            case 4:
                c2 c2Var = (c2) this.b;
                in.swiggy.android.compose.navigation.d dVar = (in.swiggy.android.compose.navigation.d) this.f35608c;
                obj.getClass();
                r2.g(obj, c2Var, dVar);
                return Unit.f87273a;
            case 5:
                androidx.compose.ui.unit.m mVar = (androidx.compose.ui.unit.m) obj;
                androidx.compose.runtime.g1 g1Var = (androidx.compose.runtime.g1) ((Map) this.b).get(((b) this.f35608c).f34655c);
                if (g1Var != null) {
                    ((androidx.compose.runtime.s2) g1Var).j((int) (mVar.f8737a & 4294967295L));
                }
                return Unit.f87273a;
            case 6:
                m5 m5Var = (m5) this.b;
                in.swiggy.android.repositories.cart.interfaces.cart.a aVar = (in.swiggy.android.repositories.cart.interfaces.cart.a) this.f35608c;
                String str4 = (String) obj;
                str4.getClass();
                kotlinx.coroutines.flow.q0 q0Var = m5Var.o;
                q0Var.l(null, j5.a((j5) q0Var.getValue(), false, null, null, true, null, 22));
                in.swiggy.android.constants.f.f39056d.clear();
                m5Var.f35232f.b();
                ICartServiceProvider iCartServiceProvider = m5Var.f35228a;
                Iterator<T> it = iCartServiceProvider.getActiveCartEntries().iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        MroCartEntry mroCartEntry = (MroCartEntry) next;
                        if (mroCartEntry.getCartService() == m5Var.n || Intrinsics.e(mroCartEntry.getCart().g0(), aVar.g0())) {
                            obj2 = next;
                        }
                    } else {
                        obj2 = null;
                    }
                }
                MroCartEntry mroCartEntry2 = (MroCartEntry) obj2;
                if (mroCartEntry2 != null) {
                    iCartServiceProvider.clearFoodCart(new CartServiceProviderContext(mroCartEntry2.getContext().getRestaurantId(), mroCartEntry2.getContext().getScope()));
                } else {
                    ICartService iCartServiceB = m5Var.n;
                    if (iCartServiceB == null) {
                        iCartServiceB = m5Var.b();
                    }
                    iCartServiceB.wipe();
                    iCartServiceB.subscribeToFlushCart().onNext(Boolean.TRUE);
                    iCartServiceB.switchCart(CartType.REGULAR);
                }
                m5Var.d("click-popup", "yes", str4, false);
                return Unit.f87273a;
            case 7:
                Context context2 = (Context) this.b;
                j1 j1Var = (j1) this.f35608c;
                r rVar = j1Var.x;
                j3 j3Var = (j3) obj;
                j3Var.getClass();
                AppCompatActivity appCompatActivityB = in.swiggy.android.compose.mrocart.h.b(context2);
                if (appCompatActivityB != null) {
                    t7 t7Var = new t7(8, j1Var, j3Var);
                    UiEvent$DiscoveryFacetPopupType uiEvent$DiscoveryFacetPopupType = j3Var.f35098a;
                    s sVar = j3Var.f35099c;
                    HashMap map = sVar.b;
                    String str5 = sVar.f35536d;
                    in.swiggy.android.tejas.feature.listing.facets.model.b bVar = sVar.f35534a;
                    int i7 = j6.b[uiEvent$DiscoveryFacetPopupType.ordinal()];
                    if (i7 == 1) {
                        HashMap map2 = map;
                        in.swiggy.android.feature.collection.compose.f fVar = (in.swiggy.android.feature.collection.compose.f) rVar;
                        io.reactivex.disposables.a aVar2 = fVar.b;
                        in.swiggy.android.repositories.listing.d dVar2 = fVar.f48027a;
                        if (in.swiggy.android.dodineoutwidgets.di.a.v(appCompatActivityB)) {
                            fVar.f48028c = false;
                            fVar.f48029d = false;
                            dVar2.f62804e = false;
                            fVar.b.e();
                            List<in.swiggy.android.tejas.feature.listing.facets.model.e> listD = bVar.a().d();
                            int i8 = 10;
                            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(listD, 10));
                            for (in.swiggy.android.tejas.feature.listing.facets.model.e eVar2 : listD) {
                                Iterable iterable = (List) map2.get(eVar2.j());
                                if (iterable == null) {
                                    iterable = EmptyList.f87280a;
                                }
                                LinkedHashSet linkedHashSet = new LinkedHashSet();
                                Iterator it2 = iterable.iterator();
                                while (it2.hasNext()) {
                                    linkedHashSet.add(((Facet) it2.next()).getId());
                                }
                                String strK = eVar2.k();
                                String strJ = eVar2.j();
                                List listE = eVar2.e();
                                HashMap map3 = map2;
                                ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(listE, i8));
                                Iterator it3 = listE.iterator();
                                while (it3.hasNext()) {
                                    Facet facetA = ((in.swiggy.android.tejas.feature.listing.facets.model.d) it3.next()).a();
                                    String title = facetA.getTitle();
                                    if (linkedHashSet.contains(facetA.getId())) {
                                        in.swiggy.android.tejas.oldapi.models.listing.c.INSTANCE.getClass();
                                        i3 = in.swiggy.android.tejas.oldapi.models.listing.c.SELECTED;
                                    } else {
                                        in.swiggy.android.tejas.oldapi.models.listing.c.INSTANCE.getClass();
                                        i3 = in.swiggy.android.tejas.oldapi.models.listing.c.UNSELECTED;
                                    }
                                    int i9 = i3;
                                    in.swiggy.android.tejas.oldapi.models.listing.c.INSTANCE.getClass();
                                    arrayList2.add(new in.swiggy.android.tejas.oldapi.models.listing.c(title, facetA.getId(), i9, in.swiggy.android.tejas.oldapi.models.listing.c.VISIBLE, facetA.getOperator()));
                                }
                                int i10 = in.swiggy.android.feature.collection.compose.e.f48026a[eVar2.r().ordinal()];
                                if (i10 == 1) {
                                    in.swiggy.android.tejas.oldapi.models.listing.b.INSTANCE.getClass();
                                    str = in.swiggy.android.tejas.oldapi.models.listing.b.TYPE_RADIO;
                                } else if (i10 == 2) {
                                    in.swiggy.android.tejas.oldapi.models.listing.b.INSTANCE.getClass();
                                    str = in.swiggy.android.tejas.oldapi.models.listing.b.TYPE_CHECKBOX;
                                } else {
                                    if (i10 != 3) {
                                        androidx.work.impl.model.p.j();
                                        return null;
                                    }
                                    in.swiggy.android.tejas.oldapi.models.listing.b.INSTANCE.getClass();
                                    str = in.swiggy.android.tejas.oldapi.models.listing.b.TYPE_RANGE;
                                }
                                String str6 = str;
                                in.swiggy.android.tejas.oldapi.models.listing.b.INSTANCE.getClass();
                                arrayList.add(new in.swiggy.android.tejas.oldapi.models.listing.b(strK, strJ, arrayList2, str6, in.swiggy.android.tejas.oldapi.models.listing.b.VISIBLE, eVar2.t(), Boolean.TRUE, Boolean.valueOf(eVar2.b()), eVar2.n()));
                                map2 = map3;
                                i8 = 10;
                            }
                            List listL = bVar.a().l();
                            if (listL == null) {
                                listL = EmptyList.f87280a;
                            }
                            List<in.swiggy.android.tejas.feature.listing.facets.model.n> list2 = listL;
                            ArrayList arrayList3 = new ArrayList(kotlin.collections.b0.q(list2, 10));
                            for (in.swiggy.android.tejas.feature.listing.facets.model.n nVar : list2) {
                                String strE = nVar.e();
                                String strI = nVar.i();
                                if (Intrinsics.e(nVar.e(), sVar.f35535c)) {
                                    in.swiggy.android.tejas.oldapi.models.listing.e.INSTANCE.getClass();
                                    i2 = in.swiggy.android.tejas.oldapi.models.listing.e.SELECTED;
                                } else {
                                    in.swiggy.android.tejas.oldapi.models.listing.e.INSTANCE.getClass();
                                    i2 = in.swiggy.android.tejas.oldapi.models.listing.e.UNSELECTED;
                                }
                                int i11 = i2;
                                in.swiggy.android.tejas.oldapi.models.listing.e.INSTANCE.getClass();
                                arrayList3.add(new in.swiggy.android.tejas.oldapi.models.listing.e(strE, strI, nVar.g(), nVar.c(), nVar.d(), i11, in.swiggy.android.tejas.oldapi.models.listing.e.VISIBLE, nVar.f()));
                            }
                            dVar2.e(arrayList3);
                            dVar2.d(arrayList);
                            dVar2.b(arrayList);
                            BusinessLine businessLine = BusinessLine.Food;
                            dVar2.c(businessLine);
                            dVar2.f62804e = false;
                            fVar.f48028c = true;
                            aVar2.b(dVar2.b.i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.feature.collection.compose.d(new androidx.compose.animation.core.a(fVar, t7Var, sVar, arrayList, 23), 0), new in.swiggy.android.docamerapaybill.fragments.a(new in.swiggy.android.dosplitbill.presentation.ui.b(10), 6)));
                            aVar2.b(dVar2.f62802c.i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.feature.collection.compose.d(new in.swiggy.android.dodigitalmenu.navigator.b(fVar, 15), 1), new in.swiggy.android.docamerapaybill.fragments.a(new in.swiggy.android.dosplitbill.presentation.ui.b(11), 7)));
                            int i12 = FiltersActivityV3.E;
                            appCompatActivityB.startActivity(in.swiggy.android.commonapp.navigator.d.t(appCompatActivityB, businessLine, str5, sVar.f35539g));
                        }
                    } else {
                        if (i7 != 2) {
                            androidx.work.impl.model.p.j();
                            return null;
                        }
                        String str7 = j3Var.b;
                        if (str7 != null) {
                            in.swiggy.android.feature.collection.compose.f fVar2 = (in.swiggy.android.feature.collection.compose.f) rVar;
                            fVar2.getClass();
                            if (in.swiggy.android.dodineoutwidgets.di.a.v(appCompatActivityB) && appCompatActivityB.getSupportFragmentManager().findFragmentByTag("sortFilterBottomSheet") == null) {
                                for (Object obj4 : bVar.a().d()) {
                                    if (Intrinsics.e(((in.swiggy.android.tejas.feature.listing.facets.model.e) obj4).j(), str7)) {
                                        obj3 = obj4;
                                        eVar = (in.swiggy.android.tejas.feature.listing.facets.model.e) obj3;
                                        if (eVar != null) {
                                            String str8 = sVar.f35537e;
                                            String str9 = sVar.f35538f;
                                            Map map4 = sVar.f35540h;
                                            str5.getClass();
                                            AnalyticsData analyticsData = new AnalyticsData(str5, null, defpackage.w.m(str9, "~", str8), null, null, null, null, map4, ModuleDescriptor.MODULE_VERSION, null);
                                            int i13 = FilterBottomSheetDiscoveryFragment.y1;
                                            in.swiggy.android.dodineoutwidgets.di.a.M(in.swiggy.android.commonapp.navigator.e.h(BusinessLine.Food, ThemeType.DEFAULT, analyticsData, eVar, sVar.f35535c, sVar.f35536d, map, new androidx.compose.foundation.contextmenu.i(20, t7Var, fVar2)), appCompatActivityB.getSupportFragmentManager(), "sortFilterBottomSheet", false);
                                        }
                                    }
                                }
                                eVar = (in.swiggy.android.tejas.feature.listing.facets.model.e) obj3;
                                if (eVar != null) {
                                    String str10 = sVar.f35537e;
                                    String str11 = sVar.f35538f;
                                    Map map5 = sVar.f35540h;
                                    str5.getClass();
                                    AnalyticsData analyticsData2 = new AnalyticsData(str5, null, defpackage.w.m(str11, "~", str10), null, null, null, null, map5, ModuleDescriptor.MODULE_VERSION, null);
                                    int i14 = FilterBottomSheetDiscoveryFragment.y1;
                                    in.swiggy.android.dodineoutwidgets.di.a.M(in.swiggy.android.commonapp.navigator.e.h(BusinessLine.Food, ThemeType.DEFAULT, analyticsData2, eVar, sVar.f35535c, sVar.f35536d, map, new androidx.compose.foundation.contextmenu.i(20, t7Var, fVar2)), appCompatActivityB.getSupportFragmentManager(), "sortFilterBottomSheet", false);
                                }
                            }
                        }
                    }
                }
                return Unit.f87273a;
            case 8:
                j1 j1Var2 = (j1) this.b;
                j3 j3Var2 = (j3) this.f35608c;
                ((t) obj).getClass();
                boolean z = j3Var2.f35100d;
                j1Var2.w.getClass();
                j1Var2.V3(new in.swiggy.android.widget.compose.kit.j1(v.c(null), v.c(null), null, z));
                return Unit.f87273a;
            case 9:
                j1 j1Var3 = (j1) this.b;
                h6 h6Var = (h6) this.f35608c;
                ((androidx.compose.runtime.d0) obj).getClass();
                h6Var.getClass();
                y5 y5Var = j1Var3.b;
                y5Var.getClass();
                x5 x5Var = new x5();
                x5Var.f35863a = h6Var;
                synchronized (y5Var.f35930a) {
                    y5Var.f35930a.add(x5Var);
                }
                return new i6(new lc(5, y5Var, x5Var), 1);
            case 10:
                l6 l6Var = (l6) this.b;
                View view = (View) this.f35608c;
                ((androidx.compose.runtime.d0) obj).getClass();
                x7 x7Var2 = l6Var.u;
                x7Var2.getClass();
                view.getClass();
                x7Var2.f35874j = view;
                Context context3 = view.getContext();
                context3.getClass();
                AppCompatActivity appCompatActivityB2 = in.swiggy.android.compose.mrocart.h.b(context3);
                if (appCompatActivityB2 != null && (supportFragmentManager = appCompatActivityB2.getSupportFragmentManager()) != null) {
                    Set set = x7Var2.n;
                    x7Var2.f35877m = supportFragmentManager;
                    supportFragmentManager.registerFragmentLifecycleCallbacks(x7Var2.q, true);
                    List<Fragment> fragments = supportFragmentManager.getFragments();
                    fragments.getClass();
                    for (Fragment fragment : fragments) {
                        if (fragment.getView() != null && (fragment instanceof DialogFragment)) {
                            DialogFragment dialogFragment = (DialogFragment) fragment;
                            if (dialogFragment.getShowsDialog() && ((dialog = dialogFragment.getDialog()) == null || dialog.isShowing())) {
                                x7Var2.f35869e.getClass();
                                if (!Intrinsics.e(fragment.getTag(), TooltipHighlightFragment.C0)) {
                                    set.add(fragment);
                                }
                            }
                        }
                    }
                    if (!set.isEmpty()) {
                        x7Var2.c(true);
                    }
                }
                return new i6(x7Var2, 0);
            case 11:
                String str12 = (String) this.b;
                String str13 = (String) this.f35608c;
                androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
                b0Var.getClass();
                List listJ = kotlin.collections.a0.j(str12, str13);
                ArrayList arrayList4 = new ArrayList();
                for (Object obj5 : listJ) {
                    if (!StringsKt.T((String) obj5)) {
                        arrayList4.add(obj5);
                    }
                }
                androidx.compose.ui.semantics.y.h(b0Var, CollectionsKt.b0(arrayList4, ". ", null, null, null, 62));
                androidx.compose.ui.semantics.y.l(b0Var, 0);
                androidx.compose.ui.semantics.y.k(b0Var, 0);
                return Unit.f87273a;
            case 12:
                wb wbVar = (wb) this.b;
                Function1 function2 = (Function1) this.f35608c;
                androidx.compose.foundation.lazy.l lVar2 = (androidx.compose.foundation.lazy.l) obj;
                lVar2.getClass();
                List list3 = wbVar.f35846h;
                lVar2.n(list3.size(), new ne(new a8(24), list3, i4), new fc(list3, 0), new androidx.compose.runtime.internal.f(new gc(list3, wbVar, function2, i6), true, 802480018));
                return Unit.f87273a;
            case 13:
                ig igVar2 = (ig) this.b;
                View view2 = (View) this.f35608c;
                ((androidx.compose.runtime.d0) obj).getClass();
                igVar2.getClass();
                view2.getClass();
                igVar2.f35080l = view2;
                view2.getViewTreeObserver().addOnWindowFocusChangeListener(igVar2.y);
                BucketKey$BucketKeyValue bucketKey$BucketKeyValue = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                Context context4 = view2.getContext();
                SharedPreferences sharedPreferences = igVar2.f35070a;
                Set<String> set2 = EmptySet.f87282a;
                Set<String> stringSet = sharedPreferences.getStringSet("menu_filter_tooltip_asset_ids", set2);
                if (stringSet != null) {
                    set2 = stringSet;
                }
                in.swiggy.android.instamart_tooltip_kit.u.r(context4, sharedPreferences, CollectionsKt.E0(set2));
                if (((Boolean) igVar2.z.getF87262a()).booleanValue()) {
                    in.swiggy.android.instamart_tooltip_kit.u.v(view2.getContext(), igVar2.f35071c, sharedPreferences, igVar2.f35074f, in.swiggy.android.commonsui.utils.dls.j.b(igVar2.f35072d, false, null, null, false, false, 511));
                }
                return new i6(igVar2, 4);
            default:
                LifecycleOwner lifecycleOwner = (LifecycleOwner) this.b;
                final pb pbVar = (pb) this.f35608c;
                ((androidx.compose.runtime.d0) obj).getClass();
                LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: in.swiggy.android.compose.screen.host.wd
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                        lifecycleOwner2.getClass();
                        event.getClass();
                        int i15 = ee.f34878a[event.ordinal()];
                        pb pbVar2 = pbVar;
                        if (i15 == 1) {
                            pbVar2.h4();
                        } else {
                            if (i15 != 2) {
                                return;
                            }
                            pbVar2.g4();
                        }
                    }
                };
                lifecycleOwner.getLifecycle().addObserver(lifecycleEventObserver);
                if (lifecycleOwner.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)) {
                    pbVar.h4();
                }
                return new q2(i5, lifecycleOwner, lifecycleEventObserver, pbVar);
        }
    }

    public /* synthetic */ t7(int i2, Object obj, Object obj2) {
        this.f35607a = i2;
        this.b = obj;
        this.f35608c = obj2;
    }
}
