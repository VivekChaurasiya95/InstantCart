package in.swiggy.android.imshoppinglist.shoppingListV2.search.service;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q1;
import androidx.work.impl.model.p;
import com.google.android.gms.ads.internal.client.b2;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.fragment.FragmentTransitionType;
import in.swiggy.android.discovery.usecases.g;
import in.swiggy.android.imshoppinglist.shoppingListV2.listing.data.UpdateShoppingListModel;
import in.swiggy.android.imshoppinglist.shoppingListV2.popup.SaveShoppingListPopup;
import in.swiggy.android.imshoppinglist.shoppingListV2.search.f;
import in.swiggy.android.imshoppinglist.shoppingListV2.search.fragment.ShoppingListSearchFragment;
import in.swiggy.android.imshoppinglist.shoppingListV2.search.fragment.ShoppingListSearchFragmentName;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.im.userPrefrence.UpdateShoppingListItem;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.collections.f0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f53316a;

    public b(e eVar) {
        this.f53316a = eVar;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        Object failure;
        Object failure2;
        Object failure3;
        l lVar = (l) obj;
        if (!lVar.b) {
            f fVar = (f) lVar.a();
            boolean zE = Intrinsics.e(fVar, in.swiggy.android.imshoppinglist.shoppingListV2.search.a.f53194a);
            e eVar = this.f53316a;
            if (zE) {
                eVar.h();
            } else if (fVar instanceof in.swiggy.android.imshoppinglist.shoppingListV2.search.b) {
                in.swiggy.android.imshoppinglist.shoppingListV2.search.b bVar = (in.swiggy.android.imshoppinglist.shoppingListV2.search.b) fVar;
                ShoppingListSearchFragmentName shoppingListSearchFragmentName = bVar.f53195a;
                Bundle bundle = bVar.b;
                boolean z = bVar.f53196c;
                shoppingListSearchFragmentName.getClass();
                bundle.getClass();
                try {
                    k kVar = Result.b;
                    ShoppingListSearchFragmentName shoppingListSearchFragmentName2 = ShoppingListSearchFragmentName.SHOPPING_LIST_SEARCH_SEARCH_RESULT;
                    if (shoppingListSearchFragmentName == shoppingListSearchFragmentName2) {
                        ShoppingListSearchFragmentName shoppingListSearchFragmentName3 = ShoppingListSearchFragmentName.SHOPPING_LIST_SEARCH_LANDING;
                        shoppingListSearchFragmentName3.getClass();
                        eVar.i().getSupportFragmentManager().popBackStack(shoppingListSearchFragmentName3.name(), 0);
                    }
                    ShoppingListSearchFragment shoppingListSearchFragment = new ShoppingListSearchFragment();
                    in.swiggy.android.instamart_widgets.di.a.F(bundle, "shopping_list_search_fragment_name", shoppingListSearchFragmentName);
                    if (shoppingListSearchFragment.getArguments() == null) {
                        shoppingListSearchFragment.setArguments(bundle);
                    } else {
                        Bundle arguments = shoppingListSearchFragment.getArguments();
                        if (arguments != null) {
                            arguments.putAll(bundle);
                        }
                    }
                    q1 q1VarBeginTransaction = eVar.i().getSupportFragmentManager().beginTransaction();
                    q1VarBeginTransaction.getClass();
                    if (z) {
                        q1VarBeginTransaction.d(shoppingListSearchFragmentName.name());
                    }
                    if (shoppingListSearchFragmentName == shoppingListSearchFragmentName2) {
                        in.swiggy.android.instamart_widgets.di.b.w(q1VarBeginTransaction, FragmentTransitionType.RIGHT_IN_RIGHT_OUT);
                    }
                    if (shoppingListSearchFragmentName == ShoppingListSearchFragmentName.SHOPPING_LIST_SEARCH_AUTO_SUGGEST) {
                        in.swiggy.android.instamart_widgets.di.b.w(q1VarBeginTransaction, FragmentTransitionType.FADE_IN_FADE_OUT);
                    }
                    q1VarBeginTransaction.g(in.swiggy.android.imshoppinglist.d.shopping_list_search_frame, shoppingListSearchFragment, null, 1);
                    failure3 = Integer.valueOf(((androidx.fragment.app.a) q1VarBeginTransaction).p(false));
                } catch (Throwable th) {
                    k kVar2 = Result.b;
                    failure3 = new Result.Failure(th);
                }
                Throwable thA = Result.a(failure3);
                if (thA != null) {
                    w.l("ShoppingListSearchService", thA);
                }
            } else if (Intrinsics.e(fVar, in.swiggy.android.imshoppinglist.shoppingListV2.search.c.f53197a)) {
                if (eVar.i().getSupportFragmentManager().getBackStackEntryCount() == 1) {
                    eVar.h();
                } else {
                    eVar.i().getSupportFragmentManager().popBackStack();
                }
            } else if (fVar instanceof in.swiggy.android.imshoppinglist.shoppingListV2.search.d) {
                ((in.swiggy.android.imshoppinglist.shoppingListV2.search.d) fVar).f53198a.getClass();
                try {
                    k kVar3 = Result.b;
                    dagger.a aVar = eVar.f53324f;
                    if (aVar == null) {
                        Intrinsics.l("searchItemsState");
                        throw null;
                    }
                    List<in.swiggy.android.mxn.instamart.model.b> listB = ((in.swiggy.android.mxn.instamart.shoppingList.state.a) aVar.get()).b();
                    ArrayList arrayList = new ArrayList();
                    for (in.swiggy.android.mxn.instamart.model.b bVar2 : listB) {
                        IMProductWithAnalytics iMProductWithAnalytics = bVar2.f59887a;
                        Map map = bVar2.b;
                        List<Variation> variations = iMProductWithAnalytics.getItem().getVariations();
                        ArrayList<Variation> arrayList2 = new ArrayList();
                        for (Object obj2 : variations) {
                            Integer num = (Integer) map.get(((Variation) obj2).getSpinId());
                            if (num != null && num.intValue() > 0) {
                                arrayList2.add(obj2);
                            }
                        }
                        ArrayList arrayList3 = new ArrayList(b0.q(arrayList2, 10));
                        for (Variation variation : arrayList2) {
                            Integer num2 = (Integer) map.get(variation.getSpinId());
                            int iIntValue = num2 != null ? num2.intValue() : 0;
                            arrayList3.add(new UpdateShoppingListItem(iIntValue, iMProductWithAnalytics.getItem().getProductId(), variation.getSpinId(), e.j(variation), variation.getQuantityPrimaryDescription(), iMProductWithAnalytics.getItem().getDisplayName()));
                        }
                        f0.u(arrayList3, arrayList);
                    }
                    int i2 = SaveShoppingListPopup.a2;
                    FragmentManager supportFragmentManager = eVar.i().getSupportFragmentManager();
                    supportFragmentManager.getClass();
                    in.swiggy.android.orderdetails.utils.b.b0(supportFragmentManager, new UpdateShoppingListModel(arrayList, (List) null, 5));
                    failure2 = Unit.f87273a;
                    Throwable thA2 = Result.a(failure2);
                    if (thA2 != null) {
                        w.l("ShoppingListSearchService", thA2);
                    }
                } catch (Throwable th2) {
                    k kVar4 = Result.b;
                    failure2 = new Result.Failure(th2);
                }
            } else if (fVar instanceof in.swiggy.android.imshoppinglist.shoppingListV2.search.e) {
                String str = ((in.swiggy.android.imshoppinglist.shoppingListV2.search.e) fVar).f53252a;
                BusinessLine businessLine = BusinessLine.Instamart;
                str.getClass();
                businessLine.getClass();
                try {
                    k kVar5 = Result.b;
                    eVar.m();
                    dagger.a aVar2 = eVar.f53328j;
                    if (aVar2 == null) {
                        Intrinsics.l("commonAppUtil");
                        throw null;
                    }
                    Object obj3 = aVar2.get();
                    obj3.getClass();
                    g gVar = (g) obj3;
                    AppCompatActivity appCompatActivityI = eVar.i();
                    Object obj4 = eVar.k().get();
                    obj4.getClass();
                    in.swiggy.android.mvvm.services.k kVar6 = (in.swiggy.android.mvvm.services.k) obj4;
                    dagger.a aVar3 = eVar.f53321c;
                    if (aVar3 == null) {
                        Intrinsics.l("swiggyEventHandler");
                        throw null;
                    }
                    Object obj5 = aVar3.get();
                    obj5.getClass();
                    in.swiggy.android.analytics.interfaces.a aVar4 = (in.swiggy.android.analytics.interfaces.a) obj5;
                    dagger.a aVar5 = eVar.f53322d;
                    if (aVar5 == null) {
                        Intrinsics.l("sharedPreferences");
                        throw null;
                    }
                    Object obj6 = aVar5.get();
                    obj6.getClass();
                    b2 b2VarA = gVar.a(appCompatActivityI, kVar6, aVar4, str, (SharedPreferences) obj6, AppType.Instamart, new ShoppingListSearchService$showVoicePopup$1$delegate$1(2, eVar, e.class, "handleVoiceSearchQuery", "handleVoiceSearchQuery(Ljava/lang/String;Ljava/lang/String;)V", 0), businessLine, false);
                    com.airbnb.lottie.network.f fVar2 = new com.airbnb.lottie.network.f(eVar.i(), eVar.f53330l);
                    if (fVar2.z()) {
                        b2VarA.d();
                    } else {
                        dagger.a aVar6 = eVar.f53322d;
                        if (aVar6 == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        Object obj7 = aVar6.get();
                        obj7.getClass();
                        if (Boolean.valueOf(((SharedPreferences) obj7).getBoolean("record_audio_permission_canbe_asked", true)).booleanValue()) {
                            b2VarA.b(fVar2);
                        } else {
                            b2VarA.c(fVar2);
                        }
                    }
                    failure = Unit.f87273a;
                    Throwable thA3 = Result.a(failure);
                    if (thA3 != null) {
                        w.l("ShoppingListSearchService", thA3);
                    }
                } catch (Throwable th3) {
                    k kVar7 = Result.b;
                    failure = new Result.Failure(th3);
                }
            } else if (fVar != null) {
                p.j();
                return null;
            }
        }
        return Unit.f87273a;
    }
}
