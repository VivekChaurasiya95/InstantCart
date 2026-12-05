package in.swiggy.android.accounts.viewmodel;

import android.text.Spanned;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.swiggy.gandalf.widgets.v2.OrderStatus;
import com.swiggy.gandalf.widgets.v2.PastOrderCTAEnum;
import in.swiggy.android.analytics_sdk.data.RefundsState;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dovoucher.models.VoucherItemKt;
import in.swiggy.android.tejas.feature.edm.model.EdmRatingType;
import in.swiggy.android.tejas.feature.orderdetails.DashOrderItemDetails;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import in.swiggy.android.tejas.oldapi.models.order.OrderItem;
import in.swiggy.dls.componentkit.orderitemcard.models.CardActionButtonType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class i0 extends in.swiggy.android.base.h {
    public final double A;
    public final BusinessLine A0;
    public String A1;
    public final Spanned B;
    public final long C;
    public final String C0;
    public Integer C1;
    public final boolean D;
    public final boolean E;
    public final boolean F;
    public final in.swiggy.android.tejas.oldapi.models.order.p G;
    public final int H;
    public final double I;
    public final dagger.b J;
    public final boolean K;
    public final String L;
    public final boolean M;
    public final Boolean N;
    public final Double O;
    public final Function0 P;
    public final Function0 Q;
    public final Function2 R;
    public final kotlin.jvm.functions.c S;
    public final Function0 T;
    public boolean T1;
    public final String U;
    public in.swiggy.android.tejas.feature.order.history.model.b.C0118b U1;
    public final int V;
    public final in.swiggy.android.tejas.feature.order.history.model.f W;
    public final l0 X;
    public final Double Y;
    public final Boolean Z;
    public final List c0;
    public final List c1;
    public final Function1 e1;
    public final in.swiggy.android.tejas.oldapi.models.order.f g1;
    public final Function0 p0;
    public String p1;
    public final String v;
    public final String w;
    public final String x;
    public String x1;
    public final String y;
    public String y1;
    public final String z;

    public i0(String str, String str2, String str3, String str4, String str5, double d2, Spanned spanned, long j2, boolean z, boolean z2, boolean z3, in.swiggy.android.tejas.oldapi.models.order.p pVar, int i2, double d3, dagger.b bVar, boolean z4, String str6, boolean z5, Boolean bool, Double d4, Function0 function0, Function0 function1, Function2 function2, kotlin.jvm.functions.c cVar, Function0 function3, String str7, int i3, in.swiggy.android.tejas.feature.order.history.model.f fVar, l0 l0Var, Double d5, Boolean bool2, List list, Function0 function4, BusinessLine businessLine, String str8, ArrayList arrayList, coil3.disk.a aVar, in.swiggy.android.tejas.oldapi.models.order.f fVar2, int i4, int i5) {
        String str9 = (i4 & 2) != 0 ? null : str2;
        boolean z6 = (i4 & 131072) != 0 ? false : z5;
        Boolean bool3 = (i4 & 262144) != 0 ? Boolean.FALSE : bool;
        Double dValueOf = (i4 & 524288) != 0 ? Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) : d4;
        kotlin.jvm.functions.c bVar2 = (i4 & 8388608) != 0 ? new androidx.compose.foundation.contextmenu.b(13) : cVar;
        String str10 = (i4 & 33554432) != 0 ? null : str7;
        int i6 = (i4 & 67108864) == 0 ? i3 : 0;
        in.swiggy.android.tejas.feature.order.history.model.f fVar3 = (i4 & 134217728) != 0 ? null : fVar;
        l0 l0Var2 = (i4 & 268435456) != 0 ? null : l0Var;
        Double d6 = (i4 & 536870912) != 0 ? null : d5;
        Boolean bool4 = (i4 & 1073741824) != 0 ? Boolean.FALSE : bool2;
        List list2 = (i4 & Integer.MIN_VALUE) != 0 ? EmptyList.f87280a : list;
        Function0 oVar = (i5 & 1) != 0 ? new in.swiggy.android.accounts.servicelines.o(8) : function4;
        BusinessLine businessLine2 = (i5 & 2) != 0 ? null : businessLine;
        String str11 = (i5 & 4) != 0 ? null : str8;
        List list3 = (i5 & 8) != 0 ? EmptyList.f87280a : arrayList;
        Function1 eVar = (i5 & 16) != 0 ? new in.swiggy.android.accounts.components.ui.header.e(25) : aVar;
        in.swiggy.android.tejas.oldapi.models.order.f fVar4 = (i5 & 32) != 0 ? null : fVar2;
        bVar.getClass();
        list2.getClass();
        list3.getClass();
        this.v = str;
        this.w = str9;
        this.x = str3;
        this.y = str4;
        this.z = str5;
        this.A = d2;
        this.B = spanned;
        this.C = j2;
        this.D = z;
        this.E = z2;
        this.F = z3;
        this.G = pVar;
        this.H = i2;
        this.I = d3;
        this.J = bVar;
        this.K = z4;
        this.L = str6;
        this.M = z6;
        this.N = bool3;
        this.O = dValueOf;
        this.P = function0;
        this.Q = function1;
        this.R = function2;
        this.S = bVar2;
        this.T = function3;
        this.U = str10;
        this.V = i6;
        this.W = fVar3;
        this.X = l0Var2;
        this.Y = d6;
        this.Z = bool4;
        this.c0 = list2;
        this.p0 = oVar;
        this.A0 = businessLine2;
        this.C0 = str11;
        this.c1 = list3;
        this.e1 = eVar;
        this.g1 = fVar4;
    }

    public static final void h4(i0 i0Var) {
        Function0 function0;
        l0 l0Var = i0Var.X;
        if (l0Var != null && (function0 = l0Var.A) != null) {
            function0.invoke();
        }
        if (l0Var != null) {
            l0Var.h4(true);
        }
    }

    public static TextColor l4(Integer num) {
        int i2 = in.swiggy.android.accounts.d.ic_check_filled;
        if (num != null && num.intValue() == i2) {
            return TextColor.COLOR_POSITIVE;
        }
        int i3 = in.swiggy.android.accounts.d.ic_clear_filled;
        if (num != null && num.intValue() == i3) {
            return TextColor.COLOR_NEGATIVE;
        }
        int i4 = in.swiggy.android.accounts.d.ic_refund_processing;
        if (num != null && num.intValue() == i4) {
            return TextColor.COLOR_HIGHLIGHT;
        }
        return (num != null && num.intValue() == in.swiggy.android.accounts.d.ic_refunded) ? TextColor.COLOR_BLUE_YONDER_700 : TextColor.TEXT_COLOR_HIGH_EMPHASIS;
    }

    public static void p4(i0 i0Var, String str, boolean z) {
        str.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("orderId", str);
        in.swiggy.android.analytics.gtm.c cVarF = i0Var.b4().f(9999, CLConstants.LABEL_ACCOUNT, z ? "click-edit-rate-order" : "click-rate-order", "-", JSONObjectInstrumentation.toString(jSONObject));
        cVarF.getClass();
        i0Var.b4().d(cVarF);
        i0Var.e1.invoke(str);
    }

    public static void t4(i0 i0Var, String str) {
        str.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("orderId", str);
        i0Var.b4().a(i0Var.b4().f(9999, CLConstants.LABEL_ACCOUNT, "impression-rate-order", "-", JSONObjectInstrumentation.toString(jSONObject)));
    }

    public final boolean i4() {
        in.swiggy.android.tejas.oldapi.models.order.o deliveryRating;
        in.swiggy.android.tejas.oldapi.models.order.p pVar = this.G;
        String rating = (pVar == null || (deliveryRating = pVar.getDeliveryRating()) == null) ? null : deliveryRating.getRating();
        in.swiggy.android.tejas.feature.order.history.model.f fVar = this.W;
        if (fVar == null) {
            return rating != null && Integer.parseInt(rating) == 0;
        }
        if (fVar != null) {
            return fVar.e();
        }
        return rating != null && Integer.parseInt(rating) == 0;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        l0 l0Var = this.X;
        String str = this.L;
        if (str != null && (!Intrinsics.e(this.p1, VoucherItemKt.DINEOUT) || !Intrinsics.e(this.y1, "Prebook-Prepaid"))) {
            if ((l0Var != null ? l0Var.v : null) == RefundsState.COMPLETED) {
                this.T1 = true;
                this.A1 = Y3().getString(in.swiggy.android.accounts.h.refunded);
                this.C1 = Integer.valueOf(in.swiggy.android.accounts.d.ic_refunded);
            } else if ((l0Var != null ? l0Var.v : null) == RefundsState.PROCESSING) {
                this.T1 = true;
                this.A1 = Y3().getString(in.swiggy.android.accounts.h.process_refund);
                this.C1 = Integer.valueOf(in.swiggy.android.accounts.d.ic_refund_processing);
            } else if (str.equalsIgnoreCase(Order.ORDER_STATUS_DELIVERED)) {
                this.T1 = true;
                this.A1 = Y3().getString(in.swiggy.android.accounts.h.delivered_text);
                this.C1 = Integer.valueOf(in.swiggy.android.accounts.d.ic_check_filled);
            } else if (str.equalsIgnoreCase("cancelled")) {
                this.T1 = true;
                this.A1 = (Intrinsics.e(this.p1, "GIRF_PAYMENT") && Intrinsics.e(this.y1, "Prebook-Prepaid")) ? Y3().getString(in.swiggy.android.accounts.h.deal_cancelled) : Y3().getString(in.swiggy.android.accounts.h.cancelled_text);
                this.C1 = Integer.valueOf(in.swiggy.android.accounts.d.ic_clear_filled);
            } else if (str.equalsIgnoreCase("SCHEDULED")) {
                this.T1 = true;
                this.A1 = Y3().getString(in.swiggy.android.accounts.h.scheduled_text);
                this.C1 = Integer.valueOf(in.swiggy.android.accounts.d.ic_scheduled);
            } else if (str.equalsIgnoreCase("completed") && Intrinsics.e(this.z, "BOOKING_STATUS_RESERVED")) {
                this.T1 = true;
                this.A1 = n4();
                this.C1 = Integer.valueOf(in.swiggy.android.accounts.d.ic_refund_processing);
            } else if (str.equalsIgnoreCase("completed") || str.equalsIgnoreCase("CONFIRMED")) {
                this.T1 = true;
                this.A1 = n4();
                this.C1 = Integer.valueOf(in.swiggy.android.accounts.d.ic_check_filled);
            } else if (str.equalsIgnoreCase("failed")) {
                this.T1 = true;
                String strB = in.swiggy.android.tejas.extensions.a.b(com.swiggy.platform.shared.marketplace.v1.BusinessLine.BUSINESS_LINE_INSTAMART.INSTANCE);
                String str2 = this.C0;
                this.A1 = Intrinsics.e(str2, strB) ? Y3().getString(in.swiggy.android.accounts.h.cancelled_text) : Intrinsics.e(str2, in.swiggy.android.tejas.extensions.a.b(com.swiggy.platform.shared.marketplace.v1.BusinessLine.BUSINESS_LINE_DINEOUT.INSTANCE)) ? Y3().getString(in.swiggy.android.accounts.h.payment_failed_text) : Y3().getString(in.swiggy.android.accounts.h.payment_unsuccessful);
                this.C1 = Integer.valueOf(in.swiggy.android.accounts.d.ic_clear_filled);
            } else if (str.equals(com.facebook.appevents.codeless.i.w(OrderStatus.ORDER_STATUS_DELIVERED.INSTANCE))) {
                this.T1 = true;
                this.A1 = Y3().getString(in.swiggy.android.accounts.h.delivered_text);
                this.C1 = Integer.valueOf(in.swiggy.android.accounts.d.ic_check_filled);
            } else if (str.equals(com.facebook.appevents.codeless.i.w(OrderStatus.ORDER_STATUS_CANCELLED.INSTANCE))) {
                this.T1 = true;
                this.A1 = Y3().getString(in.swiggy.android.accounts.h.cancelled_text);
                this.C1 = Integer.valueOf(in.swiggy.android.accounts.d.ic_clear_filled);
            } else if (str.equals(com.facebook.appevents.codeless.i.w(OrderStatus.ORDER_STATUS_IN_PROGRESS.INSTANCE))) {
                this.T1 = true;
                this.A1 = Y3().getString(in.swiggy.android.accounts.h.scheduled_text);
                this.C1 = Integer.valueOf(in.swiggy.android.accounts.d.ic_scheduled);
            }
        }
        if (l0Var != null) {
            this.J.injectMembers(l0Var);
        }
        in.swiggy.android.tejas.feature.order.history.model.f fVar = this.W;
        if (fVar != null) {
            ArrayList arrayListA = fVar.a();
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(arrayListA, 10));
            Iterator it = arrayListA.iterator();
            while (it.hasNext()) {
                Intrinsics.e(((in.swiggy.android.tejas.feature.order.history.model.a) it.next()).c(), PastOrderCTAEnum.PAST_ORDER_CTA_ENUM_REFUND_DETAILS.INSTANCE);
                arrayList.add(Unit.f87273a);
            }
        }
        List list = this.c0;
        ArrayList<in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.b> arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.b) {
                arrayList2.add(obj);
            }
        }
        for (in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.b bVar : arrayList2) {
            in.swiggy.android.accounts.utils.e.b(bVar, Y3(), l0Var);
            bVar.n(q4());
        }
        ArrayList<in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.c> arrayList3 = new ArrayList();
        for (Object obj2 : list) {
            if (obj2 instanceof in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.c) {
                arrayList3.add(obj2);
            }
        }
        for (in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.c cVar : arrayList3) {
            in.swiggy.android.accounts.utils.e.c(cVar, Y3(), l0Var);
            cVar.i(q4());
        }
    }

    public final boolean j4() {
        in.swiggy.android.tejas.oldapi.models.order.o deliveryRating;
        in.swiggy.android.tejas.oldapi.models.order.p pVar = this.G;
        String rating = (pVar == null || (deliveryRating = pVar.getDeliveryRating()) == null) ? null : deliveryRating.getRating();
        in.swiggy.android.tejas.feature.order.history.model.f fVar = this.W;
        if (fVar == null) {
            return rating != null && Integer.parseInt(rating) > 0;
        }
        if (fVar != null) {
            return fVar.f();
        }
        return rating != null && Integer.parseInt(rating) > 0;
    }

    public final String k4() {
        String str;
        String strD;
        int i2 = this.V;
        if ((i2 == 3 || i2 == 1) && (str = this.U) != null) {
            return "₹".concat(str);
        }
        double d2 = this.A;
        in.swiggy.android.tejas.feature.order.history.model.f fVar = this.W;
        if (fVar != null) {
            return (fVar == null || (strD = fVar.d()) == null) ? in.swiggy.android.dish.dishviewmodels.s.w(d2) : strD;
        }
        if (Intrinsics.e(this.Z, Boolean.TRUE)) {
            return in.swiggy.android.dish.dishviewmodels.s.q(Math.ceil(d2));
        }
        if (kotlin.text.x.q(this.x1, VoucherItemKt.DINEOUT, false)) {
            return in.swiggy.android.dish.dishviewmodels.s.q(Math.floor(d2));
        }
        in.swiggy.android.tejas.oldapi.models.order.f fVar2 = this.g1;
        if (fVar2 == null) {
            return in.swiggy.android.dish.dishviewmodels.s.w(d2);
        }
        String strJ = fVar2.j();
        return strJ == null ? in.swiggy.android.dish.dishviewmodels.s.w(d2) : strJ;
    }

    /* JADX WARN: Code duplicated, block: B:499:0x0d62  */
    /* JADX WARN: Code duplicated, block: B:500:0x0d64  */
    /* JADX WARN: Code duplicated, block: B:512:0x0d8f  */
    /* JADX WARN: Code duplicated, block: B:529:0x0dcd  */
    /* JADX WARN: Code duplicated, block: B:532:0x0dd3  */
    /* JADX WARN: Code duplicated, block: B:533:0x0dd6  */
    /* JADX WARN: Code duplicated, block: B:536:0x0ddc  */
    /* JADX WARN: Code duplicated, block: B:537:0x0ddf  */
    /* JADX WARN: Code duplicated, block: B:540:0x0de7  */
    /* JADX WARN: Code duplicated, block: B:544:0x0df2 A[PHI: r5
  0x0df2: PHI (r5v38 boolean) = (r5v35 boolean), (r5v35 boolean), (r5v39 boolean) binds: [B:556:0x0e12, B:551:0x0e07, B:543:0x0df0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:545:0x0df5 A[PHI: r5
  0x0df5: PHI (r5v36 boolean) = (r5v35 boolean), (r5v35 boolean), (r5v35 boolean), (r5v35 boolean), (r5v39 boolean), (r5v39 boolean) binds: [B:554:0x0e0e, B:556:0x0e12, B:549:0x0e03, B:551:0x0e07, B:541:0x0dec, B:543:0x0df0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:546:0x0df8  */
    /* JADX WARN: Code duplicated, block: B:560:0x0e1c  */
    /* JADX WARN: Code duplicated, block: B:561:0x0e1f  */
    /* JADX WARN: Code duplicated, block: B:563:0x0e23  */
    /* JADX WARN: Code duplicated, block: B:564:0x0e26  */
    /* JADX WARN: Code duplicated, block: B:567:0x0e32  */
    /* JADX WARN: Code duplicated, block: B:571:0x0e47  */
    /* JADX WARN: Code duplicated, block: B:573:0x0e4f  */
    /* JADX WARN: Code duplicated, block: B:574:0x0e54  */
    /* JADX WARN: Code duplicated, block: B:576:0x0e58  */
    /* JADX WARN: Code duplicated, block: B:579:0x0e61  */
    /* JADX WARN: Code duplicated, block: B:581:0x0e65  */
    /* JADX WARN: Code duplicated, block: B:582:0x0e68  */
    /* JADX WARN: Code duplicated, block: B:589:0x0e80  */
    /* JADX WARN: Code duplicated, block: B:593:0x0e89  */
    /* JADX WARN: Code duplicated, block: B:594:0x0e8c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v24, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v44 */
    /* JADX WARN: Type inference failed for: r13v45 */
    /* JADX WARN: Type inference failed for: r13v46 */
    /* JADX WARN: Type inference failed for: r13v47 */
    /* JADX WARN: Type inference failed for: r37v10 */
    /* JADX WARN: Type inference failed for: r37v16 */
    /* JADX WARN: Type inference failed for: r37v24, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r37v25 */
    /* JADX WARN: Type inference failed for: r37v26 */
    /* JADX WARN: Type inference failed for: r37v30 */
    /* JADX WARN: Type inference failed for: r39v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r39v4 */
    /* JADX WARN: Type inference failed for: r39v5, types: [in.swiggy.android.dls.icon.compose.b] */
    /* JADX WARN: Type inference failed for: r39v6 */
    /* JADX WARN: Type inference failed for: r4v10, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v17 */
    public final in.swiggy.dls.componentkit.orderitemcard.models.k m4() throws Throwable {
        Integer num;
        ArrayList arrayList;
        List list;
        Spanned spanned;
        l0 l0Var;
        Throwable th;
        String str;
        List<DashOrderItemDetails> list2;
        String str2;
        in.swiggy.dls.componentkit.orderitemcard.models.h hVar;
        in.swiggy.dls.componentkit.orderitemcard.models.h hVar2;
        String name;
        List orderItems;
        ?? arrayList2;
        List orderItems2;
        List listC;
        List list3;
        ArrayList arrayList3;
        boolean z;
        String str3;
        ArrayList arrayList4;
        Boolean bool;
        String str4;
        boolean z2;
        List listC2;
        ?? r37;
        String string;
        String string2;
        Float fG;
        in.swiggy.android.tejas.oldapi.models.order.o deliveryRating;
        Float fG2;
        in.swiggy.android.tejas.oldapi.models.order.o restaurantRating;
        Float fG3;
        in.swiggy.android.tejas.oldapi.models.order.o deliveryRating2;
        Float fG4;
        in.swiggy.android.tejas.oldapi.models.order.o restaurantRating2;
        ?? C;
        ?? r38;
        String str5;
        in.swiggy.android.tejas.feature.order.history.model.h hVarC;
        in.swiggy.android.tejas.feature.order.history.model.h hVarD;
        in.swiggy.android.tejas.feature.order.history.model.h hVarC2;
        in.swiggy.android.tejas.feature.order.history.model.h hVarD2;
        Function1 eVar;
        in.swiggy.android.tejas.feature.order.history.model.h hVarC3;
        in.swiggy.android.tejas.feature.order.history.model.h hVarD3;
        Function1 eVar2;
        ArrayList arrayList5;
        boolean z3;
        boolean z4;
        ArrayList arrayList6;
        String str6;
        ArrayList arrayList7;
        String str7;
        Boolean bool2;
        String str8;
        String str9;
        in.swiggy.dls.componentkit.orderitemcard.models.f fVar;
        in.swiggy.android.tejas.feature.order.history.model.h hVarC4;
        in.swiggy.android.tejas.feature.order.history.model.h hVarD4;
        Function1 eVar3;
        Function1 eVar4;
        boolean z5;
        boolean z6;
        BusinessLine businessLine;
        String str10;
        String strB;
        String str11;
        String str12;
        String str13;
        String str14;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        Integer num2;
        boolean z11;
        String str15;
        boolean z12;
        String strU4;
        boolean zE;
        DashOrderItemDetails dashOrderItemDetails;
        Integer guestCount;
        String str16;
        String str17;
        in.swiggy.android.tejas.feature.order.history.model.d dVar;
        in.swiggy.android.tejas.feature.order.history.model.c button;
        String text;
        int i2;
        in.swiggy.android.tejas.feature.order.history.model.d dVar2;
        in.swiggy.android.tejas.feature.order.history.model.c button2;
        String text2;
        List list4;
        String str18;
        String strA;
        String imageId;
        Integer num3 = 1;
        List list5 = this.c0;
        ArrayList arrayList8 = new ArrayList();
        for (Object obj : list5) {
            if (obj instanceof in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.a) {
                arrayList8.add(obj);
            }
        }
        ArrayList<in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.b> arrayList9 = new ArrayList();
        for (Object obj2 : list5) {
            if (obj2 instanceof in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.b) {
                arrayList9.add(obj2);
            }
        }
        ArrayList<in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.c> arrayList10 = new ArrayList();
        for (Object obj3 : list5) {
            if (obj3 instanceof in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.c) {
                arrayList10.add(obj3);
            }
        }
        List list6 = this.c1;
        List list7 = list6;
        ArrayList arrayList11 = new ArrayList(kotlin.collections.b0.q(list7, 10));
        Iterator it = list7.iterator();
        while (true) {
            String strH = null;
            if (!it.hasNext()) {
                break;
            }
            String name2 = ((DashOrderItemDetails) it.next()).getName();
            if (name2 != null) {
                strH = in.swiggy.android.discovery.b.H(name2);
            }
            arrayList11.add(strH);
        }
        boolean zIsEmpty = arrayList11.isEmpty();
        boolean zIsEmpty2 = arrayList8.isEmpty();
        String str19 = "EVENTS";
        String str20 = "GIRF_PAYMENT";
        Spanned spanned2 = this.B;
        l0 l0Var2 = this.X;
        BusinessLine businessLine2 = this.A0;
        if (zIsEmpty2) {
            num = num3;
            arrayList = arrayList8;
            list = list6;
            spanned = spanned2;
            if (arrayList10.isEmpty()) {
                Spanned spanned3 = spanned;
                l0Var = l0Var2;
                th = null;
                if (!arrayList9.isEmpty()) {
                    ArrayList arrayList12 = new ArrayList(kotlin.collections.b0.q(arrayList9, 10));
                    for (in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.b bVar : arrayList9) {
                        arrayList12.add(new in.swiggy.dls.componentkit.orderitemcard.models.h(bVar.i(), null, bVar.h(), bVar.g(), bVar.f(), l4(bVar.f()), 2));
                    }
                    spanned = spanned3;
                    str = "GIRF_PAYMENT";
                    arrayList3 = arrayList12;
                } else if (spanned3 != null) {
                    in.swiggy.android.tejas.feature.order.history.model.b.C0118b c0118b = this.U1;
                    if (c0118b == null || (orderItems = c0118b.getOrderItems()) == null || !(!orderItems.isEmpty())) {
                        if (businessLine2 == BusinessLine.Dineout) {
                            if (zIsEmpty) {
                                String str21 = this.A1;
                                Integer num4 = this.C1;
                                hVar2 = new in.swiggy.dls.componentkit.orderitemcard.models.h("", null, "", str21, num4, l4(num4), 2);
                            } else {
                                String str22 = "GIRF_PAYMENT";
                                boolean zE2 = Intrinsics.e(this.p1, str22);
                                str2 = "EVENTS";
                                boolean zE3 = Intrinsics.e(this.y1, str2);
                                if (zE2 && zE3) {
                                    String str23 = this.A1;
                                    Integer num5 = this.C1;
                                    TextColor textColorL4 = l4(num5);
                                    list2 = list7;
                                    ArrayList arrayList13 = new ArrayList(kotlin.collections.b0.q(list2, 10));
                                    for (DashOrderItemDetails dashOrderItemDetails2 : list2) {
                                        String name3 = dashOrderItemDetails2.getName();
                                        String str24 = str23;
                                        arrayList13.add(new in.swiggy.dls.componentkit.orderitemcard.models.l(name3 == null ? "" : name3, dashOrderItemDetails2.getCount(), null));
                                        str22 = str22;
                                        spanned3 = spanned3;
                                        str23 = str24;
                                    }
                                    spanned = spanned3;
                                    str = str22;
                                    hVar = new in.swiggy.dls.componentkit.orderitemcard.models.h("", arrayList13, null, str23, num5, textColorL4, 4);
                                    businessLine2 = businessLine2;
                                } else {
                                    spanned = spanned3;
                                    str = str22;
                                    list2 = list7;
                                    if (Intrinsics.e(this.y1, "Prebook-Prepaid") && Intrinsics.e(this.p1, VoucherItemKt.DINEOUT)) {
                                        String str25 = this.A1;
                                        Integer num6 = this.C1;
                                        TextColor textColorL5 = l4(num6);
                                        ArrayList arrayList14 = new ArrayList(kotlin.collections.b0.q(list2, 10));
                                        for (DashOrderItemDetails dashOrderItemDetails3 : list2) {
                                            String name4 = dashOrderItemDetails3.getName();
                                            if (name4 == null) {
                                                name4 = "";
                                            }
                                            arrayList14.add(new in.swiggy.dls.componentkit.orderitemcard.models.l(name4, dashOrderItemDetails3.getCount(), null));
                                            businessLine2 = businessLine2;
                                            str25 = str25;
                                        }
                                        businessLine2 = businessLine2;
                                        hVar = new in.swiggy.dls.componentkit.orderitemcard.models.h("", arrayList14, null, str25, num6, textColorL5, 4);
                                    } else {
                                        businessLine2 = businessLine2;
                                        String str26 = this.A1;
                                        Integer num7 = this.C1;
                                        TextColor textColorL6 = l4(num7);
                                        DashOrderItemDetails dashOrderItemDetails4 = (DashOrderItemDetails) CollectionsKt.firstOrNull(list);
                                        hVar2 = new in.swiggy.dls.componentkit.orderitemcard.models.h("", null, (dashOrderItemDetails4 == null || (name = dashOrderItemDetails4.getName()) == null) ? "" : name, str26, num7, textColorL6, 2);
                                    }
                                }
                            }
                            listC = kotlin.collections.z.c(hVar2);
                        } else {
                            businessLine2 = businessLine2;
                            spanned = spanned3;
                            str = "GIRF_PAYMENT";
                            list2 = list7;
                            str2 = "EVENTS";
                            String string3 = spanned.toString();
                            String str27 = this.A1;
                            Integer num8 = this.C1;
                            hVar = new in.swiggy.dls.componentkit.orderitemcard.models.h("", null, string3, str27, num8, l4(num8), 2);
                        }
                        hVar2 = hVar;
                        listC = kotlin.collections.z.c(hVar2);
                    } else {
                        in.swiggy.android.tejas.feature.order.history.model.b.C0118b c0118b2 = this.U1;
                        if (c0118b2 == null || (orderItems2 = c0118b2.getOrderItems()) == null) {
                            arrayList2 = EmptyList.f87280a;
                        } else {
                            List<OrderItem> list8 = orderItems2;
                            arrayList2 = new ArrayList(kotlin.collections.b0.q(list8, 10));
                            for (OrderItem orderItem : list8) {
                                String str28 = orderItem.mMenuItemName;
                                str28.getClass();
                                arrayList2.add(new in.swiggy.dls.componentkit.orderitemcard.models.l(str28, orderItem.mQuantity, null));
                            }
                        }
                        ?? r39 = arrayList2;
                        String str29 = this.A1;
                        Integer num9 = this.C1;
                        hVar2 = new in.swiggy.dls.componentkit.orderitemcard.models.h("", r39, null, str29, num9, l4(num9), 4);
                    }
                    businessLine2 = businessLine2;
                    spanned = spanned3;
                    str = "GIRF_PAYMENT";
                    list2 = list7;
                    str2 = "EVENTS";
                    listC = kotlin.collections.z.c(hVar2);
                } else {
                    businessLine2 = businessLine2;
                    spanned = spanned3;
                    str = "GIRF_PAYMENT";
                    list2 = list7;
                    str2 = "EVENTS";
                    listC = EmptyList.f87280a;
                }
                list3 = listC;
            } else {
                ArrayList arrayList15 = new ArrayList(kotlin.collections.b0.q(arrayList10, 10));
                for (in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.c cVar : arrayList10) {
                    String strE = cVar.e();
                    String strD = cVar.d();
                    Object obj4 = null;
                    Integer numC = cVar.c();
                    TextColor textColorL7 = l4(cVar.c());
                    EmptyList emptyList = EmptyList.f87280a;
                    strE.getClass();
                    emptyList.getClass();
                    textColorL7.getClass();
                    List<in.swiggy.android.tejas.oldapi.models.order.e> listA = cVar.a();
                    ArrayList arrayList16 = new ArrayList(kotlin.collections.b0.q(listA, 10));
                    for (in.swiggy.android.tejas.oldapi.models.order.e eVar5 : listA) {
                        arrayList16.add(new in.swiggy.dls.componentkit.orderitemcard.models.l(eVar5.b(), eVar5.a(), null));
                        obj4 = null;
                        str20 = str20;
                    }
                    arrayList15.add(new in.swiggy.dls.componentkit.orderitemcard.models.h(strE, arrayList16, null, strD, numC, textColorL7));
                    spanned = spanned;
                }
                l0Var = l0Var2;
                th = null;
                str = str20;
                arrayList3 = arrayList15;
            }
            list2 = list7;
            str2 = "EVENTS";
            listC = arrayList3;
            list3 = listC;
        } else {
            ArrayList arrayList17 = new ArrayList(kotlin.collections.b0.q(arrayList8, 10));
            Iterator it2 = arrayList8.iterator();
            while (it2.hasNext()) {
                in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.a aVar = (in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.a) it2.next();
                Pair pairA = in.swiggy.android.accounts.utils.e.a(aVar, l0Var2);
                String title = aVar.getTitle();
                List items = aVar.getItems();
                List list9 = list6;
                Iterator it3 = it2;
                Spanned spanned4 = spanned2;
                ArrayList arrayList18 = new ArrayList(kotlin.collections.b0.q(items, 10));
                Iterator it4 = items.iterator();
                while (it4.hasNext()) {
                    in.swiggy.android.tejas.oldapi.network.responses.orderhistory.g gVar = (in.swiggy.android.tejas.oldapi.network.responses.orderhistory.g) it4.next();
                    Iterator it5 = it4;
                    String name5 = gVar.getName();
                    Integer num10 = num3;
                    ArrayList arrayList19 = arrayList8;
                    double quantity = gVar.getQuantity();
                    in.swiggy.android.tejas.oldapi.network.responses.orderhistory.b itemComms = gVar.getItemComms();
                    String text3 = itemComms != null ? itemComms.getText() : null;
                    in.swiggy.android.tejas.oldapi.network.responses.orderhistory.b itemComms2 = gVar.getItemComms();
                    if (itemComms2 == null || (imageId = itemComms2.getImageId()) == null) {
                        list4 = list7;
                        str18 = str19;
                    } else {
                        list4 = list7;
                        str18 = str19;
                        if (com.google.android.play.core.appupdate.b.v0(imageId)) {
                            in.swiggy.android.commons.utils.contextservice.c cVarV3 = V3();
                            in.swiggy.android.tejas.oldapi.network.responses.orderhistory.b itemComms3 = gVar.getItemComms();
                            strA = ((in.swiggy.android.commons.utils.contextservice.b) cVarV3).A(((in.swiggy.android.commons.utils.contextservice.b) cVarV3).r(), itemComms3 != null ? itemComms3.getImageId() : null);
                        }
                        arrayList18.add(new in.swiggy.dls.componentkit.orderitemcard.models.l(name5, quantity, new in.swiggy.dls.componentkit.orderitemcard.models.i(text3, strA)));
                        it4 = it5;
                        num3 = num10;
                        arrayList8 = arrayList19;
                        l0Var2 = l0Var2;
                        list7 = list4;
                        str19 = str18;
                    }
                    strA = null;
                    arrayList18.add(new in.swiggy.dls.componentkit.orderitemcard.models.l(name5, quantity, new in.swiggy.dls.componentkit.orderitemcard.models.i(text3, strA)));
                    it4 = it5;
                    num3 = num10;
                    arrayList8 = arrayList19;
                    l0Var2 = l0Var2;
                    list7 = list4;
                    str19 = str18;
                }
                List list10 = list7;
                String str30 = str19;
                Integer num11 = num3;
                ArrayList arrayList20 = arrayList8;
                l0 l0Var3 = l0Var2;
                arrayList17.add(new in.swiggy.dls.componentkit.orderitemcard.models.h(title, arrayList18, null, pairA != null ? f4().getString(((Number) pairA.f87263a).intValue()) : null, pairA != null ? (Integer) pairA.b : null, l4(this.C1), 4));
                it2 = it3;
                spanned2 = spanned4;
                list6 = list9;
                num3 = num11;
                arrayList8 = arrayList20;
                l0Var2 = l0Var3;
                list7 = list10;
                str19 = str30;
            }
            num = num3;
            arrayList = arrayList8;
            list = list6;
            list2 = list7;
            list3 = arrayList17;
            str = "GIRF_PAYMENT";
            spanned = spanned2;
            l0Var = l0Var2;
            th = null;
            businessLine2 = businessLine2;
            str2 = str19;
        }
        ArrayList arrayList21 = new ArrayList();
        Iterator it6 = list2.iterator();
        while (it6.hasNext()) {
            String name6 = ((DashOrderItemDetails) it6.next()).getName();
            String strH2 = name6 != null ? in.swiggy.android.discovery.b.H(name6) : null;
            if (strH2 != null) {
                arrayList21.add(strH2);
            }
        }
        boolean zIsEmpty3 = arrayList21.isEmpty();
        Boolean bool3 = Boolean.TRUE;
        Boolean bool4 = this.N;
        boolean z13 = Intrinsics.e(bool4, bool3) && u4() != null;
        boolean zIsEmpty4 = arrayList.isEmpty();
        boolean z14 = this.M;
        if (zIsEmpty4) {
            String str31 = str;
            zIsEmpty3 = zIsEmpty3;
            String str32 = str31;
            z = z14;
            z13 = z13;
            businessLine2 = businessLine2;
            String str33 = str2;
            boolean zIsEmpty5 = arrayList9.isEmpty();
            boolean z15 = this.F;
            boolean z16 = this.D;
            String str34 = "cancelled";
            String str35 = Order.ORDER_STATUS_DELIVERED;
            in.swiggy.dls.componentkit.orderitemcard.models.f fVar2 = in.swiggy.dls.componentkit.orderitemcard.models.f.f81375a;
            float fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if (zIsEmpty5) {
                Throwable th2 = th;
                str3 = str32;
                arrayList4 = arrayList9;
                bool = bool4;
                str4 = str33;
                if (arrayList10.isEmpty()) {
                    if (businessLine2 == BusinessLine.Dineout && z) {
                        C = kotlin.collections.z.c(kotlin.collections.z.c(new in.swiggy.dls.componentkit.orderitemcard.models.b(f4().getString(in.swiggy.android.composer.d.view_help_and_support_no_caps), null, false, CardActionButtonType.SECONDARY, true, this.T, null, 142)));
                    } else {
                        if (spanned != null) {
                            ArrayList arrayList22 = new ArrayList();
                            if (z15 && !q4()) {
                                String str36 = this.L;
                                if (!kotlin.text.x.q(str36, "cancelled", true)) {
                                    boolean z17 = kotlin.text.x.q(str36, Order.ORDER_STATUS_DELIVERED, true) && !q4();
                                    if (i4() && r4()) {
                                        arrayList22.add(new in.swiggy.dls.componentkit.orderitemcard.models.e(f4().getString(in.swiggy.android.accounts.h.food_rated_order_lable), z17 ? new in.swiggy.android.accounts.fragment.b(this, 4) : new in.swiggy.android.accounts.components.ui.header.e(26)));
                                        arrayList22.add(fVar2);
                                        arrayList22.add(new in.swiggy.dls.componentkit.orderitemcard.models.e(f4().getString(in.swiggy.android.accounts.h.delivery_rating), z17 ? new in.swiggy.android.accounts.fragment.b(this, 5) : new in.swiggy.android.accounts.components.ui.header.e(18)));
                                    } else {
                                        boolean zI4 = i4();
                                        in.swiggy.android.tejas.oldapi.models.order.p pVar = this.G;
                                        if (zI4 && s4()) {
                                            String string4 = f4().getString(in.swiggy.android.accounts.h.food_rated_order_lable);
                                            ?? rating = (pVar == null || (restaurantRating2 = pVar.getRestaurantRating()) == null) ? th2 : restaurantRating2.getRating();
                                            if (rating != 0 && (fG4 = kotlin.text.w.g(rating)) != null) {
                                                fFloatValue = fG4.floatValue();
                                            }
                                            arrayList22.add(new in.swiggy.dls.componentkit.orderitemcard.models.c(string4, fFloatValue));
                                            arrayList22.add(fVar2);
                                            arrayList22.add(new in.swiggy.dls.componentkit.orderitemcard.models.e(f4().getString(in.swiggy.android.accounts.h.delivery_rating), z17 ? new in.swiggy.android.accounts.fragment.b(this, 2) : new in.swiggy.android.accounts.components.ui.header.e(19)));
                                        } else if (j4() && r4()) {
                                            arrayList22.add(new in.swiggy.dls.componentkit.orderitemcard.models.e(f4().getString(in.swiggy.android.accounts.h.food_rated_order_lable), z17 ? new in.swiggy.android.accounts.fragment.b(this, 3) : new in.swiggy.android.accounts.components.ui.header.e(20)));
                                            arrayList22.add(fVar2);
                                            String string5 = f4().getString(in.swiggy.android.accounts.h.delivery_rating);
                                            ?? rating2 = (pVar == null || (deliveryRating2 = pVar.getDeliveryRating()) == null) ? th2 : deliveryRating2.getRating();
                                            if (rating2 != 0 && (fG3 = kotlin.text.w.g(rating2)) != null) {
                                                fFloatValue = fG3.floatValue();
                                            }
                                            arrayList22.add(new in.swiggy.dls.componentkit.orderitemcard.models.c(string5, fFloatValue));
                                        } else if (j4() && s4()) {
                                            String string6 = f4().getString(in.swiggy.android.accounts.h.food_rated_order_lable);
                                            ?? rating3 = (pVar == null || (restaurantRating = pVar.getRestaurantRating()) == null) ? th2 : restaurantRating.getRating();
                                            arrayList22.add(new in.swiggy.dls.componentkit.orderitemcard.models.c(string6, (rating3 == 0 || (fG2 = kotlin.text.w.g(rating3)) == null) ? 0.0f : fG2.floatValue()));
                                            arrayList22.add(fVar2);
                                            String string7 = f4().getString(in.swiggy.android.accounts.h.delivery_rating);
                                            ?? rating4 = (pVar == null || (deliveryRating = pVar.getDeliveryRating()) == null) ? th2 : deliveryRating.getRating();
                                            if (rating4 != 0 && (fG = kotlin.text.w.g(rating4)) != null) {
                                                fFloatValue = fG.floatValue();
                                            }
                                            arrayList22.add(new in.swiggy.dls.componentkit.orderitemcard.models.c(string7, fFloatValue));
                                        }
                                    }
                                }
                            }
                            if (q4()) {
                                z2 = false;
                                if (l0Var != null) {
                                    l0Var.h4(false);
                                }
                                arrayList22.add(new in.swiggy.dls.componentkit.orderitemcard.models.b(f4().getString(in.swiggy.android.accounts.h.refunds_detail_lable), null, false, CardActionButtonType.SECONDARY, true, new PastOrderViewModel$getSingleItemSummaryAction$1$9(0, this, i0.class, "onRefundClicked", "onRefundClicked()V", 0), null, 142));
                            } else {
                                z2 = false;
                                if (!z16 && z15) {
                                    BusinessLine businessLine3 = BusinessLine.Food;
                                    if (businessLine2 == businessLine3) {
                                        string2 = f4().getString(in.swiggy.android.accounts.h.reorder_unavailable).toUpperCase(Locale.ROOT);
                                        string2.getClass();
                                    } else {
                                        string2 = f4().getString(in.swiggy.android.accounts.h.reorder_unavailable);
                                    }
                                    arrayList22.add(new in.swiggy.dls.componentkit.orderitemcard.models.b(string2, null, businessLine2 == businessLine3, CardActionButtonType.SECONDARY, true, new in.swiggy.android.accounts.servicelines.o(7), null, 128));
                                } else if (z16) {
                                    BusinessLine businessLine4 = BusinessLine.Food;
                                    if (businessLine2 == businessLine4) {
                                        string = f4().getString(in.swiggy.android.accounts.h.reorder_lable).toUpperCase(Locale.ROOT);
                                        string.getClass();
                                    } else {
                                        string = f4().getString(in.swiggy.android.accounts.h.reorder_lable);
                                    }
                                    arrayList22.add(new in.swiggy.dls.componentkit.orderitemcard.models.b(string, businessLine2 == businessLine4 ? new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_chevron_right_12dp) : th2, businessLine2 == businessLine4, CardActionButtonType.SECONDARY, true, this.Q, null, 136));
                                }
                            }
                            listC2 = kotlin.collections.z.c(arrayList22);
                        } else {
                            z2 = false;
                            listC2 = EmptyList.f87280a;
                        }
                        r37 = listC2;
                    }
                    if (arrayList10.size() == 1) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (BusinessLine.Instamart == businessLine2 || (!(r37.size() == 1 && ((List) CollectionsKt.U(r37)).isEmpty()) && (r37.size() <= 1 || !((List) CollectionsKt.c0(r37)).isEmpty()))) {
                        z6 = z2;
                    } else {
                        z6 = true;
                    }
                    businessLine = BusinessLine.Dineout;
                    boolean z18 = ((businessLine != businessLine2 && (!zIsEmpty3 || z || z13)) || z5 || z6) ? true : z2;
                    str10 = this.w;
                    if (str10 == null && com.google.android.play.core.appupdate.b.v0(str10)) {
                        strB = in.swiggy.android.commons.utils.contextservice.c.b(200, 200, 224, V3(), null, this.w, false, false);
                    } else {
                        strB = null;
                    }
                    str11 = this.x;
                    if (str11 == null) {
                        str12 = "";
                    } else {
                        str12 = str11;
                    }
                    str13 = this.y;
                    if (str13 == null) {
                        str14 = "";
                    } else {
                        str14 = str13;
                    }
                    if (arrayList.isEmpty()) {
                        z7 = true;
                        if (!arrayList4.isEmpty() ? arrayList10.size() > 1 || !this.T1 : arrayList4.size() > 1 || !this.T1) {
                            z8 = z2;
                        } else {
                            z8 = z7;
                        }
                    } else {
                        z7 = true;
                        if (arrayList.size() <= 1 || !this.T1) {
                            z8 = z2;
                        } else {
                            z8 = z7;
                        }
                    }
                    in.swiggy.dls.componentkit.orderitemcard.models.j jVar = new in.swiggy.dls.componentkit.orderitemcard.models.j(strB, str12, str14, false, z8);
                    if (businessLine2 != businessLine) {
                        z9 = z7;
                    } else {
                        z9 = z2;
                    }
                    if (businessLine2 == businessLine) {
                        z10 = z7;
                    } else {
                        z10 = z2;
                    }
                    String strK4 = k4();
                    String strO4 = o4();
                    if (businessLine2 == businessLine) {
                        zE = Intrinsics.e(this.p1, str3);
                        boolean zE4 = Intrinsics.e(this.y1, str4);
                        if (zE || !zE4) {
                            dashOrderItemDetails = (DashOrderItemDetails) CollectionsKt.firstOrNull(list);
                            if (dashOrderItemDetails != null) {
                                guestCount = dashOrderItemDetails.getGuestCount();
                            } else {
                                guestCount = null;
                            }
                            if (guestCount != null || guestCount.intValue() <= 0) {
                                num2 = null;
                            } else {
                                num2 = guestCount;
                            }
                        } else {
                            num2 = null;
                        }
                    } else {
                        num2 = null;
                    }
                    if (businessLine2 != businessLine) {
                        z11 = z7;
                    } else {
                        z11 = z2;
                    }
                    if (Intrinsics.e(bool, Boolean.TRUE) || u4() == null || (strU4 = u4()) == null) {
                        str15 = "";
                    } else {
                        str15 = strU4;
                    }
                    if (businessLine2 == BusinessLine.Food) {
                        z12 = z7;
                    } else {
                        z12 = z2;
                    }
                    return new in.swiggy.dls.componentkit.orderitemcard.models.k(jVar, list3, r37, z9, strK4, z18, strO4, z11, num2, str15, z12, z10, this.P);
                }
                C = new ArrayList(kotlin.collections.b0.q(arrayList10, 10));
                int i3 = 0;
                for (Object obj5 : arrayList10) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        kotlin.collections.a0.p();
                        throw th2;
                    }
                    in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.c cVar2 = (in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.c) obj5;
                    ArrayList arrayList23 = new ArrayList();
                    boolean z19 = i3 == arrayList10.size() + (-1);
                    if (cVar2.f() && z19) {
                        if (l0Var != null) {
                            l0Var.h4(false);
                        }
                        arrayList23.add(new in.swiggy.dls.componentkit.orderitemcard.models.b(f4().getString(in.swiggy.android.accounts.h.refunds_detail_lable), null, false, CardActionButtonType.SECONDARY, true, new PastOrderViewModel$getGiftingShipmentActions$1$1$1(0, this, i0.class, "onRefundClicked", "onRefundClicked()V", 0), null, 142));
                    }
                    C.add(arrayList23);
                    i3 = i4;
                }
            } else {
                ArrayList arrayList24 = new ArrayList(kotlin.collections.b0.q(arrayList9, 10));
                int i5 = 0;
                for (Object obj6 : arrayList9) {
                    int i6 = i5 + 1;
                    Throwable th3 = th;
                    if (i5 < 0) {
                        kotlin.collections.a0.p();
                        throw th3;
                    }
                    final in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.b bVar2 = (in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.b) obj6;
                    boolean z20 = z16;
                    ArrayList arrayList25 = new ArrayList();
                    ArrayList arrayList26 = arrayList24;
                    boolean z21 = i5 == arrayList9.size() + (-1);
                    boolean z22 = kotlin.text.x.q(bVar2.e(), str35, true) && !q4();
                    String str37 = str35;
                    boolean z23 = (bVar2.k() || kotlin.text.x.q(bVar2.e(), str34, true)) ? false : true;
                    if (z23 && (hVarC4 = bVar2.c()) != null && hVarC4.a() == 0 && (hVarD4 = bVar2.d()) != null && hVarD4.a() == 0) {
                        str5 = str34;
                        String string8 = f4().getString(in.swiggy.android.accounts.h.food_rated_order_lable);
                        if (z22) {
                            final int i7 = 0;
                            eVar3 = new Function1(this) { // from class: in.swiggy.android.accounts.viewmodel.g0
                                public final /* synthetic */ i0 b;

                                {
                                    this.b = this;
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj7) {
                                    int i8 = i7;
                                    in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.b bVar3 = bVar2;
                                    i0 i0Var = this.b;
                                    Integer num12 = (Integer) obj7;
                                    num12.getClass();
                                    switch (i8) {
                                        case 0:
                                            i0Var.S.invoke(bVar3, EdmRatingType.restaurant, num12);
                                            break;
                                        case 1:
                                            i0Var.S.invoke(bVar3, EdmRatingType.delivery, num12);
                                            break;
                                        case 2:
                                            i0Var.S.invoke(bVar3, EdmRatingType.delivery, num12);
                                            break;
                                        default:
                                            i0Var.S.invoke(bVar3, EdmRatingType.restaurant, num12);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                        } else {
                            eVar3 = new in.swiggy.android.accounts.components.ui.header.e(21);
                        }
                        arrayList25.add(new in.swiggy.dls.componentkit.orderitemcard.models.e(string8, eVar3));
                        arrayList25.add(fVar2);
                        String string9 = f4().getString(in.swiggy.android.accounts.h.delivery_rating);
                        if (z22) {
                            final int i8 = 1;
                            eVar4 = new Function1(this) { // from class: in.swiggy.android.accounts.viewmodel.g0
                                public final /* synthetic */ i0 b;

                                {
                                    this.b = this;
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj7) {
                                    int i9 = i8;
                                    in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.b bVar3 = bVar2;
                                    i0 i0Var = this.b;
                                    Integer num12 = (Integer) obj7;
                                    num12.getClass();
                                    switch (i9) {
                                        case 0:
                                            i0Var.S.invoke(bVar3, EdmRatingType.restaurant, num12);
                                            break;
                                        case 1:
                                            i0Var.S.invoke(bVar3, EdmRatingType.delivery, num12);
                                            break;
                                        case 2:
                                            i0Var.S.invoke(bVar3, EdmRatingType.delivery, num12);
                                            break;
                                        default:
                                            i0Var.S.invoke(bVar3, EdmRatingType.restaurant, num12);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                        } else {
                            eVar4 = new in.swiggy.android.accounts.components.ui.header.e(22);
                        }
                        arrayList25.add(new in.swiggy.dls.componentkit.orderitemcard.models.e(string9, eVar4));
                    } else {
                        str5 = str34;
                        boolean z24 = z22;
                        if (z23 && (hVarC3 = bVar2.c()) != null && hVarC3.a() == 0 && ((hVarD3 = bVar2.d()) == null || hVarD3.a() != 0)) {
                            String string10 = f4().getString(in.swiggy.android.accounts.h.food_rated_order_lable);
                            in.swiggy.android.tejas.feature.order.history.model.h hVarD5 = bVar2.d();
                            arrayList25.add(new in.swiggy.dls.componentkit.orderitemcard.models.c(string10, hVarD5 != null ? hVarD5.a() : 0.0f));
                            arrayList25.add(fVar2);
                            String string11 = f4().getString(in.swiggy.android.accounts.h.delivery_rating);
                            if (z24) {
                                final int i9 = 2;
                                eVar2 = new Function1(this) { // from class: in.swiggy.android.accounts.viewmodel.g0
                                    public final /* synthetic */ i0 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj7) {
                                        int i10 = i9;
                                        in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.b bVar3 = bVar2;
                                        i0 i0Var = this.b;
                                        Integer num12 = (Integer) obj7;
                                        num12.getClass();
                                        switch (i10) {
                                            case 0:
                                                i0Var.S.invoke(bVar3, EdmRatingType.restaurant, num12);
                                                break;
                                            case 1:
                                                i0Var.S.invoke(bVar3, EdmRatingType.delivery, num12);
                                                break;
                                            case 2:
                                                i0Var.S.invoke(bVar3, EdmRatingType.delivery, num12);
                                                break;
                                            default:
                                                i0Var.S.invoke(bVar3, EdmRatingType.restaurant, num12);
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                            } else {
                                eVar2 = new in.swiggy.android.accounts.components.ui.header.e(23);
                            }
                            arrayList25.add(new in.swiggy.dls.componentkit.orderitemcard.models.e(string11, eVar2));
                        } else if (z23 && (((hVarC2 = bVar2.c()) == null || hVarC2.a() != 0) && (hVarD2 = bVar2.d()) != null && hVarD2.a() == 0)) {
                            String string12 = f4().getString(in.swiggy.android.accounts.h.food_rated_order_lable);
                            if (z24) {
                                final int i10 = 3;
                                eVar = new Function1(this) { // from class: in.swiggy.android.accounts.viewmodel.g0
                                    public final /* synthetic */ i0 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj7) {
                                        int i11 = i10;
                                        in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.b bVar3 = bVar2;
                                        i0 i0Var = this.b;
                                        Integer num12 = (Integer) obj7;
                                        num12.getClass();
                                        switch (i11) {
                                            case 0:
                                                i0Var.S.invoke(bVar3, EdmRatingType.restaurant, num12);
                                                break;
                                            case 1:
                                                i0Var.S.invoke(bVar3, EdmRatingType.delivery, num12);
                                                break;
                                            case 2:
                                                i0Var.S.invoke(bVar3, EdmRatingType.delivery, num12);
                                                break;
                                            default:
                                                i0Var.S.invoke(bVar3, EdmRatingType.restaurant, num12);
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                            } else {
                                eVar = new in.swiggy.android.accounts.components.ui.header.e(24);
                            }
                            arrayList25.add(new in.swiggy.dls.componentkit.orderitemcard.models.e(string12, eVar));
                            arrayList25.add(fVar2);
                            String string13 = f4().getString(in.swiggy.android.accounts.h.delivery_rating);
                            in.swiggy.android.tejas.feature.order.history.model.h hVarC5 = bVar2.c();
                            arrayList25.add(new in.swiggy.dls.componentkit.orderitemcard.models.c(string13, hVarC5 != null ? hVarC5.a() : 0.0f));
                        } else if (z23 && (((hVarC = bVar2.c()) == null || hVarC.a() != 0) && ((hVarD = bVar2.d()) == null || hVarD.a() != 0))) {
                            String string14 = f4().getString(in.swiggy.android.accounts.h.food_rated_order_lable);
                            in.swiggy.android.tejas.feature.order.history.model.h hVarD6 = bVar2.d();
                            arrayList25.add(new in.swiggy.dls.componentkit.orderitemcard.models.c(string14, hVarD6 != null ? hVarD6.a() : 0.0f));
                            arrayList25.add(fVar2);
                            String string15 = f4().getString(in.swiggy.android.accounts.h.delivery_rating);
                            in.swiggy.android.tejas.feature.order.history.model.h hVarC6 = bVar2.c();
                            arrayList25.add(new in.swiggy.dls.componentkit.orderitemcard.models.c(string15, hVarC6 != null ? hVarC6.a() : 0.0f));
                        }
                    }
                    if (!z21) {
                        arrayList5 = arrayList9;
                        z3 = z15;
                        z4 = z20;
                        arrayList6 = arrayList26;
                        str6 = str5;
                        arrayList7 = arrayList25;
                        str7 = str32;
                        bool2 = bool4;
                        str8 = str37;
                        str9 = str33;
                        fVar = fVar2;
                    } else if (bVar2.k()) {
                        if (l0Var != null) {
                            l0Var.h4(false);
                        }
                        String str38 = str33;
                        fVar = fVar2;
                        arrayList6 = arrayList26;
                        bool2 = bool4;
                        str8 = str37;
                        str9 = str38;
                        arrayList5 = arrayList9;
                        z4 = z20;
                        arrayList7 = arrayList25;
                        z3 = z15;
                        str6 = str5;
                        str7 = str32;
                        arrayList7.add(new in.swiggy.dls.componentkit.orderitemcard.models.b(f4().getString(in.swiggy.android.accounts.h.refunds_detail_lable), null, false, CardActionButtonType.SECONDARY, true, new PastOrderViewModel$getFoodShipmentActions$1$1$9(0, this, i0.class, "onRefundClicked", "onRefundClicked()V", 0), null, 142));
                    } else {
                        arrayList5 = arrayList9;
                        z3 = z15;
                        z4 = z20;
                        arrayList6 = arrayList26;
                        str6 = str5;
                        arrayList7 = arrayList25;
                        str7 = str32;
                        bool2 = bool4;
                        str8 = str37;
                        str9 = str33;
                        fVar = fVar2;
                        if (z4) {
                            String upperCase = f4().getString(in.swiggy.android.accounts.h.reorder_lable).toUpperCase(Locale.ROOT);
                            upperCase.getClass();
                            arrayList7.add(new in.swiggy.dls.componentkit.orderitemcard.models.b(upperCase, new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_chevron_right_12dp), true, CardActionButtonType.SECONDARY, true, this.Q, null, 136));
                        } else if (!z4 && z3) {
                            String upperCase2 = f4().getString(in.swiggy.android.accounts.h.reorder_unavailable).toUpperCase(Locale.ROOT);
                            upperCase2.getClass();
                            arrayList7.add(new in.swiggy.dls.componentkit.orderitemcard.models.b(upperCase2, null, true, CardActionButtonType.SECONDARY, true, new in.swiggy.android.accounts.servicelines.o(9), null, 128));
                        }
                    }
                    arrayList6.add(arrayList7);
                    arrayList24 = arrayList6;
                    str35 = str8;
                    str34 = str6;
                    fVar2 = fVar;
                    arrayList9 = arrayList5;
                    z16 = z4;
                    i5 = i6;
                    th = th3;
                    z15 = z3;
                    bool4 = bool2;
                    str33 = str9;
                    str32 = str7;
                }
                C = arrayList24;
                str3 = str32;
                arrayList4 = arrayList9;
                bool = bool4;
                str4 = str33;
            }
            r38 = C;
        } else {
            ArrayList arrayList27 = new ArrayList();
            int size = arrayList.size() - 1;
            int i11 = 0;
            while (true) {
                str16 = this.C0;
                if (i11 >= size) {
                    break;
                }
                String str39 = str2;
                ArrayList arrayList28 = arrayList;
                in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.a aVar2 = (in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.a) arrayList28.get(i11);
                ArrayList arrayList29 = new ArrayList();
                if (aVar2.getRatingInfoIM() != null) {
                    i2 = size;
                    if (Intrinsics.e(str16, in.swiggy.android.tejas.extensions.a.b(com.swiggy.platform.shared.marketplace.v1.BusinessLine.BUSINESS_LINE_INSTAMART.INSTANCE))) {
                        in.swiggy.android.tejas.feature.order.history.model.d ratingInfoIM = aVar2.getRatingInfoIM();
                        if (ratingInfoIM != null) {
                            dVar2 = ratingInfoIM;
                            if (ratingInfoIM.getIsRated()) {
                                String title2 = dVar2.getTitle();
                                if (title2 == null) {
                                    title2 = "You've already rated this order";
                                }
                                arrayList29.add(new in.swiggy.dls.componentkit.orderitemcard.models.a(title2));
                            }
                        } else {
                            dVar2 = ratingInfoIM;
                        }
                        if (dVar2 != null && (button2 = dVar2.getButton()) != null && (text2 = button2.getText()) != null && !StringsKt.T(text2)) {
                            arrayList29.add(new in.swiggy.dls.componentkit.orderitemcard.models.b(text2, null, false, CardActionButtonType.SECONDARY, false, new h0(aVar2, this, 0), new h0(this, aVar2, 1), 46));
                        }
                    }
                } else {
                    i2 = size;
                }
                arrayList27.add(arrayList29);
                i11++;
                arrayList = arrayList28;
                size = i2;
                str2 = str39;
            }
            String str40 = str2;
            ArrayList arrayList30 = arrayList;
            ArrayList arrayList31 = new ArrayList();
            in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.a aVar3 = (in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.a) CollectionsKt.c0(arrayList30);
            if (aVar3.getRatingInfoIM() != null && Intrinsics.e(str16, in.swiggy.android.tejas.extensions.a.b(com.swiggy.platform.shared.marketplace.v1.BusinessLine.BUSINESS_LINE_INSTAMART.INSTANCE))) {
                in.swiggy.android.tejas.feature.order.history.model.d ratingInfoIM2 = aVar3.getRatingInfoIM();
                if (ratingInfoIM2 != null) {
                    dVar = ratingInfoIM2;
                    if (ratingInfoIM2.getIsRated()) {
                        String title3 = dVar.getTitle();
                        if (title3 == null) {
                            title3 = "You've already rated";
                        }
                        arrayList31.add(new in.swiggy.dls.componentkit.orderitemcard.models.a(title3));
                    }
                } else {
                    dVar = ratingInfoIM2;
                }
                if (dVar != null && (button = dVar.getButton()) != null && (text = button.getText()) != null && !StringsKt.T(text)) {
                    arrayList31.add(new in.swiggy.dls.componentkit.orderitemcard.models.b(text, null, false, CardActionButtonType.SECONDARY, false, new h0(aVar3, this, 2), new h0(this, aVar3, 3), 46));
                }
            }
            if (q4()) {
                Integer num12 = num;
                if (Integer.valueOf(arrayList30.size()).equals(num12) && aVar3.getRatingInfoIM() != null) {
                    arrayList31.add(new in.swiggy.dls.componentkit.orderitemcard.models.d(8.0f));
                }
                if (l0Var != null) {
                    l0Var.h4(false);
                }
                arrayList = arrayList30;
                str17 = str;
                z = z14;
                arrayList31.add(new in.swiggy.dls.componentkit.orderitemcard.models.b(f4().getString(in.swiggy.android.accounts.h.refunds_detail_lable), null, false, Intrinsics.e(str16, in.swiggy.android.tejas.extensions.a.b(com.swiggy.platform.shared.marketplace.v1.BusinessLine.BUSINESS_LINE_INSTAMART.INSTANCE)) ? CardActionButtonType.PRIMARY : CardActionButtonType.SECONDARY, !(Integer.valueOf(arrayList.size()).equals(num12) && aVar3.getRatingInfoIM() != null), new PastOrderViewModel$getDashShipmentActions$1$2$2(0, this, i0.class, "onRefundClicked", "onRefundClicked()V", 0), null, 142));
            } else {
                str17 = str;
                arrayList = arrayList30;
                z = z14;
            }
            arrayList27.add(arrayList31);
            r38 = arrayList27;
            str3 = str17;
            arrayList4 = arrayList9;
            bool = bool4;
            str4 = str40;
        }
        z2 = false;
        r37 = r38;
        if (arrayList10.size() == 1) {
            z5 = true;
        } else {
            z5 = z2;
        }
        if (BusinessLine.Instamart == businessLine2) {
            z6 = z2;
        } else {
            z6 = z2;
        }
        businessLine = BusinessLine.Dineout;
        if (businessLine != businessLine2) {
        }
        str10 = this.w;
        if (str10 == null) {
            strB = null;
        } else {
            strB = null;
        }
        str11 = this.x;
        if (str11 == null) {
            str12 = "";
        } else {
            str12 = str11;
        }
        str13 = this.y;
        if (str13 == null) {
            str14 = "";
        } else {
            str14 = str13;
        }
        if (arrayList.isEmpty()) {
            z7 = true;
            if (arrayList.size() <= 1) {
            }
            z8 = z2;
        } else {
            z7 = true;
            if (arrayList4.isEmpty()) {
                z8 = z2;
            } else {
                z8 = z2;
            }
        }
        in.swiggy.dls.componentkit.orderitemcard.models.j jVar2 = new in.swiggy.dls.componentkit.orderitemcard.models.j(strB, str12, str14, false, z8);
        if (businessLine2 != businessLine) {
            z9 = z7;
        } else {
            z9 = z2;
        }
        if (businessLine2 == businessLine) {
            z10 = z7;
        } else {
            z10 = z2;
        }
        String strK5 = k4();
        String strO5 = o4();
        if (businessLine2 == businessLine) {
            zE = Intrinsics.e(this.p1, str3);
            boolean zE5 = Intrinsics.e(this.y1, str4);
            if (zE) {
                dashOrderItemDetails = (DashOrderItemDetails) CollectionsKt.firstOrNull(list);
                if (dashOrderItemDetails != null) {
                    guestCount = dashOrderItemDetails.getGuestCount();
                } else {
                    guestCount = null;
                }
                if (guestCount != null) {
                    num2 = null;
                } else {
                    num2 = null;
                }
            } else {
                dashOrderItemDetails = (DashOrderItemDetails) CollectionsKt.firstOrNull(list);
                if (dashOrderItemDetails != null) {
                    guestCount = dashOrderItemDetails.getGuestCount();
                } else {
                    guestCount = null;
                }
                if (guestCount != null) {
                    num2 = null;
                } else {
                    num2 = null;
                }
            }
        } else {
            num2 = null;
        }
        if (businessLine2 != businessLine) {
            z11 = z7;
        } else {
            z11 = z2;
        }
        if (Intrinsics.e(bool, Boolean.TRUE)) {
            str15 = "";
        } else {
            str15 = "";
        }
        if (businessLine2 == BusinessLine.Food) {
            z12 = z7;
        } else {
            z12 = z2;
        }
        return new in.swiggy.dls.componentkit.orderitemcard.models.k(jVar2, list3, r37, z9, strK5, z18, strO5, z11, num2, str15, z12, z10, this.P);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0099, code lost:
    
        if (r3.equals("BOOKING_STATUS_CONFIRMED") == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b4, code lost:
    
        if (r3.equals("BOOKING_STATUS_AVAILED") == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00bd, code lost:
    
        if (r3.equals("BOOKING_STATUS_UNAVAILED") == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ca, code lost:
    
        return Y3().getString(in.swiggy.android.accounts.h.table_booked);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String n4() {
        String str = this.p1;
        boolean zE = Intrinsics.e(str, "GIRF_PAYMENT");
        String str2 = this.z;
        if (zE) {
            String str3 = this.y1;
            if (str3 != null) {
                int iHashCode = str3.hashCode();
                if (iHashCode != -1277710317) {
                    if (iHashCode != -1149806866) {
                        if (iHashCode == 2056967449 && str3.equals("EVENTS")) {
                            return Y3().getString(Intrinsics.e(str2, "BOOKING_STATUS_RESERVED") ? in.swiggy.android.accounts.h.reserved : in.swiggy.android.accounts.h.ticket_bought);
                        }
                    } else if (str3.equals("Prebook-Prepaid")) {
                        return Y3().getString(in.swiggy.android.accounts.h.offer_bought);
                    }
                } else if (str3.equals("Pre-Book")) {
                    return Y3().getString(in.swiggy.android.accounts.h.offer_bought);
                }
            }
            return Y3().getString(in.swiggy.android.accounts.h.bill_paid_text);
        }
        if (!Intrinsics.e(str, "GIRF_PURCHASE")) {
            return Y3().getString(in.swiggy.android.accounts.h.bill_paid_text);
        }
        if (!kotlin.text.x.q(this.y1, "RESERVATION", false)) {
            return Y3().getString(in.swiggy.android.accounts.h.offer_bought);
        }
        if (str2 != null) {
            switch (str2.hashCode()) {
                case -1261184918:
                    if (str2.equals("BOOKING_STATUS_CANCELLED")) {
                        return Y3().getString(in.swiggy.android.accounts.h.cancelled_text);
                    }
                    break;
                case -661371858:
                    break;
                case -471845081:
                    break;
                case 424841423:
                    if (str2.equals("BOOKING_STATUS_RESERVED")) {
                        return Y3().getString(in.swiggy.android.accounts.h.booking_pending);
                    }
                    break;
                case 1753084536:
                    break;
            }
        }
        return Y3().getString(in.swiggy.android.accounts.h.table_booked_text);
    }

    public final String o4() {
        String strD;
        in.swiggy.android.tejas.feature.order.history.model.f fVar = this.W;
        if ((fVar != null ? fVar.c() : null) == null) {
            in.swiggy.android.tejas.oldapi.models.order.f fVar2 = this.g1;
            strD = (fVar2 != null ? fVar2.d() : null) != null ? fVar2.d() : in.swiggy.android.apputils.x.e(Long.valueOf(this.C));
        } else if (fVar == null || (strD = fVar.c()) == null) {
            strD = "";
        }
        if (Intrinsics.e(this.y1, "Prebook-Prepaid") && Intrinsics.e(this.p1, VoucherItemKt.DINEOUT)) {
            return defpackage.w.m(Y3().getString(in.swiggy.android.accounts.h.order_history_purchased), " ", strD);
        }
        strD.getClass();
        return strD;
    }

    public final boolean q4() {
        boolean zD;
        l0 l0Var = this.X;
        if (l0Var != null) {
            in.swiggy.android.accounts.servicelines.s sVar = l0Var.w;
            if ((sVar instanceof in.swiggy.android.accounts.servicelines.i) || (sVar instanceof in.swiggy.android.accounts.servicelines.l)) {
                in.swiggy.android.tejas.feature.order.history.model.a aVar = l0Var.x;
                zD = aVar != null ? aVar.d() : false;
            } else {
                zD = true;
            }
            if (zD) {
                return true;
            }
        }
        return false;
    }

    public final boolean r4() {
        in.swiggy.android.tejas.oldapi.models.order.o restaurantRating;
        in.swiggy.android.tejas.oldapi.models.order.p pVar = this.G;
        String rating = (pVar == null || (restaurantRating = pVar.getRestaurantRating()) == null) ? null : restaurantRating.getRating();
        in.swiggy.android.tejas.feature.order.history.model.f fVar = this.W;
        if (fVar == null) {
            return rating != null && Integer.parseInt(rating) == 0;
        }
        if (fVar != null) {
            return fVar.h();
        }
        return rating != null && Integer.parseInt(rating) == 0;
    }

    public final boolean s4() {
        in.swiggy.android.tejas.oldapi.models.order.o restaurantRating;
        in.swiggy.android.tejas.oldapi.models.order.p pVar = this.G;
        String rating = (pVar == null || (restaurantRating = pVar.getRestaurantRating()) == null) ? null : restaurantRating.getRating();
        in.swiggy.android.tejas.feature.order.history.model.f fVar = this.W;
        if (fVar == null) {
            return rating != null && Integer.parseInt(rating) > 0;
        }
        if (fVar != null) {
            return fVar.i();
        }
        return rating != null && Integer.parseInt(rating) > 0;
    }

    public final String u4() {
        boolean zE = Intrinsics.e(this.Z, Boolean.TRUE);
        Double d2 = this.O;
        if (!zE) {
            if (d2 != null) {
                return Y3().d(in.swiggy.android.accounts.h.total_discount_summary, in.swiggy.android.dish.dishviewmodels.s.q(d2.doubleValue()));
            }
            return null;
        }
        Double d3 = this.Y;
        String strQ = d3 != null ? in.swiggy.android.dish.dishviewmodels.s.q(Math.floor(d3.doubleValue())) : null;
        String strQ2 = d2 != null ? in.swiggy.android.dish.dishviewmodels.s.q(d2.doubleValue()) : null;
        in.swiggy.android.mvvm.services.k kVarY3 = Y3();
        int i2 = in.swiggy.android.accounts.h.total_discount_summary;
        if (strQ == null) {
            strQ = strQ2;
        }
        return kVarY3.d(i2, strQ);
    }
}
