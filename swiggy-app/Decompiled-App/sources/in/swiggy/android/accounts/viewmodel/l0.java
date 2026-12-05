package in.swiggy.android.accounts.viewmodel;

import androidx.transition.h;
import in.swiggy.android.analytics_sdk.data.RefundsState;
import in.swiggy.android.mxn.feature.dineout.entityTile.ui.g;
import in.swiggy.klytics.model.common.f;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class l0 extends in.swiggy.android.base.h {
    public final Function0 A;
    public final RefundsState v;
    public final in.swiggy.android.accounts.servicelines.s w;
    public final in.swiggy.android.tejas.feature.order.history.model.a x;
    public final String y;
    public final in.swiggy.android.analytics_sdk.a z;

    public l0(RefundsState refundsState, in.swiggy.android.accounts.servicelines.s sVar, in.swiggy.android.tejas.feature.order.history.model.a aVar, String str, in.swiggy.android.analytics_sdk.a aVar2, Function0 function0) {
        refundsState.getClass();
        sVar.getClass();
        aVar2.getClass();
        this.v = refundsState;
        this.w = sVar;
        this.x = aVar;
        this.y = str;
        this.z = aVar2;
        this.A = function0;
    }

    public final void h4(boolean z) {
        final String compositeRefundId;
        in.swiggy.android.accounts.servicelines.s sVar = this.w;
        if ((sVar instanceof in.swiggy.android.accounts.servicelines.i) || (sVar instanceof in.swiggy.android.accounts.servicelines.l)) {
            compositeRefundId = null;
            in.swiggy.android.tejas.feature.order.history.model.a aVar = this.x;
            in.swiggy.android.tejas.feature.order.history.model.b bVarA = aVar != null ? aVar.a() : null;
            in.swiggy.android.tejas.feature.order.history.model.b.c cVar = bVarA instanceof in.swiggy.android.tejas.feature.order.history.model.b.c ? (in.swiggy.android.tejas.feature.order.history.model.b.c) bVarA : null;
            if (cVar != null) {
                compositeRefundId = cVar.getCompositeRefundId();
            }
        } else {
            compositeRefundId = this.y;
        }
        final RefundsState refundsState = this.v;
        in.swiggy.android.analytics_sdk.a aVar2 = this.z;
        if (z) {
            com.google.android.material.internal.l lVarA = aVar2.a();
            if (compositeRefundId == null) {
                compositeRefundId = "";
            }
            refundsState.getClass();
            final int i2 = 0;
            ((in.swiggy.android.analytics_sdk.d) lVarA.b).a(new Function0() { // from class: in.swiggy.android.analytics_sdk.event.senders.kmm.c
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i3 = i2;
                    RefundsState refundsState2 = refundsState;
                    String str = compositeRefundId;
                    switch (i3) {
                        case 0:
                            g gVar = in.swiggy.klytics.singleton.b.f84654a;
                            if (gVar == null) {
                                Intrinsics.l("core");
                                throw null;
                            }
                            ((in.swiggy.klytics.transformer.c) gVar.b).getClass();
                            String strY = h.y(p0.g(new Pair("composite_refund_id", str), new Pair("refundStatus", com.facebook.appevents.ml.g.E(refundsState2))));
                            g gVar2 = in.swiggy.klytics.singleton.b.f84654a;
                            if (gVar2 == null) {
                                Intrinsics.l("core");
                                throw null;
                            }
                            in.swiggy.klytics.transformer.c cVar2 = (in.swiggy.klytics.transformer.c) gVar2.b;
                            cVar2.getClass();
                            return cVar2.e(new f("click", CLConstants.LABEL_ACCOUNT, "click-refund-details", "-", 9999L, strY, new in.swiggy.klytics.model.input.e()));
                        default:
                            g gVar3 = in.swiggy.klytics.singleton.b.f84654a;
                            if (gVar3 == null) {
                                Intrinsics.l("core");
                                throw null;
                            }
                            ((in.swiggy.klytics.transformer.c) gVar3.b).getClass();
                            String strY2 = h.y(p0.g(new Pair("composite_refund_id", str), new Pair("refundStatus", com.facebook.appevents.ml.g.E(refundsState2))));
                            g gVar4 = in.swiggy.klytics.singleton.b.f84654a;
                            if (gVar4 == null) {
                                Intrinsics.l("core");
                                throw null;
                            }
                            in.swiggy.klytics.transformer.c cVar3 = (in.swiggy.klytics.transformer.c) gVar4.b;
                            cVar3.getClass();
                            return cVar3.e(new f("impression", CLConstants.LABEL_ACCOUNT, "impression-refund-details", "-", 9999L, strY2, new in.swiggy.klytics.model.input.e()));
                    }
                }
            });
            return;
        }
        com.google.android.material.internal.l lVarA2 = aVar2.a();
        if (compositeRefundId == null) {
            compositeRefundId = "";
        }
        refundsState.getClass();
        final int i3 = 1;
        ((in.swiggy.android.analytics_sdk.d) lVarA2.b).a(new Function0() { // from class: in.swiggy.android.analytics_sdk.event.senders.kmm.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                RefundsState refundsState2 = refundsState;
                String str = compositeRefundId;
                switch (i4) {
                    case 0:
                        g gVar = in.swiggy.klytics.singleton.b.f84654a;
                        if (gVar == null) {
                            Intrinsics.l("core");
                            throw null;
                        }
                        ((in.swiggy.klytics.transformer.c) gVar.b).getClass();
                        String strY = h.y(p0.g(new Pair("composite_refund_id", str), new Pair("refundStatus", com.facebook.appevents.ml.g.E(refundsState2))));
                        g gVar2 = in.swiggy.klytics.singleton.b.f84654a;
                        if (gVar2 == null) {
                            Intrinsics.l("core");
                            throw null;
                        }
                        in.swiggy.klytics.transformer.c cVar2 = (in.swiggy.klytics.transformer.c) gVar2.b;
                        cVar2.getClass();
                        return cVar2.e(new f("click", CLConstants.LABEL_ACCOUNT, "click-refund-details", "-", 9999L, strY, new in.swiggy.klytics.model.input.e()));
                    default:
                        g gVar3 = in.swiggy.klytics.singleton.b.f84654a;
                        if (gVar3 == null) {
                            Intrinsics.l("core");
                            throw null;
                        }
                        ((in.swiggy.klytics.transformer.c) gVar3.b).getClass();
                        String strY2 = h.y(p0.g(new Pair("composite_refund_id", str), new Pair("refundStatus", com.facebook.appevents.ml.g.E(refundsState2))));
                        g gVar4 = in.swiggy.klytics.singleton.b.f84654a;
                        if (gVar4 == null) {
                            Intrinsics.l("core");
                            throw null;
                        }
                        in.swiggy.klytics.transformer.c cVar3 = (in.swiggy.klytics.transformer.c) gVar4.b;
                        cVar3.getClass();
                        return cVar3.e(new f("impression", CLConstants.LABEL_ACCOUNT, "impression-refund-details", "-", 9999L, strY2, new in.swiggy.klytics.model.input.e()));
                }
            }
        });
    }

    public /* synthetic */ l0(RefundsState refundsState, in.swiggy.android.accounts.servicelines.s sVar, in.swiggy.android.tejas.feature.order.history.model.a aVar, in.swiggy.android.analytics_sdk.a aVar2, Function0 function0, int i2) {
        this(refundsState, sVar, (i2 & 4) != 0 ? null : aVar, "", aVar2, function0);
    }
}
