package in.swiggy.android.fragments;

import android.view.View;
import android.view.ViewStub;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.q;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.v0;
import androidx.recyclerview.widget.w1;
import androidx.work.impl.model.p;
import in.swiggy.android.commonapp.databinding.c2;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.feature.menuv2.fragment.MenuItemDetailsBottomSheetFragmentV2;
import in.swiggy.android.feature.search.v;
import in.swiggy.android.mxn.grid.nativemxn.u;
import in.swiggy.android.searchlanding.k;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.home.model.pageconfig.l;
import in.swiggy.android.utils.d0;
import java.lang.ref.WeakReference;
import java.util.Optional;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class i implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51429a;
    public final /* synthetic */ SearchFragment b;

    public /* synthetic */ i(SearchFragment searchFragment, int i2) {
        this.f51429a = i2;
        this.b = searchFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ViewStub viewStub;
        ViewStub viewStub2;
        String strK;
        FragmentManager supportFragmentManager;
        int i2 = this.f51429a;
        String name = "SearchFragment";
        View viewInflate = null;
        aVar = null;
        aVar = null;
        in.swiggy.android.cappingsdk.a aVar = null;
        viewInflate = null;
        viewInflate = null;
        View viewInflate2 = null;
        viewInflate = null;
        viewInflate = null;
        SearchFragment searchFragment = this.b;
        switch (i2) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i3 = SearchFragment.y2;
                try {
                    if (zBooleanValue) {
                        if (searchFragment.getView() != null) {
                            ((c2) searchFragment.t1()).A1.m();
                        }
                        ((v) searchFragment.u1()).U4().h();
                    } else if (searchFragment.getView() != null) {
                        ((c2) searchFragment.t1()).A1.i();
                    }
                } catch (Throwable th) {
                    if (SearchFragment.class.isAnonymousClass()) {
                        name = SearchFragment.class.getName();
                        if (name.length() > 23) {
                            name = name.substring(name.length() - 23, name.length());
                        }
                    }
                    w.l(name, th);
                }
                return Unit.f87273a;
            case 1:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                int i4 = SearchFragment.y2;
                androidx.compose.runtime.internal.b bVar = ((c2) searchFragment.t1()).g2.w;
                bVar.getClass();
                try {
                    if (bVar.m()) {
                        viewInflate = (View) bVar.f6553c;
                    } else if (zBooleanValue2 && (viewStub = (ViewStub) bVar.f6552a) != null) {
                        viewInflate = viewStub.inflate();
                    }
                    break;
                } catch (Exception unused) {
                }
                if (viewInflate != null) {
                    in.swiggy.android.feature.logout.a.c(viewInflate);
                }
                return viewInflate;
            case 2:
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                int i5 = SearchFragment.y2;
                androidx.compose.runtime.internal.b bVar2 = ((c2) searchFragment.t1()).g2.y;
                bVar2.getClass();
                try {
                    if (bVar2.m()) {
                        viewInflate2 = (View) bVar2.f6553c;
                    } else if (zBooleanValue3 && (viewStub2 = (ViewStub) bVar2.f6552a) != null) {
                        viewInflate2 = viewStub2.inflate();
                    }
                    break;
                } catch (Exception unused2) {
                }
                if (viewInflate2 != null) {
                    in.swiggy.android.feature.logout.a.c(viewInflate2);
                }
                return viewInflate2;
            case 3:
                Lazy lazy = searchFragment.t2;
                k kVar = (k) obj;
                int i6 = SearchFragment.y2;
                if (Intrinsics.e(kVar, in.swiggy.android.searchlanding.h.f63681a)) {
                    searchFragment.J1(0);
                    ((in.swiggy.android.searchlanding.helper.d) lazy.getF87262a()).a(false);
                    v vVar = (v) searchFragment.u1();
                    if (vVar.o5()) {
                        vVar.p4();
                    } else {
                        io.ktor.client.plugins.api.c cVar = vVar.J2;
                        ObservableField observableField = (ObservableField) cVar.b;
                        if (!Intrinsics.e(observableField.b, "#000000")) {
                            observableField.f("#ffffffff");
                            ((ObservableBoolean) cVar.f85984d).f(true);
                            cVar.Z();
                        }
                    }
                } else if (!Intrinsics.e(kVar, in.swiggy.android.searchlanding.i.f63698a)) {
                    if (!(kVar instanceof in.swiggy.android.searchlanding.j)) {
                        p.j();
                        return null;
                    }
                    ((ObservableField) ((v) searchFragment.u1()).J2.b).f("#00FFFFFF");
                    int iIntValue = ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) searchFragment.D1().get())).u().z().intValue();
                    dagger.a aVar2 = searchFragment.U1;
                    if (aVar2 == null) {
                        Intrinsics.l("resourceService");
                        throw null;
                    }
                    searchFragment.J1(((in.swiggy.android.mvvm.services.k) aVar2.get()).n(in.swiggy.android.commonsui.ui.g.dimen_10dp) + iIntValue);
                    ((in.swiggy.android.searchlanding.helper.d) lazy.getF87262a()).a(true);
                    in.swiggy.android.searchlanding.g gVarT4 = ((v) searchFragment.u1()).T4();
                    ((in.swiggy.android.overlays.preSearchOverlay.b) gVarT4.f63670c).f61440d = true;
                    in.swiggy.android.analytics.interfaces.a aVar3 = gVarT4.f63672e;
                    l lVar = gVarT4.f63678k;
                    if (lVar == null || (strK = lVar.k()) == null) {
                        strK = "";
                    }
                    aVar3.a(aVar3.g("explore", "search_highligh_context_impression", strK, "-"));
                    in.swiggy.android.cappingsdk.b bVar3 = (in.swiggy.android.cappingsdk.b) gVarT4.f63671d.get();
                    CappingMode cappingMode = CappingMode.VIEW;
                    l lVar2 = gVarT4.f63678k;
                    if (lVar2 != null) {
                        String strF = lVar2.f();
                        String entityType = lVar2.getEntityType();
                        if (strF != null && entityType != null) {
                            aVar = new in.swiggy.android.cappingsdk.a(strF, entityType, lVar2.getFrequencyCapping(), true);
                        }
                    }
                    bVar3.c(cappingMode, aVar);
                }
                return Unit.f87273a;
            case 4:
                boolean zBooleanValue4 = ((Boolean) obj).booleanValue();
                int i7 = SearchFragment.y2;
                k kVar2 = (k) ((v) searchFragment.u1()).T4().f63675h.getValue();
                if (zBooleanValue4 && (kVar2 instanceof in.swiggy.android.searchlanding.j)) {
                    ((c2) searchFragment.t1()).Z1.setImageDrawable(((in.swiggy.android.searchlanding.j) kVar2).f63699a);
                }
                return Unit.f87273a;
            case 5:
                ListingCardEntity listingCardEntity = (ListingCardEntity) obj;
                int i8 = SearchFragment.y2;
                listingCardEntity.getClass();
                if (listingCardEntity instanceof MenuItemV2Entity) {
                    MenuItemV2Entity menuItemV2Entity = (MenuItemV2Entity) listingCardEntity;
                    MenuItem menuItem = menuItemV2Entity.getData().getMenuItem();
                    Restaurant restaurant = menuItemV2Entity.getData().getRestaurant();
                    AnalyticsData analyticsData = menuItemV2Entity.getAnalyticsData();
                    AnalyticsData restaurantAnalyticsData = menuItemV2Entity.getRestaurantAnalyticsData();
                    dagger.a aVar4 = searchFragment.Z1;
                    if (aVar4 == null) {
                        Intrinsics.l("relevanceManager");
                        throw null;
                    }
                    Object obj2 = aVar4.get();
                    obj2.getClass();
                    in.swiggy.android.tejas.feature.relevance.b bVar4 = (in.swiggy.android.tejas.feature.relevance.b) obj2;
                    Optional optional = searchFragment.W1;
                    if (optional == null) {
                        Intrinsics.l("menuItemDetailsBottomSheetFragmentV2Navigator");
                        throw null;
                    }
                    if (!optional.isPresent()) {
                        optional = null;
                    }
                    if (optional != null && ((in.swiggy.android.commonapp.navigator.g) optional.get()) != null) {
                        restaurant.getClass();
                        FragmentActivity activity = searchFragment.getActivity();
                        AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
                        if (appCompatActivity != null && (supportFragmentManager = appCompatActivity.getSupportFragmentManager()) != null) {
                            int i9 = MenuItemDetailsBottomSheetFragmentV2.b2;
                            in.swiggy.android.dodineoutwidgets.di.a.M(in.swiggy.android.commonapp.navigator.a.n(menuItem, restaurant, analyticsData, restaurantAnalyticsData, bVar4), supportFragmentManager, "MenuItemDetailsBottomSheetFragmentV2", false);
                        }
                    }
                }
                return Unit.f87273a;
            case 6:
                ListingCardEntity listingCardEntity2 = (ListingCardEntity) obj;
                int i10 = SearchFragment.y2;
                listingCardEntity2.getClass();
                searchFragment.v2.invoke(listingCardEntity2);
                return Unit.f87273a;
            case 7:
                int i11 = SearchFragment.y2;
                ((in.swiggy.android.contextualtriggerkit.interfaces.a) ((v) searchFragment.u1()).y4().get()).d();
                return Unit.f87273a;
            case 8:
                boolean zBooleanValue5 = ((Boolean) obj).booleanValue();
                int i12 = SearchFragment.y2;
                if (zBooleanValue5) {
                    v0 adapter = ((c2) searchFragment.t1()).k2.getAdapter();
                    in.swiggy.android.mxn_common.common.a aVar5 = adapter instanceof in.swiggy.android.mxn_common.common.a ? (in.swiggy.android.mxn_common.common.a) adapter : null;
                    if (aVar5 != null) {
                        WeakReference weakReference = aVar5.f57900k;
                        RecyclerView recyclerView = weakReference == null ? null : (RecyclerView) weakReference.get();
                        if (aVar5.f57895f != null && recyclerView != null) {
                            d1 layoutManager = recyclerView.getLayoutManager();
                            if (layoutManager instanceof LinearLayoutManager) {
                                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                                int iB1 = linearLayoutManager.b1();
                                int iD1 = linearLayoutManager.d1();
                                while (iB1 <= iD1) {
                                    w1 w1VarM = recyclerView.M(iB1, false);
                                    if (w1VarM instanceof in.swiggy.android.mvvm.recyclerview.adapter.b) {
                                        q qVar = aVar5.f57895f;
                                        in.swiggy.android.mvvm.base.a aVar6 = (qVar != null && iB1 < qVar.size() && iB1 >= 0) ? (in.swiggy.android.mvvm.base.a) aVar5.f57895f.get(iB1) : null;
                                        if (aVar6 instanceof in.swiggy.android.mvvm.interfaces.a) {
                                            u uVar = (u) ((in.swiggy.android.mvvm.interfaces.a) aVar6);
                                            if (uVar.k1()) {
                                                uVar.p1();
                                                aVar5.f57901l.put(Integer.valueOf(aVar6.hashCode()), d0.b(((in.swiggy.android.mvvm.recyclerview.adapter.b) w1VarM).u));
                                            }
                                        }
                                    }
                                    iB1++;
                                }
                            }
                        }
                    }
                }
                return Unit.f87273a;
            default:
                boolean zBooleanValue6 = ((Boolean) obj).booleanValue();
                int i13 = SearchFragment.y2;
                try {
                    if (zBooleanValue6) {
                        if (searchFragment.getView() != null) {
                            ((c2) searchFragment.t1()).A1.m();
                        }
                    } else if (searchFragment.getView() != null) {
                        ((c2) searchFragment.t1()).A1.i();
                    }
                    break;
                } catch (Throwable th2) {
                    if (SearchFragment.class.isAnonymousClass()) {
                        name = SearchFragment.class.getName();
                        if (name.length() > 23) {
                            name = name.substring(name.length() - 23, name.length());
                        }
                    }
                    w.l(name, th2);
                }
                return Unit.f87273a;
        }
    }
}
