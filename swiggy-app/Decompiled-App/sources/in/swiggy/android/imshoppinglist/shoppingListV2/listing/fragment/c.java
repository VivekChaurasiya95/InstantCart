package in.swiggy.android.imshoppinglist.shoppingListV2.listing.fragment;

import android.os.Bundle;
import com.facebook.appevents.iap.t;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.h;
import in.swiggy.android.imCart.y;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.viewmodelfactoryutils.error.j;
import io.reactivex.internal.operators.flowable.m0;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.i;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53123a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i2) {
        this.f53123a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f53123a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ShoppingListV2FragmentViewModel shoppingListV2FragmentViewModel = (ShoppingListV2FragmentViewModel) obj;
                j jVar = new j(h.connection_error, "", null, new ShoppingListV2FragmentViewModel$errorViewModelFactory$2$1(0, shoppingListV2FragmentViewModel, ShoppingListV2FragmentViewModel.class, "makeApiCall", "makeApiCall()V", 0), new c(shoppingListV2FragmentViewModel, 3));
                dagger.b bVar = shoppingListV2FragmentViewModel.p;
                if (bVar != null) {
                    bVar.injectMembers(jVar);
                    return jVar;
                }
                Intrinsics.l("instamartErrorVmFactoryMembersInjector");
                throw null;
            case 1:
                ((ShoppingListV2FragmentViewModel) obj).U3();
                return Unit.f87273a;
            case 2:
                Bundle bundle = ((ShoppingListV2FragmentViewModel) obj).f57508a;
                Object obj2 = bundle != null ? bundle.get("parentData") : null;
                if (obj2 instanceof ArrayList) {
                    return (ArrayList) obj2;
                }
                return null;
            case 3:
                ShoppingListV2FragmentViewModel shoppingListV2FragmentViewModel2 = (ShoppingListV2FragmentViewModel) obj;
                dagger.a aVar = shoppingListV2FragmentViewModel2.u;
                if (aVar == null) {
                    Intrinsics.l("clickActionNavigationService");
                    throw null;
                }
                Object obj3 = aVar.get();
                obj3.getClass();
                ((p) obj3).q(shoppingListV2FragmentViewModel2.j(), false);
                io.reactivex.disposables.a aVar2 = shoppingListV2FragmentViewModel2.z;
                if (aVar2 != null) {
                    aVar2.dispose();
                }
                io.reactivex.disposables.a aVar3 = new io.reactivex.disposables.a();
                shoppingListV2FragmentViewModel2.z = aVar3;
                dagger.a aVar4 = shoppingListV2FragmentViewModel2.v;
                if (aVar4 == null) {
                    Intrinsics.l(LogSubCategory.Action.USER);
                    throw null;
                }
                m0 m0VarP = ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) aVar4.get())).O.i(io.reactivex.schedulers.f.f86927c).p(io.reactivex.android.schedulers.b.a());
                final a aVar5 = new a(shoppingListV2FragmentViewModel2);
                aVar3.b(m0VarP.k(new io.reactivex.functions.b() { // from class: in.swiggy.android.imshoppinglist.shoppingListV2.listing.fragment.b
                    @Override // io.reactivex.functions.b
                    public final void accept(Object obj4) {
                        aVar5.invoke(obj4);
                    }
                }));
                return Unit.f87273a;
            case 4:
                dagger.a aVar6 = ((ShoppingListV2FragmentViewModel) obj).f53096d;
                if (aVar6 != null) {
                    return Integer.valueOf((int) (((double) ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) aVar6.get())).b.c()) * 0.25d));
                }
                Intrinsics.l("contextService");
                throw null;
            case 5:
                dagger.a aVar7 = ((ShoppingListV2FragmentViewModel) obj).f53096d;
                if (aVar7 != null) {
                    return Integer.valueOf((int) (((double) ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) aVar7.get())).b.c()) * 0.55d));
                }
                Intrinsics.l("contextService");
                throw null;
            case 6:
                dagger.a aVar8 = ((ShoppingListV2FragmentViewModel) obj).s;
                if (aVar8 == null) {
                    Intrinsics.l("dlsImageUrlBuilder");
                    throw null;
                }
                Object obj4 = aVar8.get();
                obj4.getClass();
                return in.swiggy.android.commonsui.utils.dls.j.a((in.swiggy.android.commonsui.utils.dls.j) obj4, BusinessLine.Instamart, 1500, -1, false, false, 1010).b(-1, 1500, "IM-PD-Assets/Smartlist/fullpage_bg.png");
            case 7:
                Bundle bundle2 = ((ShoppingListV2FragmentViewModel) obj).f57508a;
                if (bundle2 != null) {
                    return bundle2.getString("listType");
                }
                return null;
            case 8:
                IFeatureFlags iFeatureFlags = ((ShoppingListV2FragmentViewModel) obj).L;
                if (iFeatureFlags != null) {
                    return Boolean.valueOf(!in.swiggy.android.feature.home.bookinghud.f.q(iFeatureFlags).f69592a);
                }
                Intrinsics.l("featureFlags");
                throw null;
            case 9:
                HashMap map = new HashMap();
                in.swiggy.android.mxn.grid.nativemxn.j jVar2 = ((ShoppingListV2FragmentViewModel) obj).f53101i;
                if (jVar2 == null) {
                    Intrinsics.l("gridWidgetViewProviderV2");
                    throw null;
                }
                map.putAll(jVar2.a());
                map.putAll(t.E());
                return map;
            case 10:
                dagger.a aVar9 = ((ShoppingListV2FragmentViewModel) obj).f53098f;
                if (aVar9 != null) {
                    return i.c(((in.swiggy.android.mxn.instamart.shoppingList.state.a) aVar9.get()).f59994d);
                }
                Intrinsics.l("selectionState");
                throw null;
            case 11:
                return ((y) ((ShoppingListV2FragmentViewModel) obj).R3().get()).E();
            case 12:
                ((y) ((ShoppingListV2FragmentViewModel) obj).R3().get()).o(new in.swiggy.android.imCart.operations.d(false));
                return Unit.f87273a;
            default:
                return (ArrayList) obj;
        }
    }
}
