package in.swiggy.android.tejas.feature.edm.model;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/feature/edm/model/f;", "", "", "quantity", "Ljava/lang/String;", "c", "()Ljava/lang/String;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, PayUAnalyticsConstant.PA_CT_DATA_PARAM, "productId", "b", "", "amount", "D", "a", "()D", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class f {

    @SerializedName("amount")
    private final double amount;

    @SerializedName("productId")
    @NotNull
    private final String productId;

    @SerializedName("quantity")
    @NotNull
    private final String quantity;

    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    @NotNull
    private final String text;

    public f(String str, String str2, double d2, String str3) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.quantity = str;
        this.text = str2;
        this.productId = str3;
        this.amount = d2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final double getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.quantity, fVar.quantity) && Intrinsics.e(this.text, fVar.text) && Intrinsics.e(this.productId, fVar.productId) && Double.compare(this.amount, fVar.amount) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.amount) + w.b(w.b(this.quantity.hashCode() * 31, 31, this.text), 31, this.productId);
    }

    public final String toString() {
        String str = this.quantity;
        String str2 = this.text;
        String str3 = this.productId;
        double d2 = this.amount;
        StringBuilder sbW = w.w("InstamartInfo(quantity=", str, ", text=", str2, ", productId=");
        sbW.append(str3);
        sbW.append(", amount=");
        sbW.append(d2);
        sbW.append(")");
        return sbW.toString();
    }
}
