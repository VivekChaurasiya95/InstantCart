package in.swiggy.android.accounts.utils;

import com.swiggy.gandalf.widgets.v2.OrderStatus;
import com.swiggy.orderplatform.order.v2.LeafOrderStatus;
import in.swiggy.android.accounts.viewmodel.l0;
import in.swiggy.android.analytics_sdk.data.RefundsState;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.x;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e {
    public static final Pair a(h.a aVar, l0 l0Var) {
        aVar.getClass();
        if ((l0Var != null ? l0Var.v : null) == RefundsState.COMPLETED) {
            return new Pair(Integer.valueOf(in.swiggy.android.accounts.h.refunded), Integer.valueOf(in.swiggy.android.accounts.d.ic_refunded));
        }
        if ((l0Var != null ? l0Var.v : null) == RefundsState.PROCESSING) {
            return new Pair(Integer.valueOf(in.swiggy.android.accounts.h.process_refund), Integer.valueOf(in.swiggy.android.accounts.d.ic_refund_processing));
        }
        if (Intrinsics.e(aVar.getStatus(), in.swiggy.android.widget.list.expandable.cta.di.a.C(LeafOrderStatus.LEAF_ORDER_STATUS_CANCELLED.INSTANCE)) || Intrinsics.e(aVar.getStatus(), in.swiggy.android.widget.list.expandable.cta.di.a.C(LeafOrderStatus.LEAF_ORDER_STATUS_FAILED.INSTANCE))) {
            return new Pair(Integer.valueOf(in.swiggy.android.accounts.h.cancelled_text), Integer.valueOf(in.swiggy.android.accounts.d.ic_clear_filled));
        }
        if (Intrinsics.e(aVar.getStatus(), in.swiggy.android.widget.list.expandable.cta.di.a.C(LeafOrderStatus.LEAF_ORDER_STATUS_COMPLETED.INSTANCE))) {
            return new Pair(Integer.valueOf(in.swiggy.android.accounts.h.delivered_text), Integer.valueOf(in.swiggy.android.accounts.d.ic_check_filled));
        }
        return null;
    }

    public static final void b(final h.b bVar, k kVar, l0 l0Var) {
        bVar.getClass();
        final int i2 = 1;
        final int i3 = 0;
        final int i4 = 2;
        d(kVar, l0Var, x.q(bVar.e(), Order.ORDER_STATUS_DELIVERED, true), x.q(bVar.e(), "cancelled", true), x.q(bVar.e(), "SCHEDULED", true), new Function1() { // from class: in.swiggy.android.accounts.utils.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i3) {
                    case 0:
                        bVar.o(((Boolean) obj).booleanValue());
                        break;
                    case 1:
                        bVar.m((String) obj);
                        break;
                    default:
                        bVar.l((Integer) obj);
                        break;
                }
                return Unit.f87273a;
            }
        }, new Function1() { // from class: in.swiggy.android.accounts.utils.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i2) {
                    case 0:
                        bVar.o(((Boolean) obj).booleanValue());
                        break;
                    case 1:
                        bVar.m((String) obj);
                        break;
                    default:
                        bVar.l((Integer) obj);
                        break;
                }
                return Unit.f87273a;
            }
        }, new Function1() { // from class: in.swiggy.android.accounts.utils.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i4) {
                    case 0:
                        bVar.o(((Boolean) obj).booleanValue());
                        break;
                    case 1:
                        bVar.m((String) obj);
                        break;
                    default:
                        bVar.l((Integer) obj);
                        break;
                }
                return Unit.f87273a;
            }
        });
    }

    public static final void c(final h.c cVar, k kVar, l0 l0Var) {
        cVar.getClass();
        boolean zE = Intrinsics.e(cVar.b(), OrderStatus.ORDER_STATUS_DELIVERED.INSTANCE);
        boolean zE2 = Intrinsics.e(cVar.b(), OrderStatus.ORDER_STATUS_CANCELLED.INSTANCE);
        final int i2 = 0;
        Function1 function1 = new Function1() { // from class: in.swiggy.android.accounts.utils.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i2) {
                    case 0:
                        cVar.j(((Boolean) obj).booleanValue());
                        break;
                    case 1:
                        cVar.h((String) obj);
                        break;
                    default:
                        cVar.g((Integer) obj);
                        break;
                }
                return Unit.f87273a;
            }
        };
        final int i3 = 1;
        Function1 function2 = new Function1() { // from class: in.swiggy.android.accounts.utils.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i3) {
                    case 0:
                        cVar.j(((Boolean) obj).booleanValue());
                        break;
                    case 1:
                        cVar.h((String) obj);
                        break;
                    default:
                        cVar.g((Integer) obj);
                        break;
                }
                return Unit.f87273a;
            }
        };
        final int i4 = 2;
        d(kVar, l0Var, zE, zE2, false, function1, function2, new Function1() { // from class: in.swiggy.android.accounts.utils.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i4) {
                    case 0:
                        cVar.j(((Boolean) obj).booleanValue());
                        break;
                    case 1:
                        cVar.h((String) obj);
                        break;
                    default:
                        cVar.g((Integer) obj);
                        break;
                }
                return Unit.f87273a;
            }
        });
    }

    public static final void d(k kVar, l0 l0Var, boolean z, boolean z2, boolean z3, Function1 function1, Function1 function2, Function1 function3) {
        if ((l0Var != null ? l0Var.v : null) == RefundsState.COMPLETED) {
            function1.invoke(Boolean.TRUE);
            function2.invoke(kVar.getString(in.swiggy.android.accounts.h.refunded));
            function3.invoke(Integer.valueOf(in.swiggy.android.accounts.d.ic_refunded));
            return;
        }
        if ((l0Var != null ? l0Var.v : null) == RefundsState.PROCESSING) {
            function1.invoke(Boolean.TRUE);
            function2.invoke(kVar.getString(in.swiggy.android.accounts.h.process_refund));
            function3.invoke(Integer.valueOf(in.swiggy.android.accounts.d.ic_refund_processing));
            return;
        }
        if (z) {
            function1.invoke(Boolean.TRUE);
            function2.invoke(kVar.getString(in.swiggy.android.accounts.h.delivered_text));
            function3.invoke(Integer.valueOf(in.swiggy.android.accounts.d.ic_check_filled));
        } else if (z2) {
            function1.invoke(Boolean.TRUE);
            function2.invoke(kVar.getString(in.swiggy.android.accounts.h.cancelled_text));
            function3.invoke(Integer.valueOf(in.swiggy.android.accounts.d.ic_clear_filled));
        } else if (z3) {
            function1.invoke(Boolean.TRUE);
            function2.invoke(kVar.getString(in.swiggy.android.accounts.h.scheduled_text));
            function3.invoke(Integer.valueOf(in.swiggy.android.accounts.d.ic_scheduled));
        } else {
            function1.invoke(Boolean.FALSE);
            function2.invoke(null);
            function3.invoke(null);
        }
    }
}
