package in.swiggy.android.accounts.servicelines;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.swiggy.gandalf.widgets.v2.PastOrderCTAEnum;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends s {
    public final Function2 p;
    public final kotlin.jvm.functions.c q;
    public final kotlin.jvm.functions.c r;
    public final androidx.camera.core.imagecapture.k s;
    public final in.swiggy.android.analytics.newrelic.b t;
    public final BusinessLine u;
    public String v;
    public final int w;
    public boolean x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Function1 function1, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.tejas.apiServices.f fVar, in.swiggy.android.accounts.fragmentservices.interfaces.a aVar, Function2 function2, kotlin.jvm.functions.c cVar, kotlin.jvm.functions.c cVar2, androidx.camera.core.imagecapture.k kVar2, in.swiggy.android.analytics.newrelic.b bVar) {
        super(function1, kVar, fVar, aVar);
        BusinessLine businessLine = BusinessLine.Food;
        fVar.getClass();
        aVar.getClass();
        kVar2.getClass();
        businessLine.getClass();
        this.p = function2;
        this.q = cVar;
        this.r = cVar2;
        this.s = kVar2;
        this.t = bVar;
        this.u = businessLine;
        this.w = 5;
    }

    public static String p(Order order) throws JSONException {
        order.getClass();
        JSONObject jSONObject = new JSONObject();
        List<in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.b> list = order.shipments;
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.b) {
                arrayList.add(obj);
            }
        }
        jSONObject.put("is_splitable_order", !arrayList.isEmpty());
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        return string;
    }

    public static in.swiggy.android.tejas.feature.order.history.model.a q(Order order) {
        ArrayList arrayList;
        ArrayList arrayListA;
        in.swiggy.android.tejas.feature.order.history.model.f fVar = order.mPLData;
        if (fVar == null || (arrayListA = fVar.a()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Object obj : arrayListA) {
                if (Intrinsics.e(((in.swiggy.android.tejas.feature.order.history.model.a) obj).c(), PastOrderCTAEnum.PAST_ORDER_CTA_ENUM_REFUND_DETAILS.INSTANCE)) {
                    arrayList.add(obj);
                }
            }
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        return (in.swiggy.android.tejas.feature.order.history.model.a) arrayList.get(0);
    }

    @Override // in.swiggy.android.accounts.servicelines.s
    public final String i() {
        return this.f29666a.d(in.swiggy.android.accounts.h.fetch_order_retry_text, "food");
    }

    @Override // in.swiggy.android.accounts.servicelines.s
    public final String j() {
        return this.f29666a.getString(in.swiggy.android.accounts.h.food);
    }

    @Override // in.swiggy.android.accounts.servicelines.s
    public final Boolean k() {
        return Boolean.valueOf(e() > 0 && this.x);
    }

    @Override // in.swiggy.android.accounts.servicelines.s
    public final io.reactivex.disposables.b n(r rVar) {
        rVar.getClass();
        String str = this.v;
        androidx.camera.core.imagecapture.k kVar = this.s;
        io.reactivex.t orderHistory = ((in.swiggy.android.tejas.feature.order.history.b) kVar.f1365c).getOrderHistory(this.w, str);
        int i2 = 2;
        com.google.firebase.crashlytics.internal.concurrency.b bVar = new com.google.firebase.crashlytics.internal.concurrency.b(new in.swiggy.android.accounts.order.a(kVar, i2), 10);
        orderHistory.getClass();
        int i3 = 1;
        io.reactivex.internal.operators.single.d dVar = new io.reactivex.internal.operators.single.d(new io.reactivex.internal.operators.single.a(new io.reactivex.internal.operators.single.b(new io.reactivex.internal.operators.single.b(new io.reactivex.internal.operators.single.b(orderHistory, bVar, i2), new com.google.firebase.crashlytics.internal.concurrency.b(new in.swiggy.android.accounts.order.a(kVar, 3), 11), i3), new com.google.firebase.crashlytics.internal.concurrency.b(new g(this, rVar, 0), 12), i2), new com.google.firebase.crashlytics.internal.concurrency.b(new g(this, rVar, i3), 13), i3).e(io.reactivex.schedulers.f.f86927c), io.reactivex.android.schedulers.b.a(), 0);
        ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(io.reactivex.internal.functions.c.f86442d, io.reactivex.internal.functions.c.f86443e);
        dVar.c(consumerSingleObserver);
        return consumerSingleObserver;
    }

    @Override // in.swiggy.android.accounts.servicelines.s
    public final void o() {
        this.v = null;
        this.x = false;
    }
}
