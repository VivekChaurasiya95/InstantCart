package in.swiggy.android.mvvm.viewmodels;

import android.content.SharedPreferences;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.dagger.w1;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;

/* JADX INFO: loaded from: classes6.dex */
public abstract class e extends in.swiggy.android.base.a {
    public final k D;
    public final in.swiggy.android.mvvm.e E;

    public e(in.swiggy.android.cartkit.interfaces.b bVar, in.swiggy.android.menupage.service.b bVar2, in.swiggy.android.tejas.feature.relevance.b bVar3, in.swiggy.android.mvvm.e eVar, AppType appType, ICartServiceProvider iCartServiceProvider) {
        super(bVar);
        this.E = eVar;
        w1 w1Var = (w1) eVar.f57536a;
        this.f30499g = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
        w1Var.B();
        this.f30500h = (in.swiggy.android.compass.defaulting.d) w1Var.x1.get();
        this.f30501i = (in.swiggy.android.repositories.saveablecontexts.d) w1Var.I5.get();
        this.f30502j = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
        this.f30503k = (SharedPreferences) w1Var.f40459d.get();
        this.f30504l = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        this.f30505m = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
        this.n = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
        this.o = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        this.p = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
        this.q = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
        this.r = (in.swiggy.android.analytics.impl.a) w1Var.Q.get();
        this.s = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
        this.t = (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get();
        if (appType.equals(AppType.Toing)) {
            this.D = new l(bVar, this.v, bVar2, bVar3);
        } else {
            this.D = new k(bVar, this.v, bVar2, bVar3);
        }
        k kVar = this.D;
        if (kVar.X1 == iCartServiceProvider) {
            return;
        }
        LambdaSubscriber lambdaSubscriber = kVar.U1;
        if (lambdaSubscriber != null) {
            SubscriptionHelper.cancel(lambdaSubscriber);
        }
        kVar.U1 = null;
        kVar.X1 = iCartServiceProvider;
        kVar.B4();
        if (kVar.V1 != null) {
            kVar.C4();
            kVar.F4();
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        this.D.onCleared();
        super.onCleared();
    }

    public final k p4() {
        return this.D;
    }
}
