package in.swiggy.android.feature.collection;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.swiggy.gandalf.widgets.v2.RequestMode;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.mndutils.navigation.h2;
import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48007a;
    public final /* synthetic */ k0 b;

    public /* synthetic */ c0(k0 k0Var, int i2) {
        this.f48007a = i2;
        this.b = k0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f48007a;
        boolean zN = false;
        k0 k0Var = this.b;
        switch (i2) {
            case 0:
                Function0 function0 = (Function0) obj;
                function0.getClass();
                k0Var.getClass();
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(k0Var), null, null, new CollectionFragmentViewModelKt$actionWithoutTranslationEvents$1(function0, null), 3);
                return Unit.f87273a;
            case 1:
                in.swiggy.android.tejas.feature.home.model.pageconfig.eventtriggercta.b bVar = (in.swiggy.android.tejas.feature.home.model.pageconfig.eventtriggercta.b) obj;
                bVar.getClass();
                k0Var.H7(ApiSource.Manual, bVar.k());
                return Unit.f87273a;
            case 2:
                int iIntValue = ((Integer) obj).intValue();
                ObservableArrayList observableArrayList = k0Var.Z;
                if (!observableArrayList.isEmpty() && iIntValue < observableArrayList.size() && iIntValue != -1) {
                    in.swiggy.android.commons.utils.w.e("LandingCollectionFragmentViewModel", "itemSize->" + observableArrayList.size() + ",position ->" + iIntValue);
                }
                return Boolean.FALSE;
            case 3:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                if (k0Var.g6.b && k0Var.Z.size() > 0) {
                    ObservableInt observableInt = k0Var.b7;
                    if (zBooleanValue) {
                        observableInt.f(0);
                    } else {
                        observableInt.f(8);
                    }
                    k0Var.K1(zBooleanValue);
                    k0Var.o6(new in.swiggy.android.feature.collection.navigation.h(zBooleanValue));
                }
                return Unit.f87273a;
            case 4:
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) obj;
                linearLayoutManager.getClass();
                k0Var.k6.f(false);
                k0Var.D7(linearLayoutManager.b1(), linearLayoutManager);
                return Unit.f87273a;
            case 5:
                k0Var.K1(((Boolean) obj).booleanValue());
                return Unit.f87273a;
            case 6:
                int iIntValue2 = ((Integer) obj).intValue();
                ObservableArrayList observableArrayList2 = k0Var.Z;
                if (!observableArrayList2.isEmpty() && iIntValue2 < observableArrayList2.size()) {
                    zN = CollectionsKt.N(in.swiggy.android.discovery.pageviewmodels.i0.t, observableArrayList2.get(iIntValue2).getClass());
                }
                return Boolean.valueOf(zN);
            case 7:
                int iIntValue3 = ((Integer) obj).intValue();
                ObservableArrayList observableArrayList3 = k0Var.Z;
                if (observableArrayList3.isEmpty() || iIntValue3 >= observableArrayList3.size()) {
                    return null;
                }
                in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) observableArrayList3.get(iIntValue3);
                return new in.swiggy.android.discovery.pageviewmodels.k0((in.swiggy.android.mvvm.recyclerview.adapter.a) ((in.swiggy.android.listingkit.widgets.c) k0Var.o5().get()).f55492d.get(aVar.getClass()), aVar);
            case 8:
                ((Integer) obj).getClass();
                return Integer.valueOf(k0Var.f7());
            case 9:
                in.swiggy.android.tejas.feature.home.model.primaryfilter.h hVar = (in.swiggy.android.tejas.feature.home.model.primaryfilter.h) obj;
                hVar.getClass();
                k0Var.c4.setValue(new in.swiggy.android.commons.utils.l(new h2(hVar.b(), new c0(k0Var, 12), false)));
                return Unit.f87273a;
            case 10:
                in.swiggy.android.tejas.feature.home.model.primaryfilter.h hVar2 = (in.swiggy.android.tejas.feature.home.model.primaryfilter.h) obj;
                hVar2.getClass();
                String strC = hVar2.c();
                k0Var.Y5.clear();
                k0Var.x0(strC, RequestMode.REQUEST_MODE_VEG_MODE_UPDATE.INSTANCE);
                return Unit.f87273a;
            case 11:
                in.swiggy.android.tejas.oldapi.models.cart.b0 b0Var = (in.swiggy.android.tejas.oldapi.models.cart.b0) obj;
                b0Var.getClass();
                dagger.a aVar2 = k0Var.y5;
                if (aVar2 != null) {
                    Object obj2 = aVar2.get();
                    in.swiggy.android.mvvm.services.g gVar = obj2 instanceof in.swiggy.android.mvvm.services.g ? (in.swiggy.android.mvvm.services.g) obj2 : null;
                    if (gVar != null) {
                        gVar.D(b0Var);
                    }
                }
                return Unit.f87273a;
            case 12:
                String str = (String) obj;
                str.getClass();
                k0Var.Y5.clear();
                k0Var.x0(str, RequestMode.REQUEST_MODE_VEG_MODE_UPDATE.INSTANCE);
                return Unit.f87273a;
            default:
                String str2 = (String) obj;
                IMroCartService iMroCartServiceM4 = k0Var.M4();
                if (str2 == null) {
                    str2 = "";
                }
                return CartServiceProviderExtensionsKt.getCartServiceForRestaurant(iMroCartServiceM4, str2);
        }
    }
}
