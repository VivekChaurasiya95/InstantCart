package in.swiggy.android.accounts.servicelines;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends s {
    public final androidx.camera.core.imagecapture.k p;
    public final in.swiggy.android.analytics.newrelic.b q;
    public final String r;
    public String s;
    public boolean t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Function1 function1, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.tejas.apiServices.f fVar, in.swiggy.android.accounts.fragmentservices.interfaces.a aVar, androidx.camera.core.imagecapture.k kVar2, in.swiggy.android.analytics.newrelic.b bVar) {
        super(function1, kVar, fVar, aVar);
        fVar.getClass();
        aVar.getClass();
        kVar2.getClass();
        this.p = kVar2;
        this.q = bVar;
        this.r = kVar.getString(in.swiggy.android.accounts.h.gifting);
    }

    public static String p(in.swiggy.android.tejas.oldapi.models.order.f fVar) throws JSONException {
        fVar.getClass();
        boolean z = fVar.f().size() > 1;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_splitable_order", z);
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        return string;
    }

    @Override // in.swiggy.android.accounts.servicelines.s
    public final String i() {
        return this.f29666a.d(in.swiggy.android.accounts.h.fetch_order_retry_text, this.r);
    }

    @Override // in.swiggy.android.accounts.servicelines.s
    public final String j() {
        return this.r;
    }

    @Override // in.swiggy.android.accounts.servicelines.s
    public final Boolean k() {
        return Boolean.valueOf(e() > 0 && this.t);
    }

    @Override // in.swiggy.android.accounts.servicelines.s
    public final io.reactivex.disposables.b n(r rVar) {
        rVar.getClass();
        String str = this.s;
        androidx.camera.core.imagecapture.k kVar = this.p;
        io.reactivex.t giftingOrderHistory = ((in.swiggy.android.tejas.feature.order.history.b) kVar.f1365c).getGiftingOrderHistory(5, str);
        int i2 = 0;
        com.google.firebase.crashlytics.internal.concurrency.b bVar = new com.google.firebase.crashlytics.internal.concurrency.b(new in.swiggy.android.accounts.order.a(kVar, i2), 8);
        giftingOrderHistory.getClass();
        int i3 = 2;
        io.reactivex.internal.operators.single.b bVar2 = new io.reactivex.internal.operators.single.b(giftingOrderHistory, bVar, i3);
        int i4 = 1;
        io.reactivex.internal.operators.single.d dVar = new io.reactivex.internal.operators.single.d(new io.reactivex.internal.operators.single.a(new io.reactivex.internal.operators.single.b(new io.reactivex.internal.operators.single.b(bVar2, new com.google.firebase.crashlytics.internal.concurrency.b(new in.swiggy.android.accounts.order.a(kVar, i4), 9), i4), new com.google.firebase.crashlytics.internal.concurrency.b(new j(this, rVar, i2), 14), i3), new com.google.firebase.crashlytics.internal.concurrency.b(new j(this, rVar, i4), 15), i4).e(io.reactivex.schedulers.f.f86927c), io.reactivex.android.schedulers.b.a(), 0);
        ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(io.reactivex.internal.functions.c.f86442d, io.reactivex.internal.functions.c.f86443e);
        dVar.c(consumerSingleObserver);
        return consumerSingleObserver;
    }

    @Override // in.swiggy.android.accounts.servicelines.s
    public final void o() {
        this.t = false;
        this.s = null;
    }
}
