package in.swiggy.android.mvvm.home.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.mvvm.home.k0;
import in.swiggy.android.repositories.cart.services.MroFirstItemAddedEvent;
import in.swiggy.android.tejas.feature.edm.model.EdmPostableRating;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57843a;
    public final /* synthetic */ w b;

    public /* synthetic */ e(w wVar, int i2) {
        this.f57843a = i2;
        this.b = wVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f57843a;
        w wVar = this.b;
        switch (i2) {
            case 0:
                String str = (String) obj;
                str.getClass();
                kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(wVar);
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                kotlinx.coroutines.n.w(viewModelScope, kotlinx.coroutines.scheduling.d.f88225a, null, new HomeActivityViewModel$sendSessionExpiredEvent$1(str, wVar, null), 2);
                return Unit.f87273a;
            case 1:
                EdmPostableRating edmPostableRating = (EdmPostableRating) obj;
                edmPostableRating.getClass();
                wVar.R4().a(new k0(edmPostableRating));
                return Unit.f87273a;
            case 2:
                wVar.g4(true);
                return Unit.f87273a;
            case 3:
                if (((Boolean) obj).booleanValue()) {
                    MutableLiveData mutableLiveData = wVar.n4;
                    int iR = ((in.swiggy.android.repositories.saveablecontexts.f) wVar.b5()).r();
                    Object obj2 = wVar.X4().get();
                    obj2.getClass();
                    double dT = com.bumptech.glide.e.t((in.swiggy.koordinates.compass.core.b) obj2);
                    Object obj3 = wVar.X4().get();
                    obj3.getClass();
                    mutableLiveData.setValue(new in.swiggy.android.mvvm.home.models.a(iR, dT, com.bumptech.glide.e.u((in.swiggy.koordinates.compass.core.b) obj3)));
                }
                return Unit.f87273a;
            case 4:
                String str2 = (String) obj;
                str2.getClass();
                dagger.a aVar = wVar.Y2;
                if (aVar == null) {
                    Intrinsics.l("groupCartAnalyticsHandler");
                    throw null;
                }
                in.swiggy.grouporder.analytics.a aVar2 = (in.swiggy.grouporder.analytics.a) aVar.get();
                dagger.a aVar3 = wVar.X2;
                if (aVar3 == null) {
                    Intrinsics.l("groupCartSessionHandler");
                    throw null;
                }
                String str3 = ((in.swiggy.grouporder.m) aVar3.get()).s;
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = in.swiggy.android.analytics.gtm.b.b;
                aVar2.getClass();
                in.swiggy.android.analytics.interfaces.a aVar4 = aVar2.f84381a;
                aVar4.d(aVar4.i(str4, "click-cart", "-", "-", in.swiggy.grouporder.analytics.a.b(aVar2, str3), aVar2.c()));
                wVar.R4().a(new in.swiggy.android.mvvm.home.m(str2));
                return Unit.f87273a;
            case 5:
                ((in.swiggy.android.analytics.interfaces.a) wVar.a5().get()).a(((in.swiggy.android.analytics.interfaces.a) wVar.a5().get()).t(in.swiggy.android.analytics.gtm.b.b, "first-item-added-to-cart", ((MroFirstItemAddedEvent) obj).getRestaurantId(), 9999));
                return Unit.f87273a;
            case 6:
                wVar.Z4().edit().putLong("item_added_to_cart", System.currentTimeMillis()).apply();
                wVar.C4 = true;
                if (wVar.K5()) {
                    wVar.C5(false);
                }
                return Unit.f87273a;
            default:
                if (((in.swiggy.android.repositories.saveablecontexts.f) wVar.b5()).T()) {
                    wVar.R4().a(in.swiggy.android.mvvm.home.k.f57588a);
                }
                return Unit.f87273a;
        }
    }
}
