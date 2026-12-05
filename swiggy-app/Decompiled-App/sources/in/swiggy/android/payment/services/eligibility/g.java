package in.swiggy.android.payment.services.eligibility;

import in.swiggy.android.mvvm.home.viewmodel.n;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class g extends d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.moengage.core.internal.repository.e f61771i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.payment.utility.inappupi.a f61772j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f61773k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(in.swiggy.android.payment.utility.juspay.b bVar, com.moengage.core.internal.repository.e eVar, in.swiggy.android.analytics.newrelic.b bVar2, in.swiggy.android.payment.utility.inappupi.a aVar, in.swiggy.android.repositories.interfaces.a aVar2) {
        super(bVar, eVar, bVar2, in.swiggy.android.payment.utility.eligibility.c.f61777g);
        bVar.getClass();
        bVar2.getClass();
        aVar.getClass();
        aVar2.getClass();
        this.f61771i = eVar;
        this.f61772j = aVar;
        this.f61773k = aVar2;
    }

    @Override // in.swiggy.android.payment.services.eligibility.d
    public final void a(boolean z) {
        b bVar = new b(this, 1);
        if (this.f61765g) {
            return;
        }
        boolean z2 = this.f61764f;
        in.swiggy.android.payment.utility.juspay.b bVar2 = this.f61760a;
        if (!z2) {
            this.f61764f = true;
            ((io.reactivex.disposables.a) this.f61766h.getF87262a()).b(bVar2.s.l(new a(new in.swiggy.android.nux.login.b(bVar, 7), 0), new a(new b(this, 0), 1)));
        }
        in.swiggy.android.tejas.payment.model.juspay.request.g.Companion companion = in.swiggy.android.tejas.payment.model.juspay.request.g.INSTANCE;
        this.f61771i.getClass();
        String strT = ((in.swiggy.android.repositories.saveablecontexts.f) this.f61773k).t();
        strT.getClass();
        companion.getClass();
        bVar2.c(in.swiggy.android.tejas.payment.model.juspay.request.g.Companion.a("com.swiggy", strT));
    }

    @Override // in.swiggy.android.payment.services.eligibility.d
    public final void c(WeakReference weakReference, in.swiggy.android.payment.utility.eligibility.a aVar, n nVar) {
        weakReference.getClass();
        this.f61762d = nVar;
        this.f61765g = false;
        if (((in.swiggy.android.feature.inAppUpi.e) this.f61772j).d()) {
            d(new in.swiggy.android.nux.loginsignup.ui.otp.a(this, 8));
        }
    }
}
