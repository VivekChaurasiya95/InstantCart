package in.swiggy.android.orderdetails.viewmodel.account;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.ViewModelKt;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.dash.orderdetails.viewmodels.a0;
import in.swiggy.android.dash.orderdetails.viewmodels.c0;
import in.swiggy.android.dash.orderdetails.viewmodels.z;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import in.swiggy.android.tejas.oldapi.models.order.OrderItem;
import in.swiggy.android.tejas.oldapi.models.order.r;
import in.swiggy.android.tejas.oldapi.models.order.t;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends in.swiggy.android.base.g {
    public static final String V = l.class.getSimpleName().concat(".order");
    public final in.swiggy.android.tejas.apiServices.f D;
    public final in.swiggy.android.orderdetails.controllerservices.impl.b E;
    public final Order F;
    public final boolean G;
    public final ObservableArrayList H;
    public final ObservableBoolean I;
    public final ObservableArrayList J;
    public final Lazy K;
    public final Lazy L;
    public int M;
    public final Lazy N;
    public in.swiggy.android.tejas.feature.order.refund.c O;
    public dagger.b P;
    public in.swiggy.android.differentialapps.b Q;
    public dagger.a R;
    public u1 S;
    public in.swiggy.android.orderdetails.decx.b T;
    public c U;

    public l(in.swiggy.android.tejas.apiServices.f fVar, in.swiggy.android.orderdetails.controllerservices.impl.b bVar, Order order, boolean z) {
        fVar.getClass();
        bVar.getClass();
        order.getClass();
        this.D = fVar;
        this.E = bVar;
        this.F = order;
        this.G = z;
        this.H = new ObservableArrayList();
        final int i2 = 0;
        this.I = new ObservableBoolean(false);
        this.J = new ObservableArrayList();
        Function0 function0 = new Function0(this) { // from class: in.swiggy.android.orderdetails.viewmodel.account.k
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        l lVar = this.b;
                        if (lVar.Q != null) {
                            return new a0(ThemeType.DEFAULT, new OrderDetailsPagerViewModel$refundStatusViewModel$2$1(0, lVar, l.class, "handleViewRefundStatusClickAction", "handleViewRefundStatusClickAction()V", 0));
                        }
                        Intrinsics.l("differentialAppExperienceProvider");
                        throw null;
                    case 1:
                        l lVar2 = this.b;
                        return new z(lVar2.Y3().getString(in.swiggy.android.dash.l.refund_error_message), new OrderDetailsPagerViewModel$refundStatusErrorViewModel$2$1(0, lVar2, l.class, "handleRetryFetchRefundDetailsClickAction", "handleRetryFetchRefundDetailsClickAction()V", 0));
                    default:
                        return new c0(this.b.f4().m(in.swiggy.android.commonsui.ui.g.dimen_16dp), in.swiggy.android.commonsui.ui.f.blackGrape0);
                }
            }
        };
        Lazy lazy = p.f32020a;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.K = LazyKt.lazy(lazyThreadSafetyMode, function0);
        final int i3 = 1;
        this.L = LazyKt.lazy(lazyThreadSafetyMode, new Function0(this) { // from class: in.swiggy.android.orderdetails.viewmodel.account.k
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        l lVar = this.b;
                        if (lVar.Q != null) {
                            return new a0(ThemeType.DEFAULT, new OrderDetailsPagerViewModel$refundStatusViewModel$2$1(0, lVar, l.class, "handleViewRefundStatusClickAction", "handleViewRefundStatusClickAction()V", 0));
                        }
                        Intrinsics.l("differentialAppExperienceProvider");
                        throw null;
                    case 1:
                        l lVar2 = this.b;
                        return new z(lVar2.Y3().getString(in.swiggy.android.dash.l.refund_error_message), new OrderDetailsPagerViewModel$refundStatusErrorViewModel$2$1(0, lVar2, l.class, "handleRetryFetchRefundDetailsClickAction", "handleRetryFetchRefundDetailsClickAction()V", 0));
                    default:
                        return new c0(this.b.f4().m(in.swiggy.android.commonsui.ui.g.dimen_16dp), in.swiggy.android.commonsui.ui.f.blackGrape0);
                }
            }
        });
        final int i4 = 2;
        this.N = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.orderdetails.viewmodel.account.k
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        l lVar = this.b;
                        if (lVar.Q != null) {
                            return new a0(ThemeType.DEFAULT, new OrderDetailsPagerViewModel$refundStatusViewModel$2$1(0, lVar, l.class, "handleViewRefundStatusClickAction", "handleViewRefundStatusClickAction()V", 0));
                        }
                        Intrinsics.l("differentialAppExperienceProvider");
                        throw null;
                    case 1:
                        l lVar2 = this.b;
                        return new z(lVar2.Y3().getString(in.swiggy.android.dash.l.refund_error_message), new OrderDetailsPagerViewModel$refundStatusErrorViewModel$2$1(0, lVar2, l.class, "handleRetryFetchRefundDetailsClickAction", "handleRetryFetchRefundDetailsClickAction()V", 0));
                    default:
                        return new c0(this.b.f4().m(in.swiggy.android.commonsui.ui.g.dimen_16dp), in.swiggy.android.commonsui.ui.f.blackGrape0);
                }
            }
        });
    }

    public static final void p4(l lVar, in.swiggy.android.orderdetails.decx.b bVar) {
        lVar.b4().d(lVar.b4().f(9999, "order-details", "click-chat-de", lVar.F.mOrderId, "{\"subtype\": \"cta-chat-de\"}"));
        in.swiggy.android.orderdetails.controllerservices.impl.b bVar2 = lVar.E;
        String str = bVar.f61183d;
        bVar2.getClass();
        in.swiggy.android.listingkit.interfaces.k kVar = bVar2.f61176d;
        if (kVar != null) {
            in.swiggy.android.listingkit.interfaces.k.v(kVar, "DEEPLINK", str, null, 4);
        } else {
            Intrinsics.l("clickActionDelegate");
            throw null;
        }
    }

    @Override // in.swiggy.android.base.g
    public final List h4() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new in.swiggy.android.mvvm.c(in.swiggy.android.orderdetails.viewmodel.a.class));
        arrayList.add(new in.swiggy.android.mvvm.c(in.swiggy.android.orderdetails.viewmodel.a.class));
        arrayList.add(new in.swiggy.android.mvvm.c(in.swiggy.android.orderdetails.viewmodel.a.class));
        arrayList.add(new in.swiggy.android.mvvm.c(in.swiggy.android.orderdetails.viewmodel.a.class));
        return arrayList;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        Boolean intermediateTextStriked;
        R3();
        Order order = this.F;
        boolean z = order.mIsRefundInitiated;
        ObservableArrayList observableArrayList = this.H;
        if (z && v.t(a4(), "android_refund_status_enabled", "true")) {
            this.M = observableArrayList.size();
            observableArrayList.add((a0) this.K.getF87262a());
            b4().a(b4().t("order-details", "collapsed-refund-status-view", order.mOrderId, 9999));
        }
        int i2 = 2;
        observableArrayList.add(new in.swiggy.android.orderdetails.viewmodel.g(Y3().getString(in.swiggy.android.orderdetails.i.bill_details), null, 2));
        List<Order> list = order.childOrders;
        int i3 = 0;
        int i4 = 1;
        if (list == null || !(!list.isEmpty())) {
            observableArrayList.add(new in.swiggy.android.orderdetails.viewmodel.f(in.swiggy.android.commonsui.ui.g.dimen_16dp, f4()));
            for (OrderItem orderItem : order.mOrderItems) {
                String str = orderItem.mItemType;
                if (str == null) {
                    observableArrayList.add(new in.swiggy.android.orderdetails.viewmodel.i(orderItem, f4()));
                } else if (!str.equalsIgnoreCase("meal")) {
                    observableArrayList.add(new in.swiggy.android.orderdetails.viewmodel.i(orderItem, f4()));
                }
            }
        } else {
            List<Order> list2 = order.childOrders;
            list2.getClass();
            int i5 = 0;
            for (Object obj : list2) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                Order order2 = (Order) obj;
                observableArrayList.add(new in.swiggy.android.orderdetails.viewmodel.h(f4().d(in.swiggy.android.orderdetails.i.delivery_number, Integer.valueOf(i6)), w.k(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX, order2.mOrderId)));
                observableArrayList.add(new in.swiggy.android.orderdetails.viewmodel.b());
                List<OrderItem> list3 = order2.mOrderItems;
                list3.getClass();
                Iterator<T> it = list3.iterator();
                while (it.hasNext()) {
                    observableArrayList.add(new in.swiggy.android.orderdetails.viewmodel.i((OrderItem) it.next(), f4()));
                }
                i5 = i6;
            }
        }
        observableArrayList.add(new in.swiggy.android.orderdetails.viewmodel.c());
        for (t tVar : order.mRenderingDetailItems) {
            if (Intrinsics.e(tVar.getType(), "display")) {
                String value = tVar.getValue();
                if (value == null) {
                    value = "";
                }
                String value2 = tVar.getValue();
                if (value2 != null) {
                    if (value2.length() <= 0) {
                        value2 = null;
                        break;
                    }
                    int i7 = 0;
                    while (true) {
                        if (i7 >= value2.length()) {
                            value2 = null;
                            break;
                        } else if (value2.charAt(i7) != '.') {
                            break;
                        } else {
                            i7++;
                        }
                    }
                    if (value2 != null) {
                        int i8 = 0;
                        while (true) {
                            if (i8 >= value2.length()) {
                                value = s.r(tVar.getValue());
                                break;
                            }
                            char cCharAt = value2.charAt(i8);
                            if (cCharAt != '.' && !Character.isDigit(cCharAt)) {
                                break;
                            } else {
                                i8++;
                            }
                        }
                    }
                }
                if (tVar.getIsNegative()) {
                    value = "-".concat(value);
                }
                String str2 = value;
                String displayText = tVar.getDisplayText();
                String intermediateText = tVar.getIntermediateText();
                r meta = tVar.getMeta();
                int iQ = com.facebook.appevents.internal.e.Q(meta != null ? meta.getValueTextColor() : null, -12303292);
                r meta2 = tVar.getMeta();
                int iQ2 = com.facebook.appevents.internal.e.Q(meta2 != null ? meta2.getIntermediateTextColor() : null, -12303292);
                r meta3 = tVar.getMeta();
                observableArrayList.add(new in.swiggy.android.orderdetails.viewmodel.j(iQ, iQ2, displayText, intermediateText, str2, (meta3 == null || (intermediateTextStriked = meta3.getIntermediateTextStriked()) == null) ? false : intermediateTextStriked.booleanValue()));
            } else if (Intrinsics.e(tVar.getType(), t.TYPE_SEPARATOR) && Intrinsics.e(tVar.getKey(), t.TYPE_SEPARATOR_KEY)) {
                in.swiggy.android.mvvm.services.k kVarF4 = f4();
                in.swiggy.android.orderdetails.viewmodel.e eVar = new in.swiggy.android.orderdetails.viewmodel.e();
                eVar.b = tVar;
                eVar.f61217c = kVarF4;
                observableArrayList.add(eVar);
            } else if (Intrinsics.e(tVar.getType(), t.TYPE_SEPARATOR)) {
                observableArrayList.add(new in.swiggy.android.orderdetails.viewmodel.b());
                observableArrayList.add(new in.swiggy.android.orderdetails.viewmodel.f(in.swiggy.android.commonsui.ui.g.dimen_8dp, f4()));
            } else if (Intrinsics.e(tVar.getType(), t.TYPE_SUMMARY)) {
                observableArrayList.add(new in.swiggy.android.orderdetails.viewmodel.l(tVar, V3()));
            } else if (Intrinsics.e(tVar.getType(), t.TYPE_BLOCK)) {
                observableArrayList.add(new in.swiggy.android.orderdetails.viewmodel.g(null, tVar, 1));
            }
        }
        List<Order> list4 = order.childOrders;
        if (list4 == null || list4.isEmpty()) {
            String str3 = order.mOrderId;
            str3.getClass();
            if (!StringsKt.T(str3) && v.t(a4(), "android_order_details_decx_chat_card_enabled", "true")) {
                in.swiggy.android.orderdetails.decx.b bVar = this.T;
                if (bVar != null) {
                    q4(bVar);
                }
                u1 u1Var = this.S;
                if (u1Var != null) {
                    u1Var.e(null);
                }
                this.S = n.w(ViewModelKt.getViewModelScope(this), null, null, new OrderDetailsPagerViewModel$initDecxChatEntry$2(this, null), 3);
            }
        }
        List<Order> list5 = order.childOrders;
        if (list5 != null && list5.isEmpty()) {
            o4(true);
            String str4 = order.mOrderId;
            in.swiggy.android.tejas.oldapi.c cVar = new in.swiggy.android.tejas.oldapi.c(new h(this, i2), new h(this, i3));
            h hVar = new h(this, i4);
            b bVar2 = new b(this, 2);
            in.swiggy.android.tejas.apiServices.f fVar = this.D;
            io.reactivex.d<in.swiggy.android.tejas.oldapi.network.responses.n<in.swiggy.android.tejas.oldapi.models.help.k>> dVarB = fVar.k() ? fVar.f().b(str4) : null;
            if (!fVar.k()) {
                dVarB = fVar.f().b(str4).p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a());
            }
            io.reactivex.d dVarJ = fVar.j(dVarB);
            in.swiggy.android.networkutils.e eVarI = fVar.i(cVar, hVar, bVar2);
            dVarJ.a(eVarI);
            fVar.b().b(eVarI);
        }
        if (this.G) {
            ((z) this.L.getF87262a()).f40932c.f(false);
            r4();
        }
    }

    @Override // in.swiggy.android.base.g
    public final void j4() {
        super.j4();
        ObservableArrayList observableArrayList = this.J;
        observableArrayList.clear();
        if (!this.A && this.x != null) {
            this.A = true;
        }
        observableArrayList.addAll(this.x);
    }

    @Override // in.swiggy.android.base.g
    public final void k4() {
        this.J.clear();
    }

    @Override // in.swiggy.android.base.g
    public final void n4() {
        b4().h("order-details");
    }

    public final void q4(in.swiggy.android.orderdetails.decx.b bVar) {
        this.H.add(new in.swiggy.android.orderdetails.viewmodel.d(bVar, new OrderDetailsPagerViewModel$addDecxChatEntry$entryViewModel$1(1, this, l.class, "onDecxChatEntryClick", "onDecxChatEntryClick(Lin/swiggy/android/orderdetails/decx/DecxChatEntry;)V", 0)));
        b4().a(b4().t("order-details", "impression-view-chatwithde-history", this.F.mOrderId, 9999));
    }

    public final void r4() {
        String str = this.F.mOrderId;
        str.getClass();
        in.swiggy.android.dash.orderdetails.refund.b bVar = new in.swiggy.android.dash.orderdetails.refund.b(f4(), W3(), this.E, (c0) this.N.getF87262a(), b4(), a4());
        in.swiggy.android.tejas.feature.order.refund.c cVar = this.O;
        if (cVar == null) {
            Intrinsics.l("refundDetailsManager");
            throw null;
        }
        new io.reactivex.internal.operators.single.b(new io.reactivex.internal.operators.single.d(cVar.b(str).e(io.reactivex.schedulers.f.f86927c), io.reactivex.android.schedulers.b.a(), 0), new i(0, new j(bVar, 2)), 0).c(new ConsumerSingleObserver(new i(1, new j(this, 0)), new i(2, new j(this, 1))));
    }
}
