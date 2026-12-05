package in.swiggy.android.payment.services.eligibility;

import in.juspay.services.HyperServices;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.mvvm.home.viewmodel.n;
import in.swiggy.android.tejas.payment.model.juspaywallet.JuspayAuthTokenEntry;
import io.reactivex.internal.operators.flowable.c0;
import io.reactivex.internal.operators.flowable.f0;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class e extends d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.payment.services.interfaces.a f61767i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(in.swiggy.android.payment.utility.juspay.b bVar, com.moengage.core.internal.repository.e eVar, in.swiggy.android.analytics.newrelic.b bVar2, in.swiggy.android.payment.services.interfaces.a aVar, in.swiggy.android.payment.services.interfaces.a aVar2) {
        super(bVar, eVar, bVar2, in.swiggy.android.payment.utility.eligibility.b.f61776g);
        bVar.getClass();
        bVar2.getClass();
        aVar.getClass();
        aVar2.getClass();
        this.f61767i = aVar;
    }

    @Override // in.swiggy.android.payment.services.eligibility.d
    public final void a(boolean z) {
        in.swiggy.android.mvvm.services.cred.a aVar = (in.swiggy.android.mvvm.services.cred.a) this.f61767i;
        if (!in.swiggy.android.widget.instamart.grid.di.a.n(aVar.f57909a).getCredEnabled() || !aVar.b()) {
            b();
            return;
        }
        in.swiggy.android.payment.utility.juspay.b bVar = this.f61760a;
        if (!z) {
            f(bVar.f61787j);
            return;
        }
        c cVar = new c(this, 3);
        io.reactivex.disposables.a aVar2 = (io.reactivex.disposables.a) this.f61766h.getF87262a();
        io.reactivex.processors.c cVar2 = bVar.r;
        cVar2.getClass();
        aVar2.b(new f0(cVar2, 1).l(new a(new in.swiggy.android.nux.login.b(cVar, 6), 7), new a(new c(this, 2), 8)));
        ((in.swiggy.android.payment.utility.placeorder.f) bVar.b.get()).c(new in.swiggy.android.imshoppinglist.databinding.f(bVar, 8));
    }

    @Override // in.swiggy.android.payment.services.eligibility.d
    public final void c(WeakReference weakReference, in.swiggy.android.payment.utility.eligibility.a aVar, n nVar) {
        weakReference.getClass();
        this.f61762d = nVar;
        this.f61765g = false;
        in.swiggy.android.mvvm.services.cred.a aVar2 = (in.swiggy.android.mvvm.services.cred.a) this.f61767i;
        if (in.swiggy.android.widget.instamart.grid.di.a.n(aVar2.f57909a).getCredEnabled() && aVar2.b()) {
            d(new in.swiggy.android.nux.loginsignup.ui.otp.a(this, 7));
        }
    }

    public final void f(Map map) {
        List list = (List) map.get("CHECKOUT");
        JuspayAuthTokenEntry juspayAuthTokenEntry = list != null ? (JuspayAuthTokenEntry) CollectionsKt.firstOrNull(list) : null;
        String authToken = juspayAuthTokenEntry != null ? juspayAuthTokenEntry.getAuthToken() : null;
        String mid = juspayAuthTokenEntry != null ? juspayAuthTokenEntry.getMid() : null;
        if (authToken == null || StringsKt.T(authToken) || mid == null || StringsKt.T(mid)) {
            b();
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        in.swiggy.android.mvvm.services.cred.a aVar = (in.swiggy.android.mvvm.services.cred.a) this.f61767i;
        aVar.f57909a.edit().putLong(aVar.f57910c, jCurrentTimeMillis).apply();
        c cVar = new c(this, 4);
        if (this.f61765g) {
            return;
        }
        io.reactivex.disposables.a aVar2 = (io.reactivex.disposables.a) this.f61766h.getF87262a();
        in.swiggy.android.payment.utility.juspay.b bVar = this.f61760a;
        io.reactivex.processors.c cVar2 = bVar.q;
        a aVar3 = new a(new c(this, 0), 2);
        cVar2.getClass();
        aVar2.b(new f0(new c0(cVar2, aVar3, 2), 1).l(new a(new in.swiggy.android.orderdetails.viewmodel.account.c(1, this, cVar), 3), new a(new c(this, 1), 4)));
        in.swiggy.android.tejas.payment.model.juspay.request.e.Companion companion = in.swiggy.android.tejas.payment.model.juspay.request.e.INSTANCE;
        String str = in.swiggy.android.payment.utility.placeorder.f.q;
        companion.getClass();
        in.swiggy.android.tejas.payment.model.juspay.request.e eVarA = in.swiggy.android.tejas.payment.model.juspay.request.e.Companion.a(str, mid);
        try {
            eVarA.getPayload().b(authToken);
            JSONObject jSONObject = new JSONObject(m.t().c(eVarA));
            HyperServices hyperServices = bVar.f61784g;
            if (hyperServices != null) {
                hyperServices.process(jSONObject);
            }
            bVar.j(jSONObject);
        } catch (Exception e2) {
            w.l("JuspaySdkWrapper", e2);
        }
    }
}
