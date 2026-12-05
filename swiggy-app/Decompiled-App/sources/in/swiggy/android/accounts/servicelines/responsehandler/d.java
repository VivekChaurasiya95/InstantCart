package in.swiggy.android.accounts.servicelines.responsehandler;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.swiggy.orderplatform.order.v2.LeafOrderStatus;
import com.swiggy.platform.shared.marketplace.v1.BusinessLine;
import in.swiggy.android.accounts.components.ui.header.f;
import in.swiggy.android.accounts.servicelines.o;
import in.swiggy.android.accounts.servicelines.s;
import in.swiggy.android.accounts.viewmodel.i0;
import in.swiggy.android.accounts.viewmodel.l0;
import in.swiggy.android.accounts.viewmodel.q;
import in.swiggy.android.analytics_sdk.data.RefundsState;
import in.swiggy.android.tejas.oldapi.network.responses.orderhistory.i;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.accounts.fragmentservices.interfaces.a f29664a;
    public final in.swiggy.android.analytics_sdk.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.b f29665c;

    public d(in.swiggy.android.accounts.fragmentservices.interfaces.a aVar, in.swiggy.android.analytics_sdk.a aVar2, dagger.b bVar) {
        aVar.getClass();
        aVar2.getClass();
        bVar.getClass();
        this.f29664a = aVar;
        this.b = aVar2;
        this.f29665c = bVar;
    }

    public static int c(String str) {
        str.getClass();
        if (str.equals(in.swiggy.android.tejas.extensions.a.b(BusinessLine.BUSINESS_LINE_INSTAMART.INSTANCE))) {
            return 4;
        }
        if (str.equals(in.swiggy.android.tejas.extensions.a.b(BusinessLine.BUSINESS_LINE_INSTAMAX.INSTANCE))) {
            return 6;
        }
        if (str.equals(in.swiggy.android.tejas.extensions.a.b(BusinessLine.BUSINESS_LINE_HANDPICKED.INSTANCE))) {
            return 5;
        }
        if (str.equals(in.swiggy.android.tejas.extensions.a.b(BusinessLine.BUSINESS_LINE_INSANELYGOOD.INSTANCE))) {
            return 7;
        }
        str.equals(in.swiggy.android.tejas.extensions.a.b(BusinessLine.BUSINESS_LINE_DINEOUT.INSTANCE));
        return 1;
    }

    public final q a(s sVar, in.swiggy.android.tejas.oldapi.network.responses.orderhistory.c cVar, String str, String str2, long j2, i iVar, in.swiggy.android.commons.utils.imageutil.BusinessLine businessLine) {
        businessLine.getClass();
        int iC = c(cVar.getBusinessLine());
        return new q(cVar.getDescription(), null, cVar.getTitle(), cVar.getDescription(), cVar.getTotal().getUnits(), j2 / 1000, null, false, true, false, new b(this, str, iC, cVar, businessLine, 0), new c(this, str, iC, 0), new c(this, str, iC, 1), str2, null, iC, null, cVar.getShipments(), null, iVar, cVar.getBusinessLine(), null, 9076740);
    }

    public final i0 b(s sVar, in.swiggy.android.tejas.oldapi.network.responses.orderhistory.c cVar, String str, String str2, long j2, in.swiggy.android.commons.utils.imageutil.BusinessLine businessLine) {
        String str3;
        l0 l0Var;
        businessLine.getClass();
        int iC = c(cVar.getBusinessLine());
        String description = cVar.getDescription();
        String title = cVar.getTitle();
        String description2 = cVar.getDescription();
        double units = cVar.getTotal().getUnits();
        long j3 = j2 / 1000;
        String refundStatus = cVar.getRefundStatus();
        if (Intrinsics.e(refundStatus, "NO_REFUND")) {
            str3 = str;
            l0Var = null;
        } else {
            refundStatus.getClass();
            str3 = str;
            l0Var = new l0(refundStatus.equals("REFUND_COMPLETED") ? RefundsState.COMPLETED : RefundsState.PROCESSING, sVar, (in.swiggy.android.tejas.feature.order.history.model.a) null, this.b, new c(this, str3, iC, 2), 12);
        }
        return new i0(description, null, title, description2, null, units, null, j3, false, true, false, null, 0, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, this.f29665c, false, str2, false, Boolean.FALSE, Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE), new b(this, str3, iC, cVar, businessLine, 1), new o(1), new f(11), null, new o(2), null, iC, null, l0Var, null, null, cVar.getShipments(), null, businessLine, cVar.getBusinessLine(), null, new coil3.disk.a(this, 19), null, 1786773506, 41);
    }

    public final boolean d(in.swiggy.android.tejas.oldapi.network.responses.orderhistory.c cVar) {
        String status = cVar.getStatus();
        return Intrinsics.e(status, in.swiggy.android.widget.list.expandable.cta.di.a.C(LeafOrderStatus.LEAF_ORDER_STATUS_FAILED.INSTANCE)) || Intrinsics.e(status, in.swiggy.android.widget.list.expandable.cta.di.a.C(LeafOrderStatus.LEAF_ORDER_STATUS_CANCELLED.INSTANCE)) || Intrinsics.e(status, in.swiggy.android.widget.list.expandable.cta.di.a.C(LeafOrderStatus.LEAF_ORDER_STATUS_COMPLETED.INSTANCE));
    }

    public final void e(String str, int i2, String str2, in.swiggy.android.commons.utils.imageutil.BusinessLine businessLine) {
        if (str != null) {
            boolean zE = Intrinsics.e(str2, in.swiggy.android.tejas.extensions.a.b(BusinessLine.BUSINESS_LINE_DINEOUT.INSTANCE));
            in.swiggy.android.accounts.fragmentservices.interfaces.a aVar = this.f29664a;
            if (!zE && businessLine != in.swiggy.android.commons.utils.imageutil.BusinessLine.Dineout) {
                ((in.swiggy.android.accounts.fragmentservices.impl.f) aVar).W(i2, str);
                return;
            }
            in.swiggy.android.accounts.fragmentservices.impl.f fVar = (in.swiggy.android.accounts.fragmentservices.impl.f) aVar;
            fVar.getClass();
            fVar.P();
            in.swiggy.android.feature.navigator.a.a(fVar.f29601l, new in.swiggy.android.accounts.fragmentservices.impl.b(fVar, str, 0));
        }
    }
}
