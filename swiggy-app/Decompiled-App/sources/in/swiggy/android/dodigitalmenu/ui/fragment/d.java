package in.swiggy.android.dodigitalmenu.ui.fragment;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager2.widget.ViewPager2;
import com.facebook.shimmer.ShimmerFrameLayout;
import in.swiggy.android.dish.pdp.fragment.MenuComboPdpFragment;
import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;
import in.swiggy.android.dodigitalmenu.viewmodel.e0;
import in.swiggy.android.dodigitalmenu.viewmodel.h0;
import in.swiggy.android.dodigitalmenu.viewmodel.m0;
import in.swiggy.android.dodigitalmenu.viewmodel.z;
import in.swiggy.android.feature.offers.newsortfilter.FilterBottomSheetDiscoveryFragment;
import in.swiggy.android.menucommons.datamodel.g1;
import in.swiggy.android.menucommons.datamodel.x;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalMenu.model.CategoryParentTypeMapperData;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalMenu.model.CategoryParentTypeMapperEntity;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalMenu.model.ParentType;
import in.swiggy.android.tejas.dinersone.feature.dineout.parentcategory.model.CategoryInfo;
import in.swiggy.android.tejas.dinersone.feature.dineout.parentcategory.model.ParentCategoryItem;
import in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.ui.SideNavigationMenuBarWidget;
import in.swiggy.dls.dodigitalmenu.databinding.m;
import in.swiggy.dls.dodigitalmenu.databinding.o;
import in.swiggy.dls.dodigitalmenu.databinding.p;
import in.swiggy.dls.dodigitalmenu.databinding.q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46193a;
    public final /* synthetic */ in.swiggy.android.dodigitalmenu.manager.observer.a b;

    public /* synthetic */ d(in.swiggy.android.dodigitalmenu.manager.observer.a aVar, int i2) {
        this.f46193a = i2;
        this.b = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x011c  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction;
        ViewStub viewStub;
        ViewPager2 viewPager2;
        in.swiggy.android.menu.category.b bVar;
        ViewStub viewStub2;
        Context f30397e;
        p pVar;
        p pVar2;
        ShimmerFrameLayout shimmerFrameLayout;
        FragmentManager fragmentManagerJ;
        CategoryParentTypeMapperEntity categoryParentTypeMapperEntity;
        CategoryParentTypeMapperData data;
        List<ParentType> parentTypes;
        ParentType parentType;
        List<ParentCategoryItem> info;
        ParentCategoryItem parentCategoryItem;
        in.swiggy.android.tejas.feature.scenefloatingwidget.model.d dVar;
        String screenName;
        String impressionObjectName;
        String strC;
        Object next;
        in.swiggy.android.tejas.feature.scenefloatingwidget.model.e eVarF;
        int i2 = this.f46193a;
        String str = "";
        boolean z = true;
        id = null;
        id = null;
        id = null;
        String id = null;
        in.swiggy.android.dodigitalmenu.manager.observer.a aVar = this.b;
        switch (i2) {
            case 0:
                DoDigitalMenuFragment doDigitalMenuFragment = (DoDigitalMenuFragment) aVar;
                j jVar = DoDigitalMenuFragment.Companion;
                if (((in.swiggy.android.dodigitalmenu.model.l) obj).a() && !doDigitalMenuFragment.g2) {
                    doDigitalMenuFragment.g2 = true;
                    if (doDigitalMenuFragment.c0 == null && (viewStub = (ViewStub) ((in.swiggy.dls.dodigitalmenu.databinding.e) doDigitalMenuFragment.t1()).C.f6552a) != null) {
                        viewStub.inflate();
                    }
                    q qVar = doDigitalMenuFragment.c0;
                    if (qVar != null) {
                        p pVar3 = qVar.B;
                        SideNavigationMenuBarWidget sideNavigationMenuBarWidget = qVar.D;
                        sideNavigationMenuBarWidget.setAlpha(1.0f);
                        sideNavigationMenuBarWidget.setVisibility(0);
                        e0 e0Var = (e0) doDigitalMenuFragment.u1();
                        String str2 = e0Var.C0;
                        boolean zE = Intrinsics.e(e0Var.U1.get(str2 != null ? str2 : ""), Boolean.TRUE);
                        pVar3.f10142e.setVisibility(0);
                        LinearLayout linearLayout = pVar3.y;
                        LinearLayout linearLayout2 = pVar3.x;
                        LinearLayout linearLayout3 = pVar3.z;
                        o oVar = pVar3.w;
                        if (zE) {
                            oVar.f10142e.setVisibility(0);
                            linearLayout2.setVisibility(8);
                            linearLayout.setVisibility(8);
                            linearLayout3.setVisibility(8);
                        } else {
                            oVar.f10142e.setVisibility(8);
                            linearLayout2.setVisibility(8);
                            if (((Boolean) n.z(EmptyCoroutineContext.f87364a, new DoDigitalMenuFragment$showShimmer$1$isMxNView$1(doDigitalMenuFragment, null))).booleanValue()) {
                                linearLayout.setVisibility(8);
                                linearLayout3.setVisibility(0);
                            } else {
                                linearLayout.setVisibility(0);
                                linearLayout3.setVisibility(8);
                            }
                        }
                    }
                    doDigitalMenuFragment.L1();
                    View view = doDigitalMenuFragment.e2;
                    if (view != null && (viewPropertyAnimatorAnimate = view.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(300L)) != null && (viewPropertyAnimatorWithEndAction = duration.withEndAction(new a(doDigitalMenuFragment, 4))) != null) {
                        viewPropertyAnimatorWithEndAction.start();
                    }
                }
                return Unit.f87273a;
            case 1:
                return DoDigitalMenuFragment.A1((DoDigitalMenuFragment) aVar, (Boolean) obj);
            case 2:
                DoDigitalMenuFragment doDigitalMenuFragment2 = (DoDigitalMenuFragment) aVar;
                in.swiggy.dls.componentkit.snackbar.datamodels.g gVar = (in.swiggy.dls.componentkit.snackbar.datamodels.g) obj;
                j jVar2 = DoDigitalMenuFragment.Companion;
                if (gVar != null) {
                    View view2 = doDigitalMenuFragment2.getView();
                    if (view2 != null) {
                        in.swiggy.dls.componentkit.snackbar.helpers.c.e(view2, gVar, null, 260.0f, true, 4).c();
                    }
                    ((e0) doDigitalMenuFragment2.u1()).W2.postValue(null);
                }
                return Unit.f87273a;
            case 3:
                DoDigitalMenuFragment doDigitalMenuFragment3 = (DoDigitalMenuFragment) aVar;
                j jVar3 = DoDigitalMenuFragment.Companion;
                e0 e0Var2 = (e0) doDigitalMenuFragment3.u1();
                boolean zE2 = Intrinsics.e((Boolean) obj, Boolean.TRUE);
                in.swiggy.android.dodigitalmenu.mapper.e eVar = e0Var2.f46401k;
                in.swiggy.android.mxn.grid.helpers.f fVar = e0Var2.j2;
                ObservableBoolean observableBoolean = e0Var2.q2;
                if (e0Var2.f2 != zE2) {
                    e0Var2.f2 = zE2;
                    if (zE2) {
                        observableBoolean.f(false);
                        fVar.m();
                        e0Var2.L4();
                        in.swiggy.android.menu.category.b bVar2 = (in.swiggy.android.menu.category.b) eVar.f45956j.b;
                        if (bVar2 != null) {
                            bVar2.c();
                        }
                    } else {
                        ObservableBoolean observableBoolean2 = e0Var2.M;
                        e0Var2.g5();
                        if (observableBoolean.b) {
                            observableBoolean2.f(true);
                            observableBoolean2.b();
                            fVar.n();
                        }
                        if (e0Var2.c1 && (bVar = (in.swiggy.android.menu.category.b) eVar.f45956j.b) != null) {
                            bVar.d();
                        }
                    }
                }
                q qVar2 = doDigitalMenuFragment3.c0;
                if (qVar2 != null && (viewPager2 = qVar2.L) != null) {
                    viewPager2.setUserInputEnabled(!((e0) doDigitalMenuFragment3.u1()).f2);
                }
                return Unit.f87273a;
            case 4:
                j jVar4 = DoDigitalMenuFragment.Companion;
                ((Unit) obj).getClass();
                e0 e0Var3 = (e0) ((DoDigitalMenuFragment) aVar).u1();
                if (e0Var3.n2.length() != 0 && e0Var3.o2.length() != 0) {
                    ObservableBoolean observableBoolean3 = e0Var3.M;
                    e0Var3.j2.m();
                    e0Var3.L4();
                    in.swiggy.android.menu.category.b bVar3 = (in.swiggy.android.menu.category.b) e0Var3.f46401k.f45956j.b;
                    if (bVar3 != null) {
                        bVar3.c();
                    }
                    e0Var3.K.clear();
                    e0Var3.J.clear();
                    e0Var3.I.clear();
                    e0Var3.e1.clear();
                    e0Var3.g1.clear();
                    e0Var3.y1.clear();
                    e0Var3.U1 = p0.c();
                    e0Var3.c0 = EmptyList.f87280a;
                    e0Var3.C1 = null;
                    e0Var3.T1 = null;
                    e0Var3.a2 = null;
                    e0Var3.c1 = false;
                    e0Var3.H.f(-1);
                    MutableLiveData mutableLiveData = e0Var3.S2;
                    Boolean bool = Boolean.FALSE;
                    mutableLiveData.setValue(bool);
                    e0Var3.V2.setValue(bool);
                    e0Var3.Q2.setValue(in.swiggy.android.dodigitalmenu.model.h.f45978a);
                    e0Var3.Q4();
                    observableBoolean3.f(true);
                    observableBoolean3.b();
                    e0Var3.D4();
                    in.swiggy.android.dodigitalmenu.viewmodel.l lVar = e0Var3.h3;
                    if (lVar != null) {
                        lVar.f46440h.f(true);
                    }
                    e0Var3.B4(e0Var3.n2, e0Var3.o2);
                }
                return Unit.f87273a;
            case 5:
                DoDigitalMenuFragment doDigitalMenuFragment4 = (DoDigitalMenuFragment) aVar;
                in.swiggy.android.dodigitalmenu.viewmodel.i iVar = (in.swiggy.android.dodigitalmenu.viewmodel.i) obj;
                if (iVar != null) {
                    if (doDigitalMenuFragment4.p0 == null && (viewStub2 = (ViewStub) ((in.swiggy.dls.dodigitalmenu.databinding.e) doDigitalMenuFragment4.t1()).z.f6552a) != null) {
                        viewStub2.inflate();
                    }
                    m mVar = doDigitalMenuFragment4.p0;
                    if (mVar != null) {
                        final in.swiggy.android.dodigitalmenu.model.contextTrigger.a aVarR3 = iVar.R3();
                        mVar.Z(aVarR3);
                        mVar.w.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.android.dodigitalmenu.ui.fragment.f
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view3) {
                                j jVar5 = DoDigitalMenuFragment.Companion;
                                aVarR3.f45974h.invoke();
                            }
                        });
                    }
                } else {
                    j jVar5 = DoDigitalMenuFragment.Companion;
                }
                doDigitalMenuFragment4.M1();
                return Unit.f87273a;
            case 6:
                j jVar6 = DoDigitalMenuFragment.Companion;
                ((DoDigitalMenuFragment) aVar).M1();
                return Unit.f87273a;
            case 7:
                DoDigitalMenuFragment doDigitalMenuFragment5 = (DoDigitalMenuFragment) aVar;
                String str3 = (String) obj;
                j jVar7 = DoDigitalMenuFragment.Companion;
                if (str3 != null && (f30397e = doDigitalMenuFragment5.getF30397e()) != null) {
                    in.swiggy.android.orderdetails.utils.b.a0(f30397e, str3, 0);
                }
                return Unit.f87273a;
            case 8:
                DoDigitalMenuFragment doDigitalMenuFragment6 = (DoDigitalMenuFragment) aVar;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                j jVar8 = DoDigitalMenuFragment.Companion;
                if (zBooleanValue) {
                    doDigitalMenuFragment6.C1();
                    doDigitalMenuFragment6.L1();
                    q qVar3 = doDigitalMenuFragment6.c0;
                    if (qVar3 != null && (pVar2 = qVar3.B) != null && (shimmerFrameLayout = pVar2.A) != null) {
                        shimmerFrameLayout.stopShimmer();
                    }
                    q qVar4 = doDigitalMenuFragment6.c0;
                    View view3 = (qVar4 == null || (pVar = qVar4.B) == null) ? null : pVar.f10142e;
                    ViewParent parent = view3 != null ? view3.getParent() : null;
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        viewGroup.removeView(view3);
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 9:
                DoDigitalMenuFragment doDigitalMenuFragment7 = (DoDigitalMenuFragment) aVar;
                g1 g1Var = (g1) obj;
                j jVar9 = DoDigitalMenuFragment.Companion;
                g1Var.getClass();
                if (g1Var instanceof x) {
                    FragmentManager parentFragmentManager = doDigitalMenuFragment7.getParentFragmentManager();
                    Fragment fragmentFindFragmentByTag = parentFragmentManager.findFragmentByTag("MenuItemDetailsBottomSheetV4Fragment");
                    if ((fragmentFindFragmentByTag instanceof MenuItemDetailsBottomSheetV4Fragment ? (MenuItemDetailsBottomSheetV4Fragment) fragmentFindFragmentByTag : null) == null && !parentFragmentManager.isDestroyed() && !parentFragmentManager.isStateSaved()) {
                        int i3 = MenuItemDetailsBottomSheetV4Fragment.j2;
                        x xVar = (x) g1Var;
                        MenuItem menuItem = xVar.b;
                        Restaurant restaurant = xVar.f56114c;
                        AnalyticsData analyticsData = xVar.f56115d;
                        in.swiggy.android.cartkit.interfaces.a aVar2 = doDigitalMenuFragment7.f2;
                        if (aVar2 == null) {
                            Intrinsics.l("cartCommunicationService");
                            throw null;
                        }
                        MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4FragmentM = in.swiggy.android.commonapp.navigator.a.m(menuItem, restaurant, analyticsData, aVar2, false, null, null, new in.swiggy.android.dochatbot.viewmodels.f(11), null, xVar.f56116e, null, null, xVar.f56117f, null, null, 243184);
                        menuItemDetailsBottomSheetV4FragmentM.i2 = doDigitalMenuFragment7.b2;
                        in.swiggy.android.dodineoutwidgets.di.a.M(menuItemDetailsBottomSheetV4FragmentM, parentFragmentManager, "MenuItemDetailsBottomSheetV4Fragment", false);
                    }
                } else if ((g1Var instanceof in.swiggy.android.menucommons.datamodel.q) && (fragmentManagerJ = in.swiggy.android.dodineoutwidgets.di.a.J(doDigitalMenuFragment7)) != null) {
                    Fragment fragmentFindFragmentByTag2 = fragmentManagerJ.findFragmentByTag("MenuComboPdpFragment");
                    if ((fragmentFindFragmentByTag2 instanceof MenuComboPdpFragment ? (MenuComboPdpFragment) fragmentFindFragmentByTag2 : null) == null && !fragmentManagerJ.isDestroyed() && !fragmentManagerJ.isStateSaved()) {
                        in.swiggy.android.dodineoutwidgets.di.a.M(in.swiggy.android.commonapp.navigator.e.n(MenuComboPdpFragment.a2, ((in.swiggy.android.menucommons.datamodel.q) g1Var).f56088a, null, 6), fragmentManagerJ, "MenuComboPdpFragment", false);
                    }
                }
                return Unit.f87273a;
            case 10:
                DoDigitalMenuFragment doDigitalMenuFragment8 = (DoDigitalMenuFragment) aVar;
                if (((Boolean) obj).booleanValue()) {
                    doDigitalMenuFragment8.y1 = true;
                    doDigitalMenuFragment8.I1();
                } else {
                    j jVar10 = DoDigitalMenuFragment.Companion;
                    z = false;
                }
                return Boolean.valueOf(z);
            case 11:
                DoDigitalMenuFragment doDigitalMenuFragment9 = (DoDigitalMenuFragment) aVar;
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                j jVar11 = DoDigitalMenuFragment.Companion;
                if (zBooleanValue2) {
                    e0 e0Var4 = (e0) doDigitalMenuFragment9.u1();
                    if (!Intrinsics.e(e0Var4.S2.getValue(), Boolean.TRUE)) {
                        m0 m0Var = e0Var4.a2;
                        if (m0Var == null) {
                            categoryParentTypeMapperEntity = e0Var4.C1;
                            if (categoryParentTypeMapperEntity != null && (data = categoryParentTypeMapperEntity.getData()) != null && (parentTypes = data.getParentTypes()) != null && (parentType = (ParentType) CollectionsKt.firstOrNull(parentTypes)) != null) {
                                id = parentType.getId();
                            }
                        } else {
                            CategoryInfo info2 = m0Var.f46451a.getData().getInfo();
                            String id2 = (info2 == null || (info = info2.getInfo()) == null || (parentCategoryItem = (ParentCategoryItem) CollectionsKt.firstOrNull(info)) == null) ? null : parentCategoryItem.getId();
                            if (id2 == null) {
                                categoryParentTypeMapperEntity = e0Var4.C1;
                                if (categoryParentTypeMapperEntity != null) {
                                    id = parentType.getId();
                                }
                            } else {
                                id = id2;
                            }
                        }
                        if (id != null) {
                            e0Var4.F4(id);
                        }
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 12:
                final DoDigitalMenuFragment doDigitalMenuFragment10 = (DoDigitalMenuFragment) aVar;
                z zVar = (z) obj;
                j jVar12 = DoDigitalMenuFragment.Companion;
                zVar.getClass();
                int i4 = FilterBottomSheetDiscoveryFragment.y1;
                in.swiggy.android.dodineoutwidgets.di.a.M(in.swiggy.android.commonapp.navigator.e.p(zVar.f46512a, zVar.b, zVar.f46513c, zVar.f46514d, null, null, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.dodigitalmenu.ui.fragment.e
                    @Override // kotlin.jvm.functions.c
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        HashMap map;
                        Set setKeySet;
                        HashMap map2 = (HashMap) obj3;
                        HashMap map3 = (HashMap) obj4;
                        j jVar13 = DoDigitalMenuFragment.Companion;
                        map2.getClass();
                        e0 e0Var5 = (e0) doDigitalMenuFragment10.u1();
                        e0Var5.getClass();
                        ObservableField observableField = e0Var5.r2;
                        in.swiggy.android.feature.search.facets.f fVar2 = (in.swiggy.android.feature.search.facets.f) observableField.b;
                        if (fVar2 != null) {
                            HashMap map4 = fVar2.c0;
                            if (map3 != null && (setKeySet = map3.keySet()) != null) {
                                Iterator it = setKeySet.iterator();
                                while (it.hasNext()) {
                                    map4.remove((String) it.next());
                                }
                            }
                            for (Map.Entry entry : map2.entrySet()) {
                                String str4 = (String) entry.getKey();
                                List list = (List) entry.getValue();
                                if (list.isEmpty()) {
                                    map4.remove(str4);
                                } else {
                                    map4.put(str4, list);
                                }
                            }
                        }
                        in.swiggy.android.feature.search.facets.f fVar3 = (in.swiggy.android.feature.search.facets.f) observableField.b;
                        if (fVar3 != null && (map = fVar3.c0) != null) {
                            map2 = map;
                        }
                        e0Var5.X3(new HashMap(map2), true);
                        return Unit.f87273a;
                    }
                }, 1408), doDigitalMenuFragment10.getChildFragmentManager(), "sortFilterBottomSheet", false);
                return Unit.f87273a;
            default:
                h0 h0Var = (h0) aVar;
                String str4 = (String) obj;
                j jVar13 = DoDigitalMenuFragment.Companion;
                str4.getClass();
                in.swiggy.android.tejas.feature.scenefloatingwidget.model.b bVar4 = h0Var.f46407d;
                ArrayList arrayListF = bVar4.a().f();
                if (arrayListF != null) {
                    Iterator it = arrayListF.iterator();
                    do {
                        if (it.hasNext()) {
                            next = it.next();
                            eVarF = ((in.swiggy.android.tejas.feature.scenefloatingwidget.model.d) next).f();
                        } else {
                            next = null;
                        }
                        dVar = (in.swiggy.android.tejas.feature.scenefloatingwidget.model.d) next;
                    } while (!Intrinsics.e(eVarF != null ? eVarF.a() : null, str4));
                    dVar = (in.swiggy.android.tejas.feature.scenefloatingwidget.model.d) next;
                } else {
                    dVar = null;
                }
                if (dVar != null && (strC = dVar.c()) != null) {
                    str = strC;
                }
                in.swiggy.android.dodigitalmenu.manager.i iVar2 = in.swiggy.android.dodigitalmenu.manager.j.f45941a;
                in.swiggy.android.dodigitalmenu.manager.j.b(new in.swiggy.android.dodigitalmenu.manager.b(str, str4));
                AnalyticsData analyticsDataB = bVar4.a().b();
                String strR3 = h0Var.R3(analyticsDataB != null ? analyticsDataB.getContext() : null);
                in.swiggy.android.analytics.interfaces.a aVar3 = h0Var.f46409f;
                if (analyticsDataB == null || (screenName = analyticsDataB.getScreenName()) == null) {
                    screenName = h0Var.f46408e;
                }
                String str5 = screenName;
                if (analyticsDataB == null || (impressionObjectName = analyticsDataB.getImpressionObjectName()) == null) {
                    impressionObjectName = "cashback-callout";
                }
                h0Var.f46409f.d(aVar3.f(9999, str5, impressionObjectName, str4, strR3));
                return Unit.f87273a;
        }
    }
}
