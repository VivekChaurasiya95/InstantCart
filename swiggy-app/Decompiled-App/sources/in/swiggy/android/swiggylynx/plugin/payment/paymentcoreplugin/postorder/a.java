package in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.deeplinks.resolver.SubscriptionPurchaseResolver;
import in.swiggy.android.tejas.feature.search.models.network.response.suggestions.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0003R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/payment/paymentcoreplugin/postorder/a;", "", "Lin/swiggy/android/swiggylynx/plugin/payment/paymentcoreplugin/postorder/a$a;", "a", "Lin/swiggy/android/swiggylynx/plugin/payment/paymentcoreplugin/postorder/a$a;", "()Lin/swiggy/android/swiggylynx/plugin/payment/paymentcoreplugin/postorder/a$a;", "planDetails", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName(alternate = {"planDetails"}, value = "plan_details")
    private final C0104a planDetails = null;

    /* JADX INFO: renamed from: in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0004\u001a\u0004\b\b\u0010\u0005¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/payment/paymentcoreplugin/postorder/a$a;", "", "Lin/swiggy/android/tejas/feature/search/models/network/response/suggestions/c$a;", "a", "Lin/swiggy/android/tejas/feature/search/models/network/response/suggestions/c$a;", "()Lin/swiggy/android/tejas/feature/search/models/network/response/suggestions/c$a;", "cta", "", "b", "Ljava/lang/Long;", "c", "()Ljava/lang/Long;", SubscriptionPurchaseResolver.QUERY_PARAM_PLAN_ID, "planConfirmationCta", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class C0104a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        @SerializedName("cta")
        private final c.a cta = null;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("id")
        private final Long planId = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        @SerializedName(alternate = {"planConfirmationCta"}, value = "plan_confirmation_cta")
        private final c.a planConfirmationCta = null;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final c.a getCta() {
            return this.cta;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final c.a getPlanConfirmationCta() {
            return this.planConfirmationCta;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Long getPlanId() {
            return this.planId;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0104a)) {
                return false;
            }
            C0104a c0104a = (C0104a) obj;
            return Intrinsics.e(this.cta, c0104a.cta) && Intrinsics.e(this.planId, c0104a.planId) && Intrinsics.e(this.planConfirmationCta, c0104a.planConfirmationCta);
        }

        public final int hashCode() {
            c.a aVar = this.cta;
            int iHashCode = (aVar == null ? 0 : aVar.hashCode()) * 31;
            Long l2 = this.planId;
            int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
            c.a aVar2 = this.planConfirmationCta;
            return iHashCode2 + (aVar2 != null ? aVar2.hashCode() : 0);
        }

        public final String toString() {
            return "PlanDetails(cta=" + this.cta + ", planId=" + this.planId + ", planConfirmationCta=" + this.planConfirmationCta + ")";
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final C0104a getPlanDetails() {
        return this.planDetails;
    }
}
