package in.swiggy.android.partialcart;

import android.content.SharedPreferences;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MutableLiveData f61688a;
    public final MutableLiveData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MutableLiveData f61689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MutableLiveData f61690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MutableLiveData f61691e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MutableLiveData f61692f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q f61693g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i f61694h;

    public m(SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags, d0 d0Var, Function0 function0, Function0 function1, ICartServiceProvider iCartServiceProvider, IMroCartService iMroCartService, in.swiggy.android.repositories.cart.interfaces.f fVar, Function0 function2, io.reactivex.android.schedulers.e eVar, Function1 function3) {
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        d0Var.getClass();
        iCartServiceProvider.getClass();
        iMroCartService.getClass();
        fVar.getClass();
        eVar.getClass();
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f61688a = mutableLiveData;
        this.b = mutableLiveData;
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this.f61689c = mutableLiveData2;
        this.f61690d = mutableLiveData2;
        MutableLiveData mutableLiveData3 = new MutableLiveData();
        this.f61691e = mutableLiveData3;
        this.f61692f = mutableLiveData3;
        q qVar = new q(sharedPreferences, iFeatureFlags, d0Var, function0, function1);
        this.f61693g = qVar;
        this.f61694h = new i(iCartServiceProvider, iMroCartService, fVar, iFeatureFlags, function2, eVar, d0Var, new j(this, 0), new k(this), new j(this, 1), new AipPartialCartViewModelDelegate$controller$4(0, qVar, q.class, "arm", "arm()V", 0), new AipPartialCartViewModelDelegate$controller$5(0, qVar, q.class, "arm", "arm()V", 0), new AipPartialCartViewModelDelegate$controller$6(0, qVar, q.class, "resetCartSession", "resetCartSession()V", 0), new AipPartialCartViewModelDelegate$controller$7(0, qVar, q.class, "clearPlayedFlag", "clearPlayedFlag()V", 0), new l(function3, this));
    }

    public static void l(m mVar, int i2) {
        mVar.f61694h.f((i2 & 1) != 0, (i2 & 2) != 0);
    }

    public final MutableLiveData a() {
        return this.f61692f;
    }

    public final MutableLiveData b() {
        return this.f61690d;
    }

    public final MutableLiveData c() {
        return this.b;
    }

    public final ObservableField d() {
        return this.f61693g.f61706i;
    }

    public final ObservableField e() {
        return this.f61693g.f61704g;
    }

    public final ObservableBoolean f() {
        return this.f61693g.f61705h;
    }

    public final ObservableBoolean g() {
        return this.f61693g.f61703f;
    }

    public final void h() {
        i iVar = this.f61694h;
        u1 u1Var = iVar.t;
        if (u1Var != null) {
            u1Var.e(null);
        }
        iVar.t = null;
        iVar.p = false;
        iVar.v = true;
    }

    public final void i() {
        i iVar = this.f61694h;
        if (iVar.c()) {
            List listB = iVar.b();
            if (i.d(listB)) {
                return;
            }
            iVar.h(listB);
        }
    }

    public final void j() {
        i iVar = this.f61694h;
        if (iVar.c()) {
            List listB = iVar.b();
            boolean zD = i.d(listB);
            iVar.q = Boolean.valueOf(zD);
            Iterator it = listB.iterator();
            int iA0 = 0;
            while (it.hasNext()) {
                iA0 += ((MroCartEntry) it.next()).getCart().a0();
            }
            iVar.r = Integer.valueOf(iA0);
            if (zD) {
                ((AipPartialCartViewModelDelegate$controller$6) iVar.f61684m).invoke();
                if (iVar.p) {
                    iVar.p = false;
                    iVar.f61680i.invoke();
                }
            }
        }
    }

    public final List k() {
        List<MroCartEntry> listB = this.f61694h.b();
        ArrayList arrayList = new ArrayList();
        for (MroCartEntry mroCartEntry : listB) {
            String restaurantId = mroCartEntry.getContext().getRestaurantId();
            if (StringsKt.T(restaurantId)) {
                String strG0 = mroCartEntry.getCart().g0();
                if (strG0 == null) {
                    strG0 = "";
                }
                restaurantId = strG0;
            }
            if (StringsKt.T(restaurantId)) {
                restaurantId = null;
            }
            if (restaurantId != null) {
                arrayList.add(restaurantId);
            }
        }
        return CollectionsKt.E0(CollectionsKt.H0(arrayList));
    }

    public final void m() {
        i iVar = this.f61694h;
        u1 u1Var = iVar.t;
        if (u1Var != null) {
            u1Var.e(null);
        }
        iVar.t = null;
        LambdaSubscriber lambdaSubscriber = iVar.s;
        if (lambdaSubscriber != null) {
            SubscriptionHelper.cancel(lambdaSubscriber);
        }
        iVar.s = null;
        iVar.p = false;
        iVar.v = false;
        iVar.q = null;
        iVar.r = null;
        u1 u1Var2 = iVar.u;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        iVar.u = null;
        q qVar = this.f61693g;
        qVar.f61707j = false;
        qVar.f61708k = false;
        qVar.c();
    }
}
