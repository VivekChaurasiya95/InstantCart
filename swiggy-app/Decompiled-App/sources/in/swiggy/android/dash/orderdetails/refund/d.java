package in.swiggy.android.dash.orderdetails.refund;

import androidx.databinding.ObservableBoolean;
import com.newrelic.agent.android.Agent;
import in.swiggy.android.mvvm.services.k;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements in.swiggy.android.dash.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.order.refund.b f40846a;
    public final in.swiggy.android.tejas.feature.order.refund.b.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f40847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonsui.view.fonts.d f40848d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f40849e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f40850f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableBoolean f40851g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableBoolean f40852h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableBoolean f40853i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f40854j;

    public d(in.swiggy.android.tejas.feature.order.refund.b bVar, in.swiggy.android.tejas.feature.order.refund.b.a aVar, k kVar, in.swiggy.android.commonsui.view.fonts.d dVar, a aVar2, in.swiggy.android.analytics.interfaces.a aVar3) {
        kVar.getClass();
        dVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        this.f40846a = bVar;
        this.b = aVar;
        this.f40847c = kVar;
        this.f40848d = dVar;
        this.f40849e = aVar2;
        this.f40850f = aVar3;
        this.f40851g = new ObservableBoolean(aVar.getUserInput() == null);
        this.f40852h = new ObservableBoolean();
        this.f40853i = new ObservableBoolean(Agent.MONO_INSTRUMENTATION_FLAG.equalsIgnoreCase(aVar.getUserInput()));
        String refundReceivedText = aVar.getRefundReceivedText();
        this.f40854j = refundReceivedText == null ? "" : refundReceivedText;
    }

    public final void a(String str) {
        in.swiggy.android.tejas.feature.order.refund.b bVar = this.f40846a;
        this.f40850f.d(this.f40850f.f(9999, "order-details", "click-did-you-receive-refund", bVar.getOrderId(), str));
        this.f40849e.b(new in.swiggy.android.tejas.feature.order.refund.api.a(bVar.getCompositeRefundId(), this.b.getSwiggyRefundId(), bVar.getTenant(), str));
    }

    @Override // in.swiggy.android.dash.c, in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
