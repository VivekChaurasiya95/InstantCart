package in.swiggy.android.tejas.feature.order.refund;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/feature/order/refund/b;", "", "", "orderId", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "compositeRefundId", "a", "tenant", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "", "Lin/swiggy/android/tejas/feature/order/refund/b$a;", "subRefunds", "Ljava/util/List;", "c", "()Ljava/util/List;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class b {

    @SerializedName("composite_refund_id")
    @NotNull
    private final String compositeRefundId;

    @SerializedName("order_id")
    @NotNull
    private final String orderId;

    @SerializedName("sub_refunds")
    @NotNull
    private final List<a> subRefunds;

    @SerializedName("tenant")
    @NotNull
    private final String tenant;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\f\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006R\u001a\u0010\u0011\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u0014\u0010\u0006R\u001a\u0010\u0015\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0016\u0010\u0006R\u001a\u0010\u0017\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0004\u001a\u0004\b\u0018\u0010\u0006R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0004\u001a\u0004\b\u001a\u0010\u0006R\u001a\u0010\u001b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0004\u001a\u0004\b\u001c\u0010\u0006R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R \u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, d2 = {"Lin/swiggy/android/tejas/feature/order/refund/b$a;", "", "", "paymentMethodDisplayName", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "refundMethod", "h", "swiggyRefundId", "l", "amount", "a", "userInput", "n", "refundReceivedText", "i", "refundStatus", "j", "updatedTat", "m", "lastUpdatedAt", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "expectedBy", "b", "refundDelayedText", "g", "heading", "c", "Lin/swiggy/android/tejas/feature/order/refund/b$a$a;", "lastUpdatedCopy", "Lin/swiggy/android/tejas/feature/order/refund/b$a$a;", "e", "()Lin/swiggy/android/tejas/feature/order/refund/b$a$a;", "", "Lin/swiggy/android/tejas/feature/order/refund/b$a$b;", "refundTimeline", "Ljava/util/List;", "k", "()Ljava/util/List;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class a {

        @SerializedName("amount")
        @NotNull
        private final String amount;

        @SerializedName("max_refund_tat")
        @NotNull
        private final String expectedBy;

        @SerializedName("heading")
        @NotNull
        private final String heading;

        @SerializedName("updated_at")
        @NotNull
        private final String lastUpdatedAt;

        @SerializedName("last_updated_copy")
        private final C0120a lastUpdatedCopy;

        @SerializedName("payment_method_display_name")
        @NotNull
        private final String paymentMethodDisplayName;

        @SerializedName("refund_delayed_text")
        private final String refundDelayedText;

        @SerializedName("refund_method")
        @NotNull
        private final String refundMethod;

        @SerializedName("refund_received_text")
        private final String refundReceivedText;

        @SerializedName("refund_status")
        @NotNull
        private final String refundStatus;

        @SerializedName("refund_timeline")
        @NotNull
        private final List<C0121b> refundTimeline;

        @SerializedName("swiggy_refund_id")
        @NotNull
        private final String swiggyRefundId;

        @SerializedName("updated_tat")
        private final String updatedTat;

        @SerializedName("user_input")
        private final String userInput;

        /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.order.refund.b$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/feature/order/refund/b$a$a;", "", "", "rrn", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class C0120a {

            @SerializedName("rrn")
            private final String rrn;

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getRrn() {
                return this.rrn;
            }
        }

        /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.order.refund.b$a$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/tejas/feature/order/refund/b$a$b;", "", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", "e", "()Ljava/lang/String;", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "a", "status", "c", "rrn", "b", "timeStamp", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class C0121b {

            @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
            private final String description;

            @SerializedName("rrn")
            private final String rrn;

            @SerializedName("status")
            @NotNull
            private final String status;

            @SerializedName("timestamp")
            private final String timeStamp;

            @SerializedName(EntityTileTextContainer.TITLE)
            @NotNull
            private final String title;

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getDescription() {
                return this.description;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getRrn() {
                return this.rrn;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final String getStatus() {
                return this.status;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final String getTimeStamp() {
                return this.timeStamp;
            }

            /* JADX INFO: renamed from: e, reason: from getter */
            public final String getTitle() {
                return this.title;
            }
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAmount() {
            return this.amount;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getExpectedBy() {
            return this.expectedBy;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getHeading() {
            return this.heading;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getLastUpdatedAt() {
            return this.lastUpdatedAt;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final C0120a getLastUpdatedCopy() {
            return this.lastUpdatedCopy;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getPaymentMethodDisplayName() {
            return this.paymentMethodDisplayName;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getRefundDelayedText() {
            return this.refundDelayedText;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getRefundMethod() {
            return this.refundMethod;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getRefundReceivedText() {
            return this.refundReceivedText;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final String getRefundStatus() {
            return this.refundStatus;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final List getRefundTimeline() {
            return this.refundTimeline;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final String getSwiggyRefundId() {
            return this.swiggyRefundId;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final String getUpdatedTat() {
            return this.updatedTat;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final String getUserInput() {
            return this.userInput;
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCompositeRefundId() {
        return this.compositeRefundId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final List getSubRefunds() {
        return this.subRefunds;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTenant() {
        return this.tenant;
    }
}
