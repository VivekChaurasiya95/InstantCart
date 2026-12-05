package in.swiggy.android.tejas.oldapi.network.responses;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0014\u001a\u0004\u0018\u00010\u00028FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0006¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/tejas/oldapi/network/responses/p;", "", "Lin/swiggy/android/tejas/oldapi/network/responses/f;", "refundsDetail", "Lin/swiggy/android/tejas/oldapi/network/responses/f;", "e", "()Lin/swiggy/android/tejas/oldapi/network/responses/f;", "", "paymentCroutons", "Ljava/util/List;", "getPaymentCroutons", "()Ljava/util/List;", "Lin/swiggy/android/tejas/oldapi/network/responses/a0;", "refundStatusDetails", "Lin/swiggy/android/tejas/oldapi/network/responses/a0;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Lin/swiggy/android/tejas/oldapi/network/responses/a0;", "peekPaymentCrouton$delegate", "Lkotlin/Lazy;", "c", "peekPaymentCrouton", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class p {

    @SerializedName("payment_croutons")
    private final List<f> paymentCroutons;

    /* JADX INFO: renamed from: peekPaymentCrouton$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy peekPaymentCrouton;

    @SerializedName("refund_status_changed_details")
    private final a0 refundStatusDetails;

    @SerializedName("refund_crouton_details")
    private final f refundsDetail;

    public p(f fVar, List list, a0 a0Var) {
        this.refundsDetail = fVar;
        this.paymentCroutons = list;
        this.refundStatusDetails = a0Var;
        this.peekPaymentCrouton = LazyKt.lazy(new in.swiggy.android.searchresults.shimmer.a(this, 15));
    }

    public static f a(p pVar) {
        List<f> list = pVar.paymentCroutons;
        Object next = null;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int priority = ((f) next).getPriority();
                do {
                    Object next2 = it.next();
                    int priority2 = ((f) next2).getPriority();
                    if (priority < priority2) {
                        next = next2;
                        priority = priority2;
                    }
                } while (it.hasNext());
            }
        }
        return (f) next;
    }

    public static p b(p pVar, a0 a0Var) {
        f fVar = pVar.refundsDetail;
        List<f> list = pVar.paymentCroutons;
        pVar.getClass();
        return new p(fVar, list, a0Var);
    }

    public final f c() {
        return (f) this.peekPaymentCrouton.getF87262a();
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final a0 getRefundStatusDetails() {
        return this.refundStatusDetails;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final f getRefundsDetail() {
        return this.refundsDetail;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.e(this.refundsDetail, pVar.refundsDetail) && Intrinsics.e(this.paymentCroutons, pVar.paymentCroutons) && Intrinsics.e(this.refundStatusDetails, pVar.refundStatusDetails);
    }

    public final int hashCode() {
        f fVar = this.refundsDetail;
        int iHashCode = (fVar == null ? 0 : fVar.hashCode()) * 31;
        List<f> list = this.paymentCroutons;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        a0 a0Var = this.refundStatusDetails;
        return iHashCode2 + (a0Var != null ? a0Var.hashCode() : 0);
    }

    public final String toString() {
        return "LaunchCroutonData(refundsDetail=" + this.refundsDetail + ", paymentCroutons=" + this.paymentCroutons + ", refundStatusDetails=" + this.refundStatusDetails + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public p() {
        this((f) null, (a0) (0 == true ? 1 : 0), 7);
    }

    public /* synthetic */ p(f fVar, a0 a0Var, int i2) {
        this((i2 & 1) != 0 ? null : fVar, (List) null, (i2 & 4) != 0 ? new a0(0) : a0Var);
    }
}
