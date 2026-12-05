package androidx.recyclerview.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MediatorLiveData;
import com.afollestad.materialdialogs.internal.list.DialogRecyclerView;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.apputils.scenes.ScenesState;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.contextualtriggerkit.models.ContextualTriggerState;
import in.swiggy.android.discovery.overlay.OverlayState;
import in.swiggy.android.feature.home.stackedwidget.DineoutSlidingSelectorLayout;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.imPdp.views.IMPdpChildLayout;
import in.swiggy.android.imshoppinglist.shoppingListV2.search.fragment.ShoppingListSearchFragmentName;
import in.swiggy.android.imshoppinglist.shoppingListV2.search.fragment.ShoppingListSearchFragmentViewModel;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.mndutils.navigation.m4;
import in.swiggy.android.searchresults.instamartoos.OutOfStockFragment;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.OrderabilityCommunication;
import in.swiggy.android.tejas.commons.gradient.LinearGradientWithOrientation;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MenuType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantBackgroundOverlay;
import in.swiggy.android.view.ContextualTriggerView;
import in.swiggy.android.widget_item_dinersone_restaurant.view.DineoutRestaurantListingItemV2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class u extends i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11564a;
    public final Object b;

    public /* synthetic */ u(Object obj, int i2) {
        this.f11564a = i2;
        this.b = obj;
    }

    private final void h(RecyclerView recyclerView, int i2, int i3) {
        ShoppingListSearchFragmentViewModel shoppingListSearchFragmentViewModel = (ShoppingListSearchFragmentViewModel) this.b;
        ShoppingListSearchFragmentName shoppingListSearchFragmentName = shoppingListSearchFragmentViewModel.s;
        ShoppingListSearchFragmentName shoppingListSearchFragmentName2 = ShoppingListSearchFragmentName.SHOPPING_LIST_SEARCH_AUTO_SUGGEST;
        ObservableBoolean observableBoolean = shoppingListSearchFragmentViewModel.n;
        if (shoppingListSearchFragmentName == shoppingListSearchFragmentName2) {
            observableBoolean.f(false);
        } else {
            observableBoolean.f(recyclerView.canScrollVertically(-1));
        }
        if (shoppingListSearchFragmentViewModel.s == ShoppingListSearchFragmentName.SHOPPING_LIST_SEARCH_SEARCH_RESULT) {
            d1 layoutManager = recyclerView.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            int iD1 = linearLayoutManager != null ? linearLayoutManager.d1() : -1;
            if (iD1 != -1) {
                View viewC = linearLayoutManager != null ? linearLayoutManager.C(iD1) : null;
                if (viewC == null || in.swiggy.android.nux.loginlimit.h.F(viewC) <= 90.0d) {
                    return;
                }
                shoppingListSearchFragmentViewModel.R3().f(iD1, false);
            }
        }
    }

    private final void i(RecyclerView recyclerView, int i2, int i3) {
        in.swiggy.android.irctc.fragment.d dVar = (in.swiggy.android.irctc.fragment.d) this.b;
        d1 layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        int iC1 = linearLayoutManager != null ? linearLayoutManager.c1() : -1;
        if (iC1 != -1 && iC1 == dVar.Z.size() - 1) {
            dVar.w5(recyclerView);
        }
        int iB1 = linearLayoutManager != null ? linearLayoutManager.b1() : -1;
        if (iB1 == -1) {
            return;
        }
        int i4 = dVar.e6;
        boolean z = i4 == 0;
        dVar.e6 = iB1;
        boolean z2 = iB1 == 0;
        if (i4 == -1 || z2 != z) {
            dVar.o6(new in.swiggy.android.feature.collection.navigation.t(z2));
            dVar.X7.f(!z2);
        }
        dVar.e6(iB1, linearLayoutManager);
    }

    /* JADX WARN: Code duplicated, block: B:145:0x0213  */
    /* JADX WARN: Code duplicated, block: B:358:0x0588  */
    /* JADX WARN: Code duplicated, block: B:368:0x059f  */
    /* JADX WARN: Code duplicated, block: B:369:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:370:0x05a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:371:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:372:0x05aa  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v57 */
    /* JADX WARN: Type inference failed for: r10v58, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v59 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r3v1, types: [androidx.databinding.ObservableBoolean] */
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
    private final void j(RecyclerView recyclerView, int i2, int i3) {
        Lazy lazy;
        int i4;
        View viewC;
        boolean z;
        List listA;
        boolean z2;
        RestaurantBackgroundOverlay restaurantBackgroundOverlay;
        LinearGradientWithOrientation linearGradientWithOrientationA;
        Restaurant restaurant;
        Restaurant restaurant2;
        String str;
        Restaurant restaurant3;
        Restaurant restaurant4;
        boolean z3;
        int iIntValue;
        int i5;
        int i6;
        View viewC2;
        boolean z4;
        int iIntValue2;
        boolean z5;
        boolean z6;
        boolean z7;
        View viewC3;
        View viewC4;
        Restaurant restaurant5;
        String str2;
        Restaurant restaurant6;
        Restaurant restaurant7;
        View viewC5;
        in.swiggy.android.menupage.viewmodel.s sVar = (in.swiggy.android.menupage.viewmodel.s) this.b;
        Lazy lazy2 = sVar.W3;
        ObservableBoolean observableBoolean = sVar.u4;
        ObservableField observableField = sVar.r4;
        in.swiggy.android.menupage.viewmodel.z zVar = sVar.L4;
        ObservableField observableField2 = sVar.T1;
        in.swiggy.android.menupage.viewmodel.d dVar = sVar.M4;
        ObservableArrayList observableArrayList = sVar.k4;
        ObservableBoolean observableBoolean2 = sVar.B2;
        if (observableBoolean2.b) {
            recyclerView.C0();
            observableBoolean2.f(false);
        }
        d1 layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        int iY0 = linearLayoutManager != null ? linearLayoutManager.Y0() : -1;
        int iB1 = linearLayoutManager != null ? linearLayoutManager.b1() : -1;
        int iD1 = linearLayoutManager != null ? linearLayoutManager.d1() : -1;
        if (sVar.b5()) {
            ObservableBoolean observableBoolean3 = sVar.C2;
            int iY1 = linearLayoutManager != null ? linearLayoutManager.Y0() : -1;
            i4 = -1;
            if (i3 >= 0) {
                int iC1 = linearLayoutManager != null ? linearLayoutManager.c1() : -1;
                if (sVar.Y4().f56023c.b && observableArrayList.indexOf(sVar.c5().g1) < iC1) {
                    iC1 -= 2;
                }
                if (sVar.Y4().f56023c.b && iC1 > 0 && (observableArrayList.get(iC1) instanceof in.swiggy.android.menupage.viewmodel.x)) {
                    observableBoolean3.f(true);
                    in.swiggy.android.menupage.viewmodel.x xVar = sVar.c5().g1;
                    if (xVar != null) {
                        xVar.U3(true);
                    }
                } else {
                    observableBoolean3.f(false);
                    in.swiggy.android.menupage.viewmodel.x xVar2 = sVar.c5().g1;
                    if (xVar2 != null) {
                        xVar2.U3(false);
                    }
                }
                lazy = lazy2;
            } else if (sVar.x3) {
                int iIndexOf = observableArrayList.indexOf(sVar.c5().g1);
                lazy = lazy2;
                if (((linearLayoutManager == null || (viewC5 = linearLayoutManager.C(iIndexOf)) == null) ? 0 : viewC5.getBottom()) >= sVar.e3 && iY1 <= observableArrayList.indexOf(sVar.c5().g1)) {
                    recyclerView.C0();
                    sVar.Y4().f56023c.f(true);
                    dVar.u.f(iIndexOf + 1);
                    dVar.u.b();
                    sVar.D2.f(true);
                    observableBoolean3.f(true);
                    sVar.x3 = false;
                    in.swiggy.android.menupage.viewmodel.x xVar3 = sVar.c5().g1;
                    if (xVar3 != null) {
                        xVar3.U3(true);
                    }
                    if (zVar.u.b) {
                        zVar.w.f(true);
                    }
                    observableField.f(Boolean.TRUE);
                }
            } else {
                lazy = lazy2;
                int iC2 = linearLayoutManager != null ? linearLayoutManager.c1() : -1;
                if (observableBoolean3.b && iC2 < observableArrayList.indexOf(sVar.c5().g1)) {
                    observableBoolean3.f(false);
                }
            }
        } else {
            lazy = lazy2;
            i4 = -1;
        }
        if (observableArrayList.size() == 0 || iY0 < 0 || iY0 >= observableArrayList.size() || iB1 < 0 || iB1 >= observableArrayList.size()) {
            return;
        }
        sVar.c4 = iY0;
        if (observableArrayList.get(iB1) instanceof in.swiggy.android.feature.home.grid.nativemn.b) {
            Object obj = observableArrayList.get(iB1);
            obj.getClass();
            in.swiggy.android.feature.home.grid.nativemn.b bVar = (in.swiggy.android.feature.home.grid.nativemn.b) obj;
            if (i3 > 0) {
                bVar.s1();
            }
        }
        if (observableArrayList == null || !observableArrayList.isEmpty()) {
            Iterator it = observableArrayList.iterator();
            while (it.hasNext()) {
                if (((in.swiggy.android.mvvm.base.a) it.next()) instanceof in.swiggy.android.menu.header.h0) {
                    Object objFirstOrNull = CollectionsKt.firstOrNull(observableArrayList);
                    in.swiggy.android.menu.header.h0 h0Var = objFirstOrNull instanceof in.swiggy.android.menu.header.h0 ? (in.swiggy.android.menu.header.h0) objFirstOrNull : null;
                    boolean z8 = ((h0Var == null || (restaurant4 = h0Var.f55884l) == null) ? null : restaurant4.menuType) == MenuType.CAFE;
                    boolean z9 = ((h0Var == null || (restaurant3 = h0Var.f55884l) == null) ? null : restaurant3.menuType) == MenuType.HOMESTYLE_FOOD;
                    sVar.y3 = z9;
                    dVar.P = z8;
                    dVar.Q = z9;
                    if (h0Var != null && (restaurant2 = h0Var.f55884l) != null && (str = restaurant2.mId) != null) {
                        dVar.R = str;
                    }
                    if (iY0 == 0) {
                        if (h0Var != null && sVar.b4 == null) {
                            sVar.b4 = Boolean.valueOf(com.google.android.play.core.appupdate.b.z0(h0Var.f55884l.backgroundImage));
                        }
                        Object obj2 = observableField2.b;
                        Boolean bool = Boolean.FALSE;
                        if (!Intrinsics.e(obj2, bool)) {
                            if (sVar.L.b()) {
                                if ((h0Var == null || (restaurant = h0Var.f55884l) == null) ? false : Intrinsics.e(restaurant.hideGroupOrder, Boolean.TRUE)) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                            } else {
                                z = true;
                            }
                            Restaurant restaurantA = sVar.Z4().a();
                            if (restaurantA == null || (restaurantBackgroundOverlay = restaurantA.restaurantBackgroundOverlay) == null || (linearGradientWithOrientationA = restaurantBackgroundOverlay.getLinearGradient()) == null || (listA = linearGradientWithOrientationA.getColors()) == null) {
                                listA = EmptyList.f87280a;
                            }
                            listA.getClass();
                            List list = listA;
                            if (!(list instanceof Collection) || !list.isEmpty()) {
                                Iterator it2 = list.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (((String) it2.next()).length() != 0) {
                                            if (listA.size() >= 2) {
                                                z2 = true;
                                                break;
                                            }
                                        }
                                    }
                                    z2 = false;
                                    break;
                                }
                            }
                            z2 = false;
                            break;
                            if ((Intrinsics.e(sVar.b4, Boolean.TRUE) || z2) && !sVar.y3 && z) {
                                sVar.Y4().j();
                            }
                            observableField2.f(bool);
                        }
                    } else {
                        if (h0Var != null && sVar.b4 == null) {
                            sVar.b4 = Boolean.valueOf(com.google.android.play.core.appupdate.b.z0(h0Var.f55884l.backgroundImage));
                        }
                        if (!Intrinsics.e((Boolean) sVar.c5().Y1.b, Boolean.TRUE) || recyclerView.computeVerticalScrollOffset() > 70) {
                            sVar.x5();
                        }
                    }
                    if (!Intrinsics.e((Boolean) sVar.c5().Y1.b, Boolean.TRUE)) {
                        break;
                    }
                    d1 layoutManager2 = recyclerView.getLayoutManager();
                    LinearLayoutManager linearLayoutManager2 = layoutManager2 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager2 : null;
                    int iB2 = linearLayoutManager2 != null ? linearLayoutManager2.b1() : i4;
                    if (observableBoolean.b || iB2 != 0) {
                        break;
                        break;
                    }
                    int top = (linearLayoutManager2 == null || (viewC = linearLayoutManager2.C(1)) == null) ? 0 : viewC.getTop();
                    if (top < 0) {
                        top = 0;
                    }
                    sVar.U4().s.f(((in.swiggy.android.commons.utils.contextservice.b) sVar.V3()).b.c() - (sVar.f4().n(in.swiggy.android.commonsui.ui.g.dimen_40dp) + top));
                    sVar.U4().t.f(true);
                    break;
                }
            }
        }
        if (observableArrayList != null && observableArrayList.isEmpty()) {
            z3 = false;
            break;
        }
        Iterator it3 = observableArrayList.iterator();
        while (true) {
            if (!it3.hasNext()) {
                z3 = false;
                break;
            } else if (((in.swiggy.android.mvvm.base.a) it3.next()) instanceof in.swiggy.android.menu.header.l0) {
                z3 = true;
                break;
            }
        }
        if (z3) {
            Object objFirstOrNull2 = CollectionsKt.firstOrNull(observableArrayList);
            in.swiggy.android.menu.header.l0 l0Var = objFirstOrNull2 instanceof in.swiggy.android.menu.header.l0 ? (in.swiggy.android.menu.header.l0) objFirstOrNull2 : null;
            boolean z10 = ((l0Var == null || (restaurant7 = l0Var.f55922m) == null) ? null : restaurant7.menuType) == MenuType.CAFE;
            boolean z11 = ((l0Var == null || (restaurant6 = l0Var.f55922m) == null) ? null : restaurant6.menuType) == MenuType.HOMESTYLE_FOOD;
            sVar.y3 = z11;
            dVar.P = z10;
            dVar.Q = z11;
            if (l0Var != null && (restaurant5 = l0Var.f55922m) != null && (str2 = restaurant5.mId) != null) {
                dVar.R = str2;
            }
            if (iY0 == 0) {
                Object obj3 = observableField2.b;
                Boolean bool2 = Boolean.FALSE;
                if (!Intrinsics.e(obj3, bool2)) {
                    sVar.Y4().j();
                    observableField2.f(bool2);
                }
            } else if (!Intrinsics.e((Boolean) sVar.c5().Y1.b, Boolean.TRUE) || recyclerView.computeVerticalScrollOffset() > 70) {
                sVar.x5();
            }
            if (Intrinsics.e((Boolean) sVar.c5().Y1.b, Boolean.TRUE)) {
                d1 layoutManager3 = recyclerView.getLayoutManager();
                LinearLayoutManager linearLayoutManager3 = layoutManager3 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager3 : null;
                int iB3 = linearLayoutManager3 != null ? linearLayoutManager3.b1() : i4;
                if (!observableBoolean.b && iB3 == 0) {
                    int top2 = (linearLayoutManager3 == null || (viewC4 = linearLayoutManager3.C(1)) == null) ? 0 : viewC4.getTop();
                    if (top2 < 0) {
                        top2 = 0;
                    }
                    sVar.U4().s.f(((in.swiggy.android.commons.utils.contextservice.b) sVar.V3()).b.c() - (sVar.f4().n(in.swiggy.android.commonsui.ui.g.dimen_40dp) + top2));
                    sVar.U4().t.f(true);
                }
            }
        }
        View viewFindViewById = recyclerView.getRootView().findViewById(in.swiggy.android.menupage.i.sticky_layout);
        in.swiggy.android.menupage.usecase.impl.a aVar = (in.swiggy.android.menupage.usecase.impl.a) sVar.Z2.getF87262a();
        viewFindViewById.getClass();
        in.swiggy.android.menupage.viewmodel.j jVar = aVar.b;
        List list2 = aVar.f56714a;
        Integer numValueOf = Integer.valueOf(i4);
        IntRange intRange = new IntRange(iB1, iD1, 1);
        ArrayList arrayList = new ArrayList();
        Iterator it4 = intRange.iterator();
        while (((kotlin.ranges.j) it4).f87490c) {
            Object next = ((kotlin.collections.k0) it4).next();
            View view = viewFindViewById;
            int iIntValue3 = ((Number) next).intValue();
            Iterator it5 = it4;
            if ((list2.get(iIntValue3) instanceof in.swiggy.android.menu.category.h) || (list2.get(iIntValue3) instanceof in.swiggy.android.mxn.grid.nativemxn.u) || (list2.get(iIntValue3) instanceof in.swiggy.android.menu.category.m) || (list2.get(iIntValue3) instanceof in.swiggy.android.menu.category.j) || (list2.get(iIntValue3) instanceof in.swiggy.android.dish.reorder.f) || (list2.get(iIntValue3) instanceof in.swiggy.android.dish.dishviewmodels.c0)) {
                arrayList.add(next);
            }
            viewFindViewById = view;
            it4 = it5;
        }
        View view2 = viewFindViewById;
        if (!arrayList.isEmpty()) {
            if (aVar.f56715c == i4) {
                aVar.f56715c = ((Number) arrayList.get(0)).intValue();
            }
            int bottom = view2.getBottom();
            Iterator it6 = arrayList.iterator();
            int i7 = Integer.MAX_VALUE;
            int i8 = -1;
            while (true) {
                if (!it6.hasNext()) {
                    if (i8 != -1) {
                        if (list2.get(i8) instanceof in.swiggy.android.menu.category.h) {
                            Object obj4 = list2.get(i8);
                            obj4.getClass();
                            iIntValue = ((Number) ((in.swiggy.android.menu.category.h) obj4).V.getF87262a()).intValue();
                        } else {
                            iIntValue = 0;
                        }
                        View viewC6 = linearLayoutManager != null ? linearLayoutManager.C(i8) : null;
                        if (viewC6 == null) {
                            i5 = -1;
                        } else if (viewC6.getTop() + iIntValue < bottom) {
                            i5 = i8;
                        } else {
                            if (i8 == aVar.f56715c) {
                                jVar.invoke(numValueOf, numValueOf);
                            }
                            i5 = -1;
                        }
                        i6 = -1;
                        if (i5 == -1) {
                            break;
                        }
                        jVar.invoke(Integer.valueOf(i5), Integer.valueOf(i3));
                        break;
                    }
                    i6 = -1;
                    break;
                }
                Iterator it7 = it6;
                int iIntValue4 = ((Number) it6.next()).intValue();
                if (linearLayoutManager == null || (viewC2 = linearLayoutManager.C(iIntValue4)) == null) {
                    i6 = -1;
                    break;
                }
                int iAbs = Math.abs((i3 > 0 ? viewC2.getTop() : viewC2.getBottom()) - bottom);
                if (iAbs < i7) {
                    i7 = iAbs;
                    i8 = iIntValue4;
                }
                it6 = it7;
            }
        } else {
            i6 = i4;
        }
        boolean z12 = i3 < 0;
        int i9 = sVar.c5().U;
        Integer numValueOf2 = (linearLayoutManager == null || (viewC3 = linearLayoutManager.C(i9)) == null) ? null : Integer.valueOf(viewC3.getTop());
        if (iB1 < i9) {
            z4 = false;
        } else {
            if ((numValueOf2 != null ? numValueOf2.intValue() : 0) <= 0) {
                z4 = true;
            } else {
                z4 = false;
            }
        }
        if (sVar.n3.b || iB1 < i9 - 1) {
            if (iB1 <= i9) {
                if (numValueOf2 != null) {
                    iIntValue2 = numValueOf2.intValue();
                } else {
                    iIntValue2 = 0;
                }
                z5 = iIntValue2 - sVar.f4().n(in.swiggy.android.commonsui.ui.g.dimen_32dp) <= 0;
            }
        } else {
            if ((numValueOf2 != null ? numValueOf2.intValue() : 96) > 96) {
                if (iB1 <= i9) {
                    if (numValueOf2 != null) {
                        iIntValue2 = numValueOf2.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    if (iIntValue2 - sVar.f4().n(in.swiggy.android.commonsui.ui.g.dimen_32dp) <= 0) {
                    }
                }
            }
        }
        if (iB1 > i9) {
            observableField.b();
            z6 = true;
            z7 = true;
        } else {
            z6 = z5;
            z7 = z4;
        }
        if (!z7) {
            iY0 = i6;
        }
        sVar.t4 = iY0;
        ObservableField observableField3 = sVar.P3;
        ObservableField observableField4 = sVar.R3;
        if (Intrinsics.e((String) lazy.getF87262a(), "v1")) {
            observableField3.f(Boolean.valueOf(z6 && z12 && zVar.t.b));
            observableField4.f(Boolean.valueOf(Intrinsics.e(observableField2.b, Boolean.TRUE)));
        } else if (Intrinsics.e((String) lazy.getF87262a(), "v2")) {
            observableField3.f(Boolean.valueOf(z6 && z12 && zVar.t.b));
            observableField4.f(Boolean.valueOf(Intrinsics.e(observableField2.b, Boolean.TRUE) && z12 && zVar.t.b));
        } else {
            observableField3.f(Boolean.valueOf(z6));
            observableField4.f(observableField2.b);
        }
        sVar.Z5();
        sVar.q4.f(z6);
        if (sVar.b5()) {
            sVar.T5(z6);
        }
        if (!Boolean.valueOf(z7).equals(observableField.b) && zVar.u.b) {
            zVar.w.f(z7);
        }
        observableField.f(Boolean.valueOf(z7));
        int i10 = 0;
        if (observableArrayList.get(0) instanceof in.swiggy.android.menu.header.h0) {
            Object obj5 = observableArrayList.get(0);
            obj5.getClass();
            in.swiggy.android.menu.header.h0 h0Var2 = (in.swiggy.android.menu.header.h0) obj5;
            ObservableBoolean observableBoolean4 = h0Var2.O;
            OrderabilityCommunication orderabilityCommunication = h0Var2.f55884l.orderabilityCommunication;
            observableBoolean4.f((orderabilityCommunication != null ? orderabilityCommunication.isRainNudge() : false) && !z7);
            i10 = 0;
        }
        if (observableArrayList.get(i10) instanceof in.swiggy.android.menu.header.l0) {
            Object obj6 = observableArrayList.get(i10);
            obj6.getClass();
            in.swiggy.android.menu.header.l0 l0Var2 = (in.swiggy.android.menu.header.l0) obj6;
            ?? r3 = l0Var2.C0;
            OrderabilityCommunication orderabilityCommunication2 = l0Var2.f55922m.orderabilityCommunication;
            r3.f(((orderabilityCommunication2 != null ? orderabilityCommunication2.isRainNudge() : i10) == 0 || z7) ? i10 : 1);
        }
        in.swiggy.android.menupage.widgetviewmodel.k kVar = sVar.c5().C0;
        if (kVar != null) {
            in.swiggy.android.menupage.widgetviewmodel.r rVar = kVar.C;
            if (z6) {
                rVar.f57079h.f(Float.valueOf(kVar.b4().s(in.swiggy.android.menupage.widgetviewmodel.k.x1)));
            } else if (kVar.J) {
                kVar.A.f(z6);
                rVar.f57079h.f(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
            }
        }
        BucketKey$BucketKeyValue bucketKey$BucketKeyValue = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
        in.swiggy.android.instamart_tooltip_kit.u.q();
    }

    private final void k(RecyclerView recyclerView, int i2, int i3) {
        in.swiggy.android.menupage.viewmodel.x xVar = (in.swiggy.android.menupage.viewmodel.x) this.b;
        if (xVar.f56952m) {
            return;
        }
        d1 layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        int iB1 = linearLayoutManager != null ? linearLayoutManager.b1() : -1;
        xVar.o = Integer.max(xVar.o, linearLayoutManager != null ? linearLayoutManager.c1() : 0);
        xVar.f56950k = i3 < 0;
        ObservableArrayList observableArrayList = xVar.f56944e;
        ObservableInt observableInt = xVar.f56951l;
        if (iB1 < 0 || iB1 >= observableArrayList.size()) {
            return;
        }
        in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) observableArrayList.get(iB1);
        if (aVar instanceof in.swiggy.android.menu.category.h) {
            if (observableInt.b != iB1) {
                xVar.T3(iB1);
            }
            observableInt.f(iB1);
            return;
        }
        if (aVar instanceof in.swiggy.android.dish.dishviewmodels.c0) {
            int i4 = observableInt.b;
            in.swiggy.android.dish.dishviewmodels.c0 c0Var = (in.swiggy.android.dish.dishviewmodels.c0) aVar;
            int i5 = c0Var.r2;
            if (i4 != i5) {
                xVar.T3(i5);
            }
            observableInt.f(c0Var.r2);
            return;
        }
        if (aVar instanceof in.swiggy.android.menu.category.m) {
            int i6 = observableInt.b;
            in.swiggy.android.menu.category.m mVar = (in.swiggy.android.menu.category.m) aVar;
            int i7 = mVar.o;
            if (i6 != i7) {
                xVar.T3(i7);
            }
            observableInt.f(mVar.o);
        }
    }

    private final void l(RecyclerView recyclerView, int i2, int i3) {
        View viewFindViewById;
        ViewParent parent = recyclerView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null || (viewFindViewById = viewGroup.findViewById(in.swiggy.android.mxn.k.section_intro_panel)) == null) {
            return;
        }
        float width = viewFindViewById.getWidth();
        Float fValueOf = width > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? Float.valueOf(width) : null;
        if (fValueOf != null) {
            float fFloatValue = fValueOf.floatValue();
            float fComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
            float fC = kotlin.ranges.r.c(1.0f - (fComputeHorizontalScrollOffset / (0.8f * fFloatValue)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
            viewFindViewById.setAlpha(fC);
            float f2 = (fC * 0.14999998f) + 0.85f;
            viewFindViewById.setPivotX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            viewFindViewById.setPivotY(viewFindViewById.getHeight() * 0.25f);
            viewFindViewById.setScaleX(f2);
            viewFindViewById.setScaleY(f2);
            float f3 = 0.7f * fFloatValue;
            ((ObservableFloat) this.b).f(kotlin.ranges.r.c((fComputeHorizontalScrollOffset - f3) / ((fFloatValue * 0.95f) - f3), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f));
        }
    }

    private final void m(RecyclerView recyclerView, int i2, int i3) {
        in.swiggy.android.mxn.feature.stackedwidget.g gVar = (in.swiggy.android.mxn.feature.stackedwidget.g) this.b;
        if (gVar.V3()) {
            float fComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
            float f2 = fComputeHorizontalScrollOffset - gVar.C0;
            gVar.C0 = fComputeHorizontalScrollOffset;
            d1 layoutManager = recyclerView.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager != null) {
                int iB1 = linearLayoutManager.b1();
                int iD1 = linearLayoutManager.d1();
                int i4 = 0;
                for (Object obj : gVar.p0) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) obj;
                    if (aVar instanceof in.swiggy.android.widget.rxcards.kit.contracts.a) {
                        if (iB1 > i4 || i4 > iD1) {
                            in.swiggy.android.widget.rxcards.viewmodels.item.d dVar = (in.swiggy.android.widget.rxcards.viewmodels.item.d) ((in.swiggy.android.widget.rxcards.kit.contracts.a) aVar);
                            dVar.g2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            dVar.k2 = false;
                            dVar.l2 = false;
                            dVar.m2 = false;
                            dVar.i2.f(true);
                        } else {
                            if (i4 == iB1) {
                                in.swiggy.android.widget.rxcards.viewmodels.item.d dVar2 = (in.swiggy.android.widget.rxcards.viewmodels.item.d) ((in.swiggy.android.widget.rxcards.kit.contracts.a) aVar);
                                if (dVar2.k2) {
                                    dVar2.l2 = false;
                                } else {
                                    dVar2.k2 = true;
                                    dVar2.l2 = true;
                                }
                            } else if (i4 == iD1) {
                                in.swiggy.android.widget.rxcards.viewmodels.item.d dVar3 = (in.swiggy.android.widget.rxcards.viewmodels.item.d) ((in.swiggy.android.widget.rxcards.kit.contracts.a) aVar);
                                if (dVar3.k2) {
                                    dVar3.m2 = false;
                                } else {
                                    dVar3.k2 = true;
                                    dVar3.m2 = true;
                                }
                            } else {
                                in.swiggy.android.widget.rxcards.viewmodels.item.d dVar4 = (in.swiggy.android.widget.rxcards.viewmodels.item.d) ((in.swiggy.android.widget.rxcards.kit.contracts.a) aVar);
                                dVar4.l2 = false;
                                dVar4.m2 = false;
                            }
                            in.swiggy.android.widget.rxcards.viewmodels.item.d dVar5 = (in.swiggy.android.widget.rxcards.viewmodels.item.d) ((in.swiggy.android.widget.rxcards.kit.contracts.a) aVar);
                            ObservableFloat observableFloat = dVar5.h2;
                            observableFloat.f(f2);
                            observableFloat.b();
                            dVar5.i2.f(true);
                            dVar5.j2 = 1.3f;
                        }
                    }
                    i4 = i5;
                }
            }
        }
        ((in.swiggy.android.instamart_widgets_kit.usecase.a) gVar.Y1.getF87262a()).a(recyclerView);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0065  */
    private final void n(RecyclerView recyclerView, int i2, int i3) {
        View parallaxView;
        in.swiggy.android.mxn.usecase.c cVar;
        in.swiggy.android.mxn.usecase.c cVarA;
        in.swiggy.android.mxn.grid.nativemxn.u uVar = (in.swiggy.android.mxn.grid.nativemxn.u) this.b;
        in.swiggy.android.mxn.usecase.b bVar = (in.swiggy.android.mxn.usecase.b) uVar.C3.getF87262a();
        in.swiggy.android.discovery.usecases.n1 n1Var = bVar.f60084a;
        HashMap map = bVar.f60086d;
        if (bVar.b && !in.swiggy.android.commons.liteListing.g.c()) {
            float fComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
            float f2 = fComputeHorizontalScrollOffset - bVar.f60087e;
            bVar.f60087e = fComputeHorizontalScrollOffset;
            d1 layoutManager = recyclerView.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager != null) {
                int iB1 = linearLayoutManager.b1();
                int iD1 = linearLayoutManager.d1();
                int i4 = 0;
                for (Object obj : bVar.f60085c) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) obj;
                    w1 w1VarL = recyclerView.L(i4);
                    aVar.getClass();
                    if (w1VarL == null) {
                        parallaxView = null;
                    } else {
                        View view = w1VarL.f11577a;
                        view.getClass();
                        if (aVar instanceof in.swiggy.android.widget_item_dinersone_restaurant_kit.g) {
                            DineoutRestaurantListingItemV2 dineoutRestaurantListingItemV2 = view instanceof DineoutRestaurantListingItemV2 ? (DineoutRestaurantListingItemV2) view : null;
                            if (dineoutRestaurantListingItemV2 != null) {
                                parallaxView = dineoutRestaurantListingItemV2.getParallaxView();
                            } else {
                                parallaxView = null;
                            }
                        } else {
                            parallaxView = null;
                        }
                    }
                    in.swiggy.android.mxn.usecase.c cVar2 = (in.swiggy.android.mxn.usecase.c) map.get(Integer.valueOf(aVar.hashCode()));
                    if (cVar2 == null) {
                        cVar2 = new in.swiggy.android.mxn.usecase.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, false, false);
                    }
                    boolean z = cVar2.f60091e;
                    if (iB1 > i4 || i4 > iD1) {
                        cVar = new in.swiggy.android.mxn.usecase.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, false, false);
                    } else {
                        if (i4 == iB1) {
                            cVarA = !z ? in.swiggy.android.mxn.usecase.c.a(cVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, true, false, 11) : in.swiggy.android.mxn.usecase.c.a(cVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, false, 27);
                        } else {
                            in.swiggy.android.mxn.usecase.c cVar3 = cVar2;
                            cVarA = i4 == iD1 ? !z ? in.swiggy.android.mxn.usecase.c.a(cVar3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, true, 7) : in.swiggy.android.mxn.usecase.c.a(cVar3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, false, 23) : in.swiggy.android.mxn.usecase.c.a(cVar3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, false, 19);
                        }
                        cVar = in.swiggy.android.mxn.usecase.c.a(cVarA, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, false, false, 29);
                    }
                    if (parallaxView != null) {
                        boolean z2 = aVar instanceof in.swiggy.android.widget_item_dinersone_restaurant_kit.g;
                        float f3 = (((z2 ? 9.0f : 1.0f) / 100.0f) * cVar.b) + cVar.f60088a;
                        int width = parallaxView.getWidth();
                        float f4 = z2 ? 1.2f : 1.0f;
                        if (cVar.f60089c) {
                            float f5 = width;
                            f3 = ((f5 * f4) - f5) / 2.0f;
                        } else if (cVar.f60090d) {
                            float f6 = width;
                            f3 = -(((f6 * f4) - f6) / 2.0f);
                        }
                        float f7 = width;
                        float f8 = ((f7 * f4) - f7) / 2.0f;
                        float fC = kotlin.ranges.r.c(f3, -f8, f8);
                        parallaxView.setTranslationX(fC);
                        parallaxView.setScaleX(f4);
                        parallaxView.setScaleY(f4);
                        if (fC == f3) {
                            map.put(Integer.valueOf(aVar.hashCode()), in.swiggy.android.mxn.usecase.c.a(cVar, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, false, 30));
                        } else {
                            map.put(Integer.valueOf(aVar.hashCode()), cVar);
                        }
                    } else {
                        map.put(Integer.valueOf(aVar.hashCode()), cVar);
                    }
                    i4 = i5;
                }
            }
        }
        ((in.swiggy.android.instamart_widgets_kit.usecase.a) uVar.E3.getF87262a()).a(recyclerView);
    }

    private final void o(RecyclerView recyclerView, int i2, int i3) {
        View viewC;
        in.swiggy.android.mxn.instamart.pathways.g gVar = (in.swiggy.android.mxn.instamart.pathways.g) this.b;
        d1 layoutManager = recyclerView.getLayoutManager();
        Float fValueOf = null;
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null && (viewC = linearLayoutManager.C(gVar.f59919l.b)) != null) {
            fValueOf = Float.valueOf(viewC.getX());
        }
        if (fValueOf != null) {
            float fFloatValue = fValueOf.floatValue();
            gVar.y.f(true);
            gVar.p.f(gVar.W3() + fFloatValue);
            gVar.Z3(gVar.W3() + fFloatValue);
        }
        if (gVar.v) {
            return;
        }
        gVar.y.f(fValueOf != null);
    }

    private final void p(RecyclerView recyclerView, int i2, int i3) {
        int i4;
        AppType appTypeA;
        AppType appTypeA2;
        d1 layoutManager = recyclerView.getLayoutManager();
        layoutManager.getClass();
        int iY0 = ((LinearLayoutManager) layoutManager).Y0();
        in.swiggy.android.mxn.menu.d dVar = (in.swiggy.android.mxn.menu.d) this.b;
        ObservableInt observableInt = dVar.f60016h;
        ObservableInt observableInt2 = dVar.f60018j;
        ObservableInt observableInt3 = dVar.f60017i;
        int i5 = dVar.o;
        in.swiggy.android.commons.utils.a aVar = dVar.f60014f;
        Boolean boolValueOf = (aVar == null || (appTypeA2 = ((in.swiggy.android.dependencyconfig.d) aVar).a()) == null) ? null : Boolean.valueOf(com.bumptech.glide.d.h0(appTypeA2));
        Boolean bool = Boolean.TRUE;
        boolean zE = Intrinsics.e(boolValueOf, bool);
        int i6 = dVar.p;
        boolean z = false;
        if (!zE ? i6 > 0 : i6 > 1) {
            z = true;
        }
        if (dVar.b() && iY0 >= 0 && z) {
            int i7 = dVar.p;
            int i8 = (iY0 % i7) + 1;
            dVar.f60015g.f(i8 + RemoteSettings.FORWARD_SLASH_STRING + i7);
            if (Intrinsics.e((aVar == null || (appTypeA = ((in.swiggy.android.dependencyconfig.d) aVar).a()) == null) ? null : Boolean.valueOf(com.bumptech.glide.d.h0(appTypeA)), bool) && dVar.q != (i4 = iY0 % dVar.p)) {
                ObservableArrayList observableArrayList = dVar.f60013e;
                in.swiggy.android.mvvm.base.a aVar2 = observableArrayList != null ? (in.swiggy.android.mvvm.base.a) observableArrayList.get(i4) : null;
                if (aVar2 instanceof in.swiggy.android.mxn.feature.home.offer.d) {
                    ((in.swiggy.android.mxn.feature.home.offer.d) aVar2).m(null);
                    dVar.q = i4;
                }
            }
            if (i8 == 1) {
                observableInt.f(i5);
                observableInt3.f(in.swiggy.android.mxn.j.dot_separator_4dp);
                observableInt2.f(in.swiggy.android.mxn.j.dot_separator_4dp);
                return;
            }
            int i9 = dVar.p;
            if (i8 != i9) {
                observableInt.f(in.swiggy.android.mxn.j.dot_separator_4dp);
                observableInt3.f(i5);
                observableInt2.f(in.swiggy.android.mxn.j.dot_separator_4dp);
            } else if (i9 == 2) {
                observableInt.f(in.swiggy.android.mxn.j.dot_separator_4dp);
                observableInt3.f(i5);
                observableInt2.f(in.swiggy.android.mxn.j.dot_separator_4dp);
            } else {
                observableInt.f(in.swiggy.android.mxn.j.dot_separator_4dp);
                observableInt3.f(in.swiggy.android.mxn.j.dot_separator_4dp);
                observableInt2.f(i5);
            }
        }
    }

    private final void q(RecyclerView recyclerView, int i2, int i3) {
        boolean zCanScrollVertically = recyclerView.canScrollVertically(-1);
        OutOfStockFragment outOfStockFragment = (OutOfStockFragment) this.b;
        if (zCanScrollVertically) {
            int i4 = OutOfStockFragment.b2;
            ((in.swiggy.android.searchresults.databinding.b) outOfStockFragment.D1()).x.setElevation(outOfStockFragment.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_2dp));
        } else {
            int i5 = OutOfStockFragment.b2;
            ((in.swiggy.android.searchresults.databinding.b) outOfStockFragment.D1()).x.setElevation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0214  */
    /* JADX WARN: Code duplicated, block: B:136:0x0231  */
    /* JADX WARN: Code duplicated, block: B:138:0x0235  */
    /* JADX WARN: Code duplicated, block: B:172:0x0295  */
    @Override // androidx.recyclerview.widget.i1
    public void c(RecyclerView recyclerView, int i2) {
        String strC;
        String itemId;
        AnalyticsData analyticsData;
        String context;
        ObservableBoolean observableBoolean;
        in.swiggy.android.discovery.viewmodels.r rVar;
        ObservableBoolean observableBoolean2;
        String strC2;
        String itemId2;
        AnalyticsData analyticsData2;
        String context2;
        Object failure;
        String str;
        String strC3;
        String itemId3;
        String impressionObjectName;
        boolean z;
        boolean z2;
        Runnable runnable;
        in.swiggy.android.contextualtriggerkit.models.a aVar;
        int i3 = this.f11564a;
        String str2 = "";
        boolean z3 = true;
        c = 1;
        char c2 = 1;
        Object obj = this.b;
        switch (i3) {
            case 2:
                if (i2 == 0) {
                    d1 layoutManager = recyclerView.getLayoutManager();
                    LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                    int iB1 = linearLayoutManager != null ? linearLayoutManager.b1() : 0;
                    in.swiggy.android.fragments.quickoverlay.v vVar = ((in.swiggy.android.activityservices.impl.quickOverlayAnimation.g) obj).b;
                    IMProductWithAnalytics iMProductWithAnalytics = vVar.e1;
                    String str3 = (iMProductWithAnalytics == null || (analyticsData = iMProductWithAnalytics.getAnalyticsData()) == null || (context = analyticsData.getContext()) == null || !StringsKt.K(context, "adTrackingId", false)) ? "item-swipe" : "item-swipe-ad";
                    Variation variationM5 = vVar.m5();
                    if (variationM5 != null && (itemId = variationM5.getItemId()) != null) {
                        str2 = itemId;
                    }
                    try {
                        Pair pair = new Pair("itemId", str2);
                        Pair pair2 = new Pair("imageIndex", String.valueOf(iB1));
                        in.swiggy.android.instamart.repository.k kVarS5 = vVar.s5();
                        StoreType storeType = StoreType.PRIMARY;
                        String strF = kVarS5.f(storeType);
                        if (strF == null) {
                            strF = vVar.r5(storeType);
                        }
                        Pair pair3 = new Pair("storeId", strF);
                        in.swiggy.android.instamart.repository.k kVarS6 = vVar.s5();
                        StoreType storeType2 = StoreType.SECONDARY;
                        String strF2 = kVarS6.f(storeType2);
                        if (strF2 == null) {
                            strF2 = vVar.r5(storeType2);
                        }
                        strC = in.swiggy.android.tejas.commons.utils.a.a().c(kotlin.collections.p0.i(pair, pair2, pair3, new Pair("secondaryStoreId", strF2)));
                    } catch (Exception e2) {
                        in.swiggy.android.commons.utils.w.g(e2.getMessage());
                        strC = null;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    ArrayList arrayList = vVar.c1;
                    if (arrayList != null) {
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                        linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList));
                    }
                    vVar.E5(linkedHashMap);
                    in.swiggy.android.analytics.gtm.c cVarS = vVar.k().s(vVar.j(), str3, "-", 9999, strC, linkedHashMap);
                    if (cVarS != null) {
                        vVar.M5(iB1);
                        vVar.k().a(cVarS);
                    }
                }
                break;
            case 3:
                org.slf4j.helpers.g gVar = (org.slf4j.helpers.g) obj;
                if (gVar != null) {
                    gVar.Y(i2);
                }
                break;
            case 4:
                in.swiggy.android.dinersone.viewmodel.scenes.i iVar = (in.swiggy.android.dinersone.viewmodel.scenes.i) obj;
                ObservableField observableField = iVar.J;
                ObservableField observableField2 = iVar.t;
                boolean z4 = iVar.p3;
                if (i2 != 0) {
                    if (!z4 && (rVar = (in.swiggy.android.discovery.viewmodels.r) observableField2.b) != null) {
                        in.swiggy.android.discovery.b.x(rVar.l3, true);
                    }
                    in.swiggy.android.discovery.viewmodels.y yVar = (in.swiggy.android.discovery.viewmodels.y) observableField.b;
                    if (yVar != null && (observableBoolean = yVar.g3) != null) {
                        observableBoolean.f(true);
                        break;
                    }
                } else {
                    if (z4) {
                        iVar.p3 = false;
                        in.swiggy.android.discovery.viewmodels.r rVar2 = (in.swiggy.android.discovery.viewmodels.r) observableField2.b;
                        if (rVar2 != null) {
                            if (iVar.L2.b) {
                                in.swiggy.android.discovery.b.x(rVar2.j3, true);
                            } else {
                                in.swiggy.android.discovery.b.x(rVar2.k3, true);
                            }
                        }
                    }
                    in.swiggy.android.discovery.viewmodels.y yVar2 = (in.swiggy.android.discovery.viewmodels.y) observableField.b;
                    if (yVar2 != null && (observableBoolean2 = yVar2.g3) != null) {
                        observableBoolean2.f(false);
                        break;
                    }
                }
                break;
            case 6:
                ((in.swiggy.android.discovery.pageviewmodels.c0) obj).a4().i();
                break;
            case 8:
                Function1 function1 = ((in.swiggy.android.dodineoutwidgets.viewmodels.e) obj).y;
                if (function1 != null) {
                    function1.invoke(Integer.valueOf(i2));
                }
                break;
            case 10:
                ((in.swiggy.android.feature.landing.viewmodel.u) obj).O4().i();
                break;
            case 11:
                ((in.swiggy.android.food.pageviewmodels.y) obj).v4().i();
                break;
            case 12:
                if (i2 == 0) {
                    d1 layoutManager2 = recyclerView.getLayoutManager();
                    LinearLayoutManager linearLayoutManager2 = layoutManager2 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager2 : null;
                    int iB2 = linearLayoutManager2 != null ? linearLayoutManager2.b1() : 0;
                    in.swiggy.android.imOverlay.viewmodels.g gVar2 = ((in.swiggy.android.imOverlay.navigations.a) obj).b;
                    IMProductWithAnalytics iMProductWithAnalytics2 = gVar2.z;
                    String str4 = (iMProductWithAnalytics2 == null || (analyticsData2 = iMProductWithAnalytics2.getAnalyticsData()) == null || (context2 = analyticsData2.getContext()) == null || !StringsKt.K(context2, "adTrackingId", false)) ? "item-swipe" : "item-swipe-ad";
                    Variation variation = gVar2.E;
                    if (variation != null && (itemId2 = variation.getItemId()) != null) {
                        str2 = itemId2;
                    }
                    try {
                        Pair pair4 = new Pair("itemId", str2);
                        Pair pair5 = new Pair("imageIndex", String.valueOf(iB2));
                        Object obj2 = gVar2.X3().get();
                        obj2.getClass();
                        StoreType storeType3 = StoreType.PRIMARY;
                        String strF3 = ((in.swiggy.android.instamart.repository.k) obj2).f(storeType3);
                        if (strF3 == null) {
                            strF3 = gVar2.W3(storeType3);
                        }
                        Pair pair6 = new Pair("storeId", strF3);
                        in.swiggy.android.instamart.repository.k kVar = (in.swiggy.android.instamart.repository.k) gVar2.X3().get();
                        StoreType storeType4 = StoreType.SECONDARY;
                        String strF4 = kVar.f(storeType4);
                        if (strF4 == null) {
                            strF4 = gVar2.W3(storeType4);
                        }
                        strC2 = in.swiggy.android.tejas.commons.utils.a.a().c(kotlin.collections.p0.i(pair4, pair5, pair6, new Pair("secondaryStoreId", strF4)));
                    } catch (Exception e3) {
                        in.swiggy.android.commons.utils.w.g(e3.getMessage());
                        strC2 = null;
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    ArrayList arrayList2 = gVar2.x;
                    if (arrayList2 != null) {
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                        linkedHashMap2.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList2));
                    }
                    linkedHashMap2.put("bl", "IM");
                    linkedHashMap2.put("itemType", gVar2.y);
                    in.swiggy.android.analytics.gtm.c cVarS2 = ((in.swiggy.android.analytics.interfaces.a) gVar2.V3().get()).s("item-description-instamart", str4, "-", 9999, strC2, linkedHashMap2);
                    if (cVarS2 != null) {
                        gVar2.a4(iB2);
                        ((in.swiggy.android.analytics.interfaces.a) gVar2.V3().get()).a(cVarS2);
                    }
                }
                break;
            case 13:
                if (i2 == 0) {
                    d1 layoutManager3 = recyclerView.getLayoutManager();
                    LinearLayoutManager linearLayoutManager3 = layoutManager3 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager3 : null;
                    int iB3 = linearLayoutManager3 != null ? linearLayoutManager3.b1() : 0;
                    in.swiggy.android.imPdp.viewmodels.u uVar = (in.swiggy.android.imPdp.viewmodels.u) obj;
                    AnalyticsData analyticsData3 = uVar.d2;
                    String str5 = (analyticsData3 == null || (impressionObjectName = analyticsData3.getImpressionObjectName()) == null) ? false : StringsKt.K(impressionObjectName, "-ad", false) ? "item-swipe-ad" : "item-swipe";
                    Variation variationP4 = uVar.p4();
                    String str6 = (variationP4 == null || (itemId3 = variationP4.getItemId()) == null) ? "" : itemId3;
                    String str7 = uVar.c2;
                    str2 = str7 != null ? str7 : "";
                    if (StringsKt.T(str2)) {
                        str = null;
                    } else {
                        try {
                            kotlin.k kVar2 = Result.b;
                            failure = new JSONObject(str2).optString("adTrackingId");
                        } catch (Throwable th) {
                            kotlin.k kVar3 = Result.b;
                            failure = new Result.Failure(th);
                        }
                        if (failure instanceof Result.Failure) {
                            failure = null;
                        }
                        str = (String) failure;
                        if (str == null || StringsKt.T(str)) {
                            str = null;
                        }
                    }
                    try {
                        Pair pair7 = new Pair("itemId", str6);
                        Pair pair8 = new Pair("imageIndex", String.valueOf(iB3));
                        in.swiggy.android.instamart.repository.k kVarR4 = uVar.r4();
                        StoreType storeType5 = StoreType.PRIMARY;
                        String strF5 = kVarR4.f(storeType5);
                        if (strF5 == null) {
                            strF5 = uVar.q4(storeType5);
                        }
                        Pair pair9 = new Pair("storeId", strF5);
                        in.swiggy.android.instamart.repository.k kVarR5 = uVar.r4();
                        StoreType storeType6 = StoreType.SECONDARY;
                        String strF6 = kVarR5.f(storeType6);
                        if (strF6 == null) {
                            strF6 = uVar.q4(storeType6);
                        }
                        LinkedHashMap linkedHashMapI = kotlin.collections.p0.i(pair7, pair8, pair9, new Pair("secondaryStoreId", strF6));
                        if (str != null) {
                            linkedHashMapI.put("adTrackingId", str);
                        }
                        strC3 = in.swiggy.android.tejas.commons.utils.a.a().c(linkedHashMapI);
                    } catch (Exception e4) {
                        in.swiggy.android.commons.utils.w.g(e4.getMessage());
                        strC3 = null;
                    }
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    ArrayList arrayList3 = uVar.Y1;
                    if (arrayList3 != null) {
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                        linkedHashMap3.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList3));
                    }
                    linkedHashMap3.put("bl", "IM");
                    in.swiggy.android.analytics.gtm.c cVarS3 = uVar.k().s("store-item-view-instamart", str5, "-", 9999, strC3, linkedHashMap3);
                    if (cVarS3 != null) {
                        uVar.Q4(iB3);
                        uVar.k().a(cVarS3);
                    }
                }
                break;
            case 14:
                IMPdpChildLayout iMPdpChildLayout = (IMPdpChildLayout) obj;
                if (iMPdpChildLayout.f52983j) {
                    try {
                        View view = iMPdpChildLayout.b;
                        RecyclerView recyclerView2 = view instanceof RecyclerView ? (RecyclerView) view : null;
                        d1 layoutManager4 = recyclerView2 != null ? recyclerView2.getLayoutManager() : null;
                        LinearLayoutManager linearLayoutManager4 = layoutManager4 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager4 : null;
                        View viewC = linearLayoutManager4 != null ? linearLayoutManager4.C(linearLayoutManager4 != null ? linearLayoutManager4.Y0() : 0) : null;
                        if (recyclerView2 != null) {
                            int childCount = recyclerView2.getChildCount();
                            z2 = false;
                            for (int i4 = 0; i4 < childCount; i4++) {
                                try {
                                    View viewFindViewById = recyclerView2.getChildAt(i4).findViewById(in.swiggy.android.imPdp.m.image_container);
                                    if (viewFindViewById != null && viewFindViewById.getVisibility() == 0 && viewFindViewById.getWidth() > 0 && viewFindViewById.getHeight() > 0 && iMPdpChildLayout.r(viewFindViewById)) {
                                        z2 = true;
                                    }
                                } catch (Exception unused) {
                                    z = false;
                                }
                            }
                        } else {
                            z2 = false;
                        }
                        View viewFindViewById2 = viewC != null ? viewC.findViewById(in.swiggy.android.imPdp.m.pdp_variates) : null;
                        RecyclerView recyclerView3 = viewC != null ? (RecyclerView) viewC.findViewById(in.swiggy.android.imPdp.m.health_tag_row) : null;
                        View viewFindViewById3 = viewC != null ? viewC.findViewById(in.swiggy.android.imPdp.m.crossSellView) : null;
                        int iP = iMPdpChildLayout.p("imPdpMultiVariantSizeRv");
                        int iP2 = iMPdpChildLayout.p("imPdpMultiVariantQuantityRv");
                        int iP3 = iMPdpChildLayout.p("imPdpMultiVariantColorRv");
                        int iP4 = iMPdpChildLayout.p("imPdpMultiVariantImageRv");
                        int iP5 = iMPdpChildLayout.p("items_recycler_view");
                        RecyclerView recyclerView4 = (iP == 0 || viewFindViewById2 == null) ? null : (RecyclerView) viewFindViewById2.findViewById(iP);
                        RecyclerView recyclerView5 = (iP2 == 0 || viewFindViewById2 == null) ? null : (RecyclerView) viewFindViewById2.findViewById(iP2);
                        RecyclerView recyclerView6 = (iP3 == 0 || viewFindViewById2 == null) ? null : (RecyclerView) viewFindViewById2.findViewById(iP3);
                        RecyclerView recyclerView7 = (iP4 == 0 || viewFindViewById2 == null) ? null : (RecyclerView) viewFindViewById2.findViewById(iP4);
                        RecyclerView recyclerView8 = (iP5 == 0 || viewFindViewById3 == null) ? null : (RecyclerView) viewFindViewById3.findViewById(iP5);
                        ArrayList<View> arrayList4 = new ArrayList();
                        arrayList4.add(recyclerView3);
                        arrayList4.add(recyclerView4);
                        arrayList4.add(recyclerView5);
                        arrayList4.add(recyclerView6);
                        arrayList4.add(recyclerView7);
                        arrayList4.add(recyclerView8);
                        z = false;
                        for (View view2 : arrayList4) {
                            try {
                                if (view2 != null && (view2.canScrollHorizontally(-1) || view2.canScrollHorizontally(1))) {
                                    if (iMPdpChildLayout.r(view2)) {
                                        z = true;
                                    }
                                }
                                break;
                            } catch (Exception unused2) {
                            }
                        }
                    } catch (Exception unused3) {
                        z = false;
                        z2 = false;
                    }
                    if ((!z2 && !z) || i2 != 1) {
                        if (i2 == 1 || iMPdpChildLayout.getOpenWithAnimation()) {
                            if (i2 == 0) {
                                runnable = iMPdpChildLayout.r;
                                if (runnable != null) {
                                    iMPdpChildLayout.removeCallbacks(runnable);
                                }
                                in.swiggy.android.imPdp.views.b bVar = new in.swiggy.android.imPdp.views.b(iMPdpChildLayout, z3 ? 1 : 0);
                                iMPdpChildLayout.r = bVar;
                                iMPdpChildLayout.postDelayed(bVar, 100L);
                            }
                        }
                    }
                } else {
                    if (i2 == 1) {
                    }
                    if (i2 == 0) {
                        runnable = iMPdpChildLayout.r;
                        if (runnable != null) {
                            iMPdpChildLayout.removeCallbacks(runnable);
                        }
                        in.swiggy.android.imPdp.views.b bVar2 = new in.swiggy.android.imPdp.views.b(iMPdpChildLayout, z3 ? 1 : 0);
                        iMPdpChildLayout.r = bVar2;
                        iMPdpChildLayout.postDelayed(bVar2, 100L);
                    }
                }
                View view3 = iMPdpChildLayout.b;
                RecyclerView recyclerView9 = view3 instanceof RecyclerView ? (RecyclerView) view3 : null;
                if (recyclerView9 != null) {
                    recyclerView9.suppressLayout(true);
                }
                iMPdpChildLayout.f52981h = false;
                break;
            case 22:
                in.swiggy.android.mxn.bindingadapters.e eVar = (in.swiggy.android.mxn.bindingadapters.e) obj;
                View view4 = eVar.f58304a;
                z3 = i2 != 0;
                eVar.f58309g = z3;
                if (z3) {
                    view4.removeCallbacks(eVar.f58312j);
                    view4.animate().cancel();
                    view4.setRotationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    view4.setRotationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    View view5 = eVar.f58306d;
                    if (view5 != null) {
                        view5.setBackground(null);
                        view5.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        androidx.work.impl.utils.a.f(view5, false);
                    }
                } else {
                    eVar.c();
                    in.swiggy.android.mxn.bindingadapters.d.d(recyclerView);
                }
                break;
            case 29:
                ContextualTriggerView contextualTriggerView = (ContextualTriggerView) obj;
                if (contextualTriggerView.getViewBinding().B.getProgress() != 1.0f && contextualTriggerView.getViewBinding().B.getProgress() != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    c2 = 0;
                }
                if (contextualTriggerView.b == ContextualTriggerState.Shown && c2 != 0 && !((Boolean) contextualTriggerView.f68158i.invoke()).booleanValue() && (aVar = (in.swiggy.android.contextualtriggerkit.models.a) contextualTriggerView.f68152c.f41728a.b) != null && !aVar.w) {
                    contextualTriggerView.f68151a.setValue(Boolean.FALSE);
                    if (contextualTriggerView.getViewBinding().B.getProgress() == 1.0f) {
                        if (contextualTriggerView.getViewBinding().B.getCurrentState() == in.swiggy.android.foodcommons.e.expanded) {
                            contextualTriggerView.getViewBinding().B.F(in.swiggy.android.foodcommons.e.small);
                        } else if (contextualTriggerView.getViewBinding().B.getCurrentState() == in.swiggy.android.foodcommons.e.expanded_without_close_button) {
                            contextualTriggerView.getViewBinding().B.F(in.swiggy.android.foodcommons.e.small_without_close_button);
                        }
                    }
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:310:0x057f  */
    /* JADX WARN: Code duplicated, block: B:312:0x0585 A[LOOP:2: B:289:0x0521->B:312:0x0585, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:343:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:345:0x0603 A[LOOP:4: B:322:0x05a7->B:345:0x0603, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:412:0x0761  */
    /* JADX WARN: Code duplicated, block: B:420:0x0775  */
    /* JADX WARN: Code duplicated, block: B:422:0x0780  */
    /* JADX WARN: Code duplicated, block: B:658:0x0590 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:663:0x0590 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:676:? A[RETURN, SYNTHETIC] */
    @Override // androidx.recyclerview.widget.i1
    public void d(RecyclerView recyclerView, int i2, int i3) {
        View view;
        int i4;
        ScenesState scenesState;
        int i5;
        in.swiggy.android.discovery.viewmodels.y yVar;
        ObservableBoolean observableBoolean;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        Object obj;
        boolean z;
        FilterUiType filterUiType;
        in.swiggy.android.discovery.viewmodels.e eVar;
        float f2;
        float f3;
        Boolean boolValueOf;
        ArrayList arrayList;
        int i6;
        boolean z2;
        Boolean boolValueOf2;
        boolean z3;
        View viewC;
        View viewC2;
        int iD;
        int i7;
        Integer numValueOf;
        View viewC3;
        View viewC4;
        int i8 = this.f11564a;
        float f4 = 2.0f;
        float f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        Object obj2 = this.b;
        switch (i8) {
            case 0:
                x xVar = (x) obj2;
                int iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
                int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
                int i9 = xVar.f11589a;
                int iComputeVerticalScrollRange = xVar.s.computeVerticalScrollRange();
                int i10 = xVar.r;
                xVar.t = iComputeVerticalScrollRange - i10 > 0 && i10 >= i9;
                int iComputeHorizontalScrollRange = xVar.s.computeHorizontalScrollRange();
                int i11 = xVar.q;
                boolean z4 = iComputeHorizontalScrollRange - i11 > 0 && i11 >= i9;
                xVar.u = z4;
                boolean z5 = xVar.t;
                if (!z5 && !z4) {
                    if (xVar.v != 0) {
                        xVar.i(0);
                        return;
                    }
                    return;
                }
                if (z5) {
                    float f6 = i10;
                    xVar.f11599l = (int) ((((f6 / 2.0f) + iComputeVerticalScrollOffset) * f6) / iComputeVerticalScrollRange);
                    xVar.f11598k = Math.min(i10, (i10 * i10) / iComputeVerticalScrollRange);
                }
                if (xVar.u) {
                    float f7 = i11;
                    xVar.o = (int) ((((f7 / 2.0f) + iComputeHorizontalScrollOffset) * f7) / iComputeHorizontalScrollRange);
                    xVar.n = Math.min(i11, (i11 * i11) / iComputeHorizontalScrollRange);
                }
                int i12 = xVar.v;
                if (i12 == 0 || i12 == 1) {
                    xVar.i(1);
                    return;
                }
                return;
            case 1:
                DialogRecyclerView dialogRecyclerView = (DialogRecyclerView) obj2;
                if (dialogRecyclerView.getChildCount() != 0) {
                    dialogRecyclerView.getMeasuredHeight();
                    return;
                }
                return;
            case 2:
            case 12:
            case 13:
            case 14:
            case 22:
            default:
                return;
            case 3:
                if (recyclerView.getLayoutManager() instanceof LinearLayoutManager) {
                    LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
                    int iB1 = linearLayoutManager.b1();
                    View viewC5 = linearLayoutManager.C(iB1);
                    if (viewC5 != null) {
                        viewC5.getTop();
                    }
                    int iY0 = linearLayoutManager.Y0();
                    int iD1 = linearLayoutManager.d1();
                    int iC1 = linearLayoutManager.c1();
                    org.slf4j.helpers.g gVar = (org.slf4j.helpers.g) obj2;
                    if (gVar != null) {
                        gVar.a0(recyclerView, i2, i3, iB1, iY0, iD1, iC1);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                in.swiggy.android.dinersone.viewmodel.scenes.i iVar = (in.swiggy.android.dinersone.viewmodel.scenes.i) obj2;
                ObservableBoolean observableBoolean2 = iVar.L2;
                ObservableInt observableInt3 = iVar.n2;
                Lazy lazy = iVar.m2;
                MediatorLiveData mediatorLiveData = iVar.y;
                int i13 = iVar.m3 + i3;
                iVar.m3 = i13;
                int i14 = iVar.u;
                if (i13 >= i14) {
                    iVar.m3 = i14;
                } else if (i13 <= 0) {
                    iVar.m3 = 0;
                }
                if (iVar.q) {
                    int i15 = iVar.m3;
                    if (i15 == 0 && iVar.n3 == OverlayState.HIDDEN) {
                        OverlayState overlayState = OverlayState.VISIBLE;
                        overlayState.getClass();
                        iVar.n3 = overlayState;
                        mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new m4(null, 6, true, false)));
                        in.swiggy.android.discovery.b.z((ObservableInt) lazy.getF87262a(), com.google.android.play.core.appupdate.b.Q(70.0f, ((in.swiggy.android.commons.utils.contextservice.b) iVar.Y3()).f31949a));
                        in.swiggy.android.discovery.b.z(observableInt3, com.google.android.play.core.appupdate.b.Q(48.0f, ((in.swiggy.android.commons.utils.contextservice.b) iVar.Y3()).f31949a));
                    } else if (i15 == i14 && iVar.n3 == OverlayState.VISIBLE) {
                        OverlayState overlayState2 = OverlayState.HIDDEN;
                        overlayState2.getClass();
                        iVar.n3 = overlayState2;
                        mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new m4(null, 6, false, false)));
                        in.swiggy.android.discovery.b.z((ObservableInt) lazy.getF87262a(), com.google.android.play.core.appupdate.b.Q(22.0f, ((in.swiggy.android.commons.utils.contextservice.b) iVar.Y3()).f31949a));
                        in.swiggy.android.discovery.b.z(observableInt3, 0);
                    }
                } else {
                    OverlayState overlayState3 = OverlayState.HIDDEN;
                    overlayState3.getClass();
                    iVar.n3 = overlayState3;
                }
                int iComputeVerticalScrollOffset2 = recyclerView.computeVerticalScrollOffset();
                iVar.f41622g.i(iComputeVerticalScrollOffset2, i3, null);
                d1 layoutManager = recyclerView.getLayoutManager();
                LinearLayoutManager linearLayoutManager2 = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                boolean z6 = linearLayoutManager2 != null && linearLayoutManager2.Y0() == 0;
                if (!iVar.q2 && !iVar.H && (yVar = (in.swiggy.android.discovery.viewmodels.y) iVar.J.b) != null && (observableBoolean = yVar.h3) != null) {
                    in.swiggy.android.discovery.b.x(observableBoolean, true);
                }
                com.google.android.exoplayer2.util.r rVarC4 = iVar.c4();
                ObservableBoolean observableBoolean3 = iVar.T2;
                ObservableBoolean observableBoolean4 = (ObservableBoolean) rVarC4.f19748d;
                ObservableBoolean observableBoolean5 = (ObservableBoolean) rVarC4.f19747c;
                observableBoolean3.getClass();
                d1 layoutManager2 = recyclerView.getLayoutManager();
                LinearLayoutManager linearLayoutManager3 = layoutManager2 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager2 : null;
                if (linearLayoutManager3 == null) {
                    view = null;
                } else {
                    int iB2 = linearLayoutManager3.b1();
                    boolean z7 = iB2 != -1 && iB2 <= (i4 = rVarC4.f19746a) && i4 <= linearLayoutManager3.d1();
                    int i16 = rVarC4.f19746a;
                    boolean z8 = iB2 > i16 && i16 != -1;
                    if (z7) {
                        observableBoolean3.f(false);
                    }
                    if (z6 || observableBoolean3.b) {
                        view = null;
                        observableBoolean5.f(false);
                        observableBoolean4.f(false);
                    } else {
                        if (z7 || z8) {
                            observableBoolean5.f(true);
                            observableBoolean4.f(false);
                        } else {
                            observableBoolean5.f(false);
                            observableBoolean4.f(true);
                        }
                        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) rVarC4.b;
                        if (aVar == null) {
                            Intrinsics.l("mSwiggyEventHandler");
                            throw null;
                        }
                        in.swiggy.android.analytics.gtm.c cVarT = aVar.t("Do-Event-Home", "explore-all-scenes-impression", "explore-all-scenes", 9999);
                        in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) rVarC4.b;
                        if (aVar2 == null) {
                            Intrinsics.l("mSwiggyEventHandler");
                            throw null;
                        }
                        aVar2.a(cVarT);
                        view = null;
                    }
                }
                float fD = in.swiggy.android.utils.k.d(80.0f, iVar.Y3());
                View viewC6 = linearLayoutManager2 != null ? linearLayoutManager2.C(iVar.c4().f19746a) : view;
                if (viewC6 != null) {
                    int top = viewC6.getTop();
                    scenesState = ((float) top) <= fD ? ScenesState.COLLAPSED_HIDE_PROFILE_ICON : ScenesState.EXPANDED;
                    i5 = top;
                } else {
                    int iB3 = linearLayoutManager2 != null ? linearLayoutManager2.b1() : 0;
                    int i17 = iVar.c4().f19746a;
                    if (i17 == -1 || iB3 <= i17) {
                        float f8 = iComputeVerticalScrollOffset2;
                        scenesState = f8 <= 70.0f ? ScenesState.COLLAPSED : (f8 < 200.0f && f8 - 70.0f <= 65.0f) ? ScenesState.COLLAPSED : ScenesState.EXPANDED;
                    } else {
                        scenesState = ScenesState.COLLAPSED_HIDE_PROFILE_ICON;
                    }
                    i5 = -1;
                }
                if (iVar.q2) {
                    scenesState = iVar.o3;
                }
                scenesState.getClass();
                iVar.o3 = scenesState;
                if (scenesState != ScenesState.COLLAPSED_HIDE_PROFILE_ICON) {
                    in.swiggy.android.discovery.b.x(observableBoolean2, false);
                } else if (i5 != -1 && i5 <= in.swiggy.android.utils.k.d(100.0f, iVar.Y3())) {
                    in.swiggy.android.discovery.b.x(observableBoolean2, true);
                }
                float fD2 = iVar.G.b - in.swiggy.android.utils.k.d(45.0f, iVar.Y3());
                in.swiggy.android.discovery.b.x(iVar.M2, fD2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && ((float) iComputeVerticalScrollOffset2) >= fD2);
                in.swiggy.android.dinersone.viewmodel.scenes.i.J4(iVar, scenesState, z6, iComputeVerticalScrollOffset2, 4);
                iVar.H4();
                return;
            case 5:
                in.swiggy.android.discovery.pageviewmodels.k kVar = (in.swiggy.android.discovery.pageviewmodels.k) obj2;
                in.swiggy.android.discovery.usecases.q qVar = kVar.f42242d;
                d1 layoutManager3 = recyclerView.getLayoutManager();
                LinearLayoutManager linearLayoutManager4 = layoutManager3 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager3 : null;
                int iD2 = linearLayoutManager4 != null ? linearLayoutManager4.d1() : -1;
                if (iD2 != -1) {
                    View viewC7 = linearLayoutManager4 != null ? linearLayoutManager4.C(iD2) : null;
                    if (viewC7 != null && in.swiggy.android.nux.loginlimit.h.F(viewC7) > 70.0d) {
                        kVar.t4().p4.f(iD2, false);
                    }
                }
                kVar.t4().o4().C.b(linearLayoutManager4);
                if (in.swiggy.android.dish.dishviewmodels.s.S(qVar) && kVar.m2.b) {
                    in.swiggy.android.discovery.usecases.y1 y1Var = kVar.t4().o4().C;
                    in.swiggy.android.discovery.viewmodels.e eVar2 = (in.swiggy.android.discovery.viewmodels.e) y1Var.f43029i.b;
                    if (y1Var.a()) {
                        if (eVar2 != null && (observableInt2 = eVar2.E) != null) {
                            observableInt2.f(0);
                        }
                    } else if (eVar2 != null && (observableInt = eVar2.E) != null) {
                        observableInt.f(((in.swiggy.android.mvvm.services.k) kVar.S4().get()).n(in.swiggy.android.commonsui.ui.g.dimen_12dp));
                    }
                }
                in.swiggy.android.mvvm.base.a aVar3 = (in.swiggy.android.mvvm.base.a) com.facebook.appevents.j.K(kVar.t4().Q3, kVar.t4().f42916l);
                if (kVar.t4().o4().C.a()) {
                    kVar.s4().U3().h4(((in.swiggy.android.mvvm.services.k) kVar.S4().get()).n(in.swiggy.android.commonsui.ui.g.dimen_12dp));
                    if (aVar3 instanceof in.swiggy.android.discovery.viewmodels.e) {
                        ((in.swiggy.android.discovery.viewmodels.e) aVar3).E.f(0);
                    }
                } else {
                    kVar.s4().U3().h4(((in.swiggy.android.mvvm.services.k) kVar.S4().get()).n(in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.C(qVar.c())));
                    if (aVar3 instanceof in.swiggy.android.discovery.viewmodels.e) {
                        ((in.swiggy.android.discovery.viewmodels.e) aVar3).E.f(((in.swiggy.android.mvvm.services.k) kVar.S4().get()).n(in.swiggy.android.commonsui.ui.g.dimen_12dp));
                    }
                }
                kVar.L4().l(recyclerView, 0, null, 0);
                return;
            case 6:
                in.swiggy.android.discovery.pageviewmodels.c0 c0Var = (in.swiggy.android.discovery.pageviewmodels.c0) obj2;
                c0Var.getClass();
                c0Var.i4 = Integer.valueOf(recyclerView.computeVerticalScrollOffset());
                d1 layoutManager4 = recyclerView.getLayoutManager();
                LinearLayoutManager linearLayoutManager5 = layoutManager4 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager4 : null;
                int iD3 = linearLayoutManager5 != null ? linearLayoutManager5.d1() : -1;
                if (iD3 != -1) {
                    c0Var.j3.f(iD3, false);
                    if (c0Var.b4().getShowCrouton().b) {
                        c0Var.b4().removeCroutonOnScrolled(iD3);
                    }
                }
                if (!((Boolean) c0Var.q4.getF87262a()).booleanValue()) {
                    c0Var.A4().j(recyclerView.computeVerticalScrollOffset());
                    c0Var.r4().k(recyclerView.computeVerticalScrollOffset());
                }
                Integer num = c0Var.i4;
                if (num != null) {
                    int iIntValue = num.intValue();
                    in.swiggy.android.discovery.viewmodels.n nVarF4 = c0Var.f4();
                    int i18 = c0Var.Z2.b;
                    dagger.a aVar4 = c0Var.r2;
                    if (aVar4 == null) {
                        Intrinsics.l("lazyAppBarLayoutConfig");
                        throw null;
                    }
                    nVarF4.a4(iIntValue, i18, ((in.swiggy.android.clusterwidget.masthead.b) aVar4.get()).b());
                }
                c0Var.r4().l(recyclerView, 0, null, 0);
                return;
            case 7:
                in.swiggy.android.discovery.splitpage.s sVar = (in.swiggy.android.discovery.splitpage.s) obj2;
                d1 layoutManager5 = recyclerView.getLayoutManager();
                LinearLayoutManager linearLayoutManager6 = layoutManager5 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager5 : null;
                Integer numValueOf2 = linearLayoutManager6 != null ? Integer.valueOf(linearLayoutManager6.d1()) : null;
                int iY1 = linearLayoutManager6 != null ? linearLayoutManager6.Y0() : 0;
                int iB4 = linearLayoutManager6 != null ? linearLayoutManager6.b1() : 0;
                ObservableArrayList observableArrayList = sVar.y1;
                ObservableBoolean observableBoolean6 = sVar.i2;
                ObservableField observableField = sVar.h2;
                int size = observableArrayList.size() - 1;
                if (numValueOf2 != null && numValueOf2.intValue() == size) {
                    sVar.C1.f(numValueOf2.intValue(), false);
                }
                int i19 = sVar.q2;
                if ((iB4 > i19 || iY1 > i19) && (obj = observableField.b) != null) {
                    ((in.swiggy.android.discovery.viewmodels.e) obj).E1(true);
                    observableBoolean6.f(true);
                    in.swiggy.android.discovery.viewmodels.e eVar3 = (in.swiggy.android.discovery.viewmodels.e) observableField.b;
                    if (eVar3 != null) {
                        eVar3.A1(true);
                    }
                    if (iB4 > sVar.q2 + 1 && i3 > 0) {
                        z = false;
                    }
                    filterUiType = sVar.s;
                    if (filterUiType != null) {
                        Intrinsics.l("filterUiType");
                        throw null;
                    }
                    if (filterUiType != FilterUiType.New && (eVar = (in.swiggy.android.discovery.viewmodels.e) observableField.b) != null) {
                        eVar.B1(z);
                    }
                    if (sVar.Q.b) {
                        sVar.x1.f(recyclerView.canScrollVertically(-1));
                        return;
                    }
                    return;
                }
                in.swiggy.android.discovery.viewmodels.e eVar4 = (in.swiggy.android.discovery.viewmodels.e) observableField.b;
                if (eVar4 != null) {
                    eVar4.E1(true);
                }
                observableBoolean6.f(false);
                in.swiggy.android.discovery.viewmodels.e eVar5 = (in.swiggy.android.discovery.viewmodels.e) observableField.b;
                if (eVar5 != null) {
                    eVar5.A1(false);
                }
                z = true;
                filterUiType = sVar.s;
                if (filterUiType != null) {
                    Intrinsics.l("filterUiType");
                    throw null;
                }
                if (filterUiType != FilterUiType.New) {
                    eVar.B1(z);
                }
                if (sVar.Q.b) {
                    sVar.x1.f(recyclerView.canScrollVertically(-1));
                    return;
                }
                return;
            case 8:
                in.swiggy.android.dodineoutwidgets.viewmodels.e eVar6 = (in.swiggy.android.dodineoutwidgets.viewmodels.e) obj2;
                d1 layoutManager6 = recyclerView.getLayoutManager();
                LinearLayoutManager linearLayoutManager7 = layoutManager6 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager6 : null;
                if (linearLayoutManager7 == null) {
                    return;
                }
                int iB5 = linearLayoutManager7.b1();
                int iD4 = linearLayoutManager7.d1();
                boolean z9 = i3 > 0;
                int i20 = 350;
                if (z9) {
                    Function0 function0 = eVar6.x;
                    ArrayList arrayList2 = function0 != null ? (ArrayList) function0.invoke() : null;
                    if (iB5 <= iD4) {
                        while (true) {
                            View viewC8 = linearLayoutManager7.C(iD4);
                            if (arrayList2 != null) {
                                if (arrayList2.isEmpty()) {
                                    z3 = false;
                                } else {
                                    Iterator it = arrayList2.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            z3 = false;
                                        } else if (((Number) ((Pair) it.next()).f87263a).intValue() == iD4) {
                                            z3 = true;
                                        }
                                    }
                                }
                                boolValueOf2 = Boolean.valueOf(z3);
                            } else {
                                boolValueOf2 = null;
                            }
                            if (viewC8 != null) {
                                int height = viewC8.getHeight();
                                int height2 = recyclerView.getHeight() - viewC8.getTop();
                                if (viewC8.getTop() >= 350) {
                                    f2 = f4;
                                    f3 = f5;
                                    if (height2 >= ((double) height) * 0.8d && Intrinsics.e(boolValueOf2, Boolean.TRUE)) {
                                        i6 = iD4;
                                    }
                                } else {
                                    f2 = f4;
                                    f3 = f5;
                                }
                                if (iD4 != iB5) {
                                    iD4--;
                                    f4 = f2;
                                    f5 = f3;
                                }
                            } else {
                                f2 = f4;
                                f3 = f5;
                                if (iD4 != iB5) {
                                    iD4--;
                                    f4 = f2;
                                    f5 = f3;
                                }
                            }
                        }
                    } else {
                        f2 = 2.0f;
                        f3 = 0.0f;
                    }
                    i6 = -1;
                } else {
                    f2 = 2.0f;
                    f3 = 0.0f;
                    Function0 function1 = eVar6.x;
                    ArrayList arrayList3 = function1 != null ? (ArrayList) function1.invoke() : null;
                    if (iB5 <= iD4) {
                        int i21 = iB5;
                        while (true) {
                            View viewC9 = linearLayoutManager7.C(i21);
                            if (arrayList3 != null) {
                                if (arrayList3.isEmpty()) {
                                    z2 = false;
                                } else {
                                    Iterator it2 = arrayList3.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            z2 = false;
                                        } else if (((Number) ((Pair) it2.next()).f87263a).intValue() == i21) {
                                            z2 = true;
                                        }
                                    }
                                }
                                boolValueOf = Boolean.valueOf(z2);
                            } else {
                                boolValueOf = null;
                            }
                            if (viewC9 != null) {
                                int height3 = viewC9.getHeight();
                                if (viewC9.getBottom() > i20) {
                                    arrayList = arrayList3;
                                    if (viewC9.getBottom() - i20 >= ((double) height3) * 0.9d && Intrinsics.e(boolValueOf, Boolean.TRUE)) {
                                        i6 = i21;
                                    }
                                } else {
                                    arrayList = arrayList3;
                                }
                                if (i21 != iD4) {
                                    i21++;
                                    arrayList3 = arrayList;
                                    i20 = 350;
                                } else {
                                    i6 = -1;
                                }
                            } else {
                                arrayList = arrayList3;
                                if (i21 != iD4) {
                                    i21++;
                                    arrayList3 = arrayList;
                                    i20 = 350;
                                } else {
                                    i6 = -1;
                                }
                            }
                        }
                    } else {
                        i6 = -1;
                    }
                }
                View viewC10 = linearLayoutManager7.C(0);
                if (viewC10 != null) {
                    in.swiggy.android.commons.utils.contextservice.c cVarT3 = eVar6.T3();
                    Lazy lazy2 = eVar6.v;
                    int iN = eVar6.V3().n(in.swiggy.android.commonsui.ui.g.dimen_56dp) + ((in.swiggy.android.commons.utils.contextservice.b) cVarT3).u().z().intValue();
                    float bottom = viewC10.getBottom() - iN;
                    float height4 = viewC10.getHeight() - iN;
                    float f9 = ((height4 - bottom) * f2) / height4;
                    eVar6.p.f(Float.valueOf(f9));
                    eVar6.q.f(Boolean.valueOf(f9 == f3));
                    float fN = eVar6.V3().n(in.swiggy.android.commonsui.ui.g.dimen_56dp) * f2;
                    if (f9 <= 0.02f) {
                        float f10 = -fN;
                        if (!Intrinsics.c((Float) ((ObservableField) lazy2.getF87262a()).e(), f10)) {
                            ((ObservableField) lazy2.getF87262a()).f(Float.valueOf(f10));
                        }
                    } else if (f9 >= 0.5f) {
                        float f11 = f3;
                        if (!Intrinsics.c((Float) ((ObservableField) lazy2.getF87262a()).e(), f11)) {
                            ((ObservableField) lazy2.getF87262a()).f(Float.valueOf(f11));
                        }
                    }
                }
                v0 adapter = recyclerView.getAdapter();
                if (adapter != null) {
                    adapter.e();
                }
                kotlin.jvm.functions.d dVar = eVar6.w;
                if (dVar != null) {
                    dVar.invoke(Integer.valueOf(iB5), Integer.valueOf(i6), Boolean.valueOf(z9), linearLayoutManager7);
                    return;
                }
                return;
            case 9:
                DineoutSlidingSelectorLayout dineoutSlidingSelectorLayout = (DineoutSlidingSelectorLayout) obj2;
                int i22 = DineoutSlidingSelectorLayout.t;
                if (dineoutSlidingSelectorLayout.f49056c) {
                    return;
                }
                ValueAnimator valueAnimator = dineoutSlidingSelectorLayout.b;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    dineoutSlidingSelectorLayout.h();
                    return;
                }
                return;
            case 10:
                in.swiggy.android.feature.landing.viewmodel.u uVar = (in.swiggy.android.feature.landing.viewmodel.u) obj2;
                ObservableInt observableInt4 = uVar.a3;
                uVar.w5(recyclerView);
                d1 layoutManager7 = recyclerView.getLayoutManager();
                LinearLayoutManager linearLayoutManager8 = layoutManager7 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager7 : null;
                int iB6 = linearLayoutManager8 != null ? linearLayoutManager8.b1() : -1;
                if (uVar.Y4 && linearLayoutManager8 != null && linearLayoutManager8.b1() == 0) {
                    float f12 = uVar.T4;
                    if (i3 > 0) {
                        float f13 = f12 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0.0f : f12 - 0.025f;
                        if (f13 != f12) {
                            uVar.T4 = f13;
                            uVar.h4(new in.swiggy.android.feature.landing.navigation.s(false));
                            uVar.h4(new in.swiggy.android.feature.landing.navigation.c(uVar.T4));
                        }
                    } else if (i3 < 0 && 1.0f != f12) {
                        uVar.T4 = 1.0f;
                        uVar.h4(new in.swiggy.android.feature.landing.navigation.s(true));
                        uVar.h4(new in.swiggy.android.feature.landing.navigation.c(1.0f));
                    }
                    if (uVar.T4 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        observableInt4.f(0);
                    } else {
                        observableInt4.f(8);
                    }
                } else if (uVar.Y4 && i3 != 0) {
                    uVar.T4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    uVar.h4(new in.swiggy.android.feature.landing.navigation.s(false));
                    uVar.h4(new in.swiggy.android.feature.landing.navigation.c(uVar.T4));
                    observableInt4.f(0);
                } else if (uVar.l3 && linearLayoutManager8 != null && (viewC = linearLayoutManager8.C(0)) != null) {
                    int bottom2 = viewC.getBottom();
                    int iK5 = uVar.k5();
                    ObservableInt observableInt5 = uVar.U2;
                    float height5 = viewC.getHeight() - uVar.k5();
                    float f14 = ((height5 - (bottom2 - iK5)) * 2.0f) / height5;
                    uVar.S2.f(Float.valueOf(f14));
                    if (f14 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        uVar.h4(new in.swiggy.android.feature.landing.navigation.s(false));
                        observableInt5.f(0);
                    } else {
                        observableInt5.f(8);
                        uVar.h4(new in.swiggy.android.feature.landing.navigation.s(false));
                    }
                }
                uVar.b3.f(in.swiggy.android.commonsui.ui.f.ten_percent_black);
                float fR = com.facebook.appevents.j.R(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, uVar.f2.getString("dineout_floating_button_scroll_percentage", "0"));
                float fComputeVerticalScrollOffset = (recyclerView.computeVerticalScrollOffset() * 100.0f) / (recyclerView.computeVerticalScrollRange() - recyclerView.computeVerticalScrollExtent());
                ObservableInt observableInt6 = uVar.n3;
                if (observableInt6.b == 8 && fComputeVerticalScrollOffset >= fR) {
                    uVar.h4(in.swiggy.android.feature.landing.navigation.g.f49274a);
                    observableInt6.f(0);
                    uVar.b4().a(uVar.b4().f(9999, uVar.Y1, "impression-landing-page-floating-CTA", "-", uVar.E4));
                    in.swiggy.android.analytics.impl.a aVarC4 = uVar.c4();
                    String str = uVar.s3;
                    String str2 = uVar.W3;
                    if (str2 == null) {
                        str2 = "";
                    }
                    aVarC4.r(str, str2);
                }
                int i23 = uVar.R2;
                ObservableInt observableInt7 = uVar.O2;
                if (i23 == -1) {
                    return;
                }
                int iK6 = uVar.k5();
                int top2 = (linearLayoutManager8 == null || (viewC2 = linearLayoutManager8.C(uVar.R2)) == null) ? -1 : viewC2.getTop();
                if (uVar.R2 <= iB6) {
                    observableInt7.f(0);
                    return;
                } else if (uVar.f3.b + top2 > iK6 || top2 == -1) {
                    observableInt7.f(8);
                    return;
                } else {
                    observableInt7.f(0);
                    return;
                }
            case 11:
                in.swiggy.android.food.pageviewmodels.y yVar2 = (in.swiggy.android.food.pageviewmodels.y) obj2;
                boolean z10 = yVar2.z4;
                ObservableArrayList observableArrayList2 = yVar2.t3;
                if (z10) {
                    ObservableField observableField2 = yVar2.P4;
                    in.swiggy.android.mvvm.services.k kVar2 = yVar2.f50966e;
                    if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) yVar2.r).a())) {
                        Context context = recyclerView.getContext();
                        context.getClass();
                        in.swiggy.android.mxn.toing.a.b(context);
                    }
                    d1 layoutManager8 = recyclerView.getLayoutManager();
                    LinearLayoutManager linearLayoutManager9 = layoutManager8 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager8 : null;
                    int iD5 = linearLayoutManager9 != null ? linearLayoutManager9.d1() : -1;
                    int iB7 = linearLayoutManager9 != null ? linearLayoutManager9.b1() : -1;
                    if (iD5 != -1) {
                        yVar2.e4 = iD5;
                        View viewC11 = linearLayoutManager9 != null ? linearLayoutManager9.C(iD5) : null;
                        if (viewC11 != null && in.swiggy.android.nux.loginlimit.h.F(viewC11) > 70.0d) {
                            yVar2.w4().f43197a.f(iD5, false);
                        }
                    }
                    int top3 = (linearLayoutManager9 == null || (viewC4 = linearLayoutManager9.C(yVar2.S4)) == null) ? -1 : viewC4.getTop();
                    int iN2 = kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_12dp) + (yVar2.S4().w.b ? ((in.swiggy.android.clusterwidget.masthead.b) yVar2.N4().get()).a() : 0);
                    int i24 = yVar2.S4;
                    if (i3 < 0) {
                        iN2 -= (linearLayoutManager9 == null || (viewC3 = linearLayoutManager9.C(i24)) == null) ? 0 : viewC3.getHeight();
                    }
                    yVar2.n4().o = Integer.valueOf(i24);
                    yVar2.n4().a(iD5);
                    in.swiggy.android.smart_filters.j jVarI5 = yVar2.i5();
                    if (jVarI5 != null) {
                        int size2 = observableArrayList2.size();
                        if (jVarI5.o) {
                            in.swiggy.android.smart_filters.i iVar2 = jVarI5.f64476m;
                            iVar2.getClass();
                            if (iD5 != -1) {
                                int iMin = Math.min(iD5 + 1, size2);
                                if (iVar2.y != size2) {
                                    iVar2.w = 0;
                                    iVar2.x = 0;
                                    iVar2.y = size2;
                                }
                                int i25 = iVar2.w;
                                if (iMin > i25) {
                                    int i26 = iVar2.x;
                                    int i27 = 0;
                                    while (i25 < iMin) {
                                        if ((observableArrayList2.get(i25) instanceof in.swiggy.android.widget.rxcards.kit.contracts.d) || (observableArrayList2.get(i25) instanceof in.swiggy.android.widget.rxcards.kit.contracts.g)) {
                                            i27++;
                                        }
                                        i25++;
                                    }
                                    iVar2.x = i27 + i26;
                                } else if (iMin < i25) {
                                    int i28 = iVar2.x;
                                    int i29 = 0;
                                    for (int i30 = iMin; i30 < i25; i30++) {
                                        if ((observableArrayList2.get(i30) instanceof in.swiggy.android.widget.rxcards.kit.contracts.d) || (observableArrayList2.get(i30) instanceof in.swiggy.android.widget.rxcards.kit.contracts.g)) {
                                            i29++;
                                        }
                                    }
                                    iVar2.x = i28 - i29;
                                }
                                int i31 = iVar2.x;
                                if (i31 < 0) {
                                    i31 = 0;
                                }
                                iVar2.x = i31;
                                iVar2.w = iMin;
                                iVar2.l(i31, true);
                            }
                        }
                    }
                    int iComputeVerticalScrollOffset3 = recyclerView.computeVerticalScrollOffset();
                    if (i3 != 0) {
                        yVar2.C1 = i3;
                    }
                    int i32 = yVar2.C1;
                    in.swiggy.android.clusterwidget.masthead.i iVarS4 = yVar2.S4();
                    if (yVar2.o4().c() || i3 >= 0) {
                        iD = 0;
                    } else {
                        int i33 = yVar2.f50974m.o.b;
                        iD = kotlin.ranges.r.d(i33 - iComputeVerticalScrollOffset3, 0, i33);
                    }
                    if (yVar2.o4().c()) {
                        boolean z11 = i32 < 0;
                        in.swiggy.android.clusterwidget.masthead.b bVar = (in.swiggy.android.clusterwidget.masthead.b) yVar2.N4().get();
                        i7 = i32;
                        in.swiggy.android.commons.utils.contextservice.b bVar2 = (in.swiggy.android.commons.utils.contextservice.b) bVar.f31233a;
                        int iIntValue2 = bVar2.u().z().intValue();
                        boolean z12 = z11;
                        in.swiggy.android.clusterwidget.masthead.d dVar2 = bVar.f31242k;
                        int iA = iIntValue2 + (dVar2 != null ? dVar2.a() : 0);
                        if (z12) {
                            iA = (bVar.b.n(in.swiggy.android.dls.h.spacing_medium) * 2) + com.google.android.play.core.appupdate.b.Q(bVar.c(), bVar2.f31949a) + iA;
                        }
                        numValueOf = z12 ? Integer.valueOf(iA) : Integer.valueOf(kVar2.n(in.swiggy.android.blpathways.h.bl_pathways_bottom_spacing) + iA);
                    } else {
                        i7 = i32;
                        numValueOf = null;
                    }
                    iVarS4.l(recyclerView, iD, numValueOf, yVar2.o4().c() ? i7 : 0);
                    kotlinx.coroutines.flow.q0 q0Var = yVar2.W4;
                    Integer numValueOf3 = Integer.valueOf(iComputeVerticalScrollOffset3);
                    q0Var.getClass();
                    q0Var.l(null, numValueOf3);
                    if (iB7 != -1) {
                        if (yVar2.S4 == -1) {
                            observableField2.f(8);
                        } else if (top3 == -1) {
                            if (i24 > iB7) {
                                observableField2.f(8);
                            } else if (!yVar2.q4().e().w.b) {
                                observableField2.f(0);
                            } else if (yVar2.l5 && yVar2.n5().q.b && yVar2.n5().g()) {
                                observableField2.f(0);
                            }
                        } else if (top3 > iN2) {
                            observableField2.f(8);
                        } else if (!yVar2.q4().e().w.b) {
                            observableField2.f(0);
                        } else if (yVar2.l5 && yVar2.n5().q.b && yVar2.n5().g()) {
                            observableField2.f(0);
                        }
                    }
                    in.swiggy.android.mvvm.base.a aVar5 = (in.swiggy.android.mvvm.base.a) com.facebook.appevents.j.K(yVar2.S4, observableArrayList2);
                    Integer num2 = (Integer) observableField2.b;
                    if (num2 != null && num2.intValue() == 0) {
                        yVar2.z4().h4(kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_8dp));
                        if ((aVar5 instanceof in.swiggy.android.discovery.viewmodels.e) && ((in.swiggy.android.discovery.viewmodels.e) aVar5).O2.b) {
                            yVar2.z4().h4(kVar2.n(in.swiggy.android.clusterwidget.n.food_search_bottom_margin));
                        }
                    } else {
                        yVar2.z4().h4(kVar2.n(in.swiggy.android.clusterwidget.n.food_search_bottom_margin));
                    }
                    if (((Boolean) yVar2.w5.getF87262a()).booleanValue()) {
                        return;
                    }
                    yVar2.o5().d(i3, iComputeVerticalScrollOffset3);
                    yVar2.S4().k(iComputeVerticalScrollOffset3);
                    return;
                }
                return;
            case 15:
                h(recyclerView, i2, i3);
                return;
            case 16:
                ((in.swiggy.android.instamart_widgets_kit.usecase.a) ((in.swiggy.android.instamart_widgets.crossitems.b) obj2).Y.getF87262a()).a(recyclerView);
                return;
            case 17:
                in.swiggy.android.instamart_widgets.featuredproducts.l lVar = (in.swiggy.android.instamart_widgets.featuredproducts.l) obj2;
                androidx.compose.ui.graphics.v0.g(recyclerView, lVar);
                lVar.u(recyclerView.computeHorizontalScrollOffset());
                return;
            case 18:
                ((in.swiggy.android.instamart_widgets_kit.usecase.a) ((in.swiggy.android.instamart_widgets.inlinebanner.d) obj2).A0.getF87262a()).a(recyclerView);
                return;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                i(recyclerView, i2, i3);
                return;
            case 20:
                j(recyclerView, i2, i3);
                return;
            case 21:
                k(recyclerView, i2, i3);
                return;
            case 23:
                l(recyclerView, i2, i3);
                return;
            case 24:
                m(recyclerView, i2, i3);
                return;
            case 25:
                n(recyclerView, i2, i3);
                return;
            case 26:
                o(recyclerView, i2, i3);
                return;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                p(recyclerView, i2, i3);
                return;
            case 28:
                q(recyclerView, i2, i3);
                return;
        }
    }

    private final void e(RecyclerView recyclerView, int i2) {
    }

    private final void f(RecyclerView recyclerView, int i2) {
    }

    private final void g(RecyclerView recyclerView, int i2) {
    }
}
