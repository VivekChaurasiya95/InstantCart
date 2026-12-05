package in.swiggy.android.dash.timeline.list.viewModel;

import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import in.swiggy.android.tejas.feature.timeline.model.TimelineState;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract class z implements in.swiggy.android.dash.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f41205a;

    public z(String str) {
        this.f41205a = str;
    }

    public final String a(OrderInfo orderInfo) {
        return Intrinsics.e(orderInfo != null ? orderInfo.getOrderType() : null, OrderInfo.ORDER_TYPE_PUDO) ? "go-track" : "store-track";
    }

    public final void c(in.swiggy.android.analytics.interfaces.a aVar, OrderInfo orderInfo, String str, String str2, String str3) {
        aVar.getClass();
        aVar.a(aVar.f(9999, a(orderInfo), str, str2, str3));
    }

    public abstract boolean d();

    public abstract void e(TimelineState timelineState);

    public void b() {
    }
}
