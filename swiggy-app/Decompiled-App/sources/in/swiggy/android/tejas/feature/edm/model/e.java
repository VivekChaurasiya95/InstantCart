package in.swiggy.android.tejas.feature.edm.model;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001a\u0010\u000f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/feature/edm/model/e;", "", "", "orderId", "Ljava/lang/String;", "getOrderId", "()Ljava/lang/String;", "", "Lin/swiggy/android/tejas/feature/edm/model/d;", "feedback", "Ljava/util/List;", "b", "()Ljava/util/List;", "source", "getSource", "businessLine", "getBusinessLine", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class e {

    @SerializedName("businessLine")
    @NotNull
    private final String businessLine;

    @SerializedName("feedback")
    @NotNull
    private final List<d> feedback;

    @SerializedName("orderId")
    @NotNull
    private final String orderId;

    @SerializedName("source")
    @NotNull
    private final String source;

    public e(String str, String str2, String str3, List list) {
        str.getClass();
        list.getClass();
        str2.getClass();
        this.orderId = str;
        this.feedback = list;
        this.source = str2;
        this.businessLine = str3;
    }

    public static e a(e eVar, ArrayList arrayList) {
        String str = eVar.orderId;
        String str2 = eVar.source;
        String str3 = eVar.businessLine;
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new e(str, str2, str3, arrayList);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getFeedback() {
        return this.feedback;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.orderId, eVar.orderId) && Intrinsics.e(this.feedback, eVar.feedback) && Intrinsics.e(this.source, eVar.source) && Intrinsics.e(this.businessLine, eVar.businessLine);
    }

    public final int hashCode() {
        return this.businessLine.hashCode() + w.b(l.d(this.orderId.hashCode() * 31, 31, this.feedback), 31, this.source);
    }

    public final String toString() {
        String str = this.orderId;
        List<d> list = this.feedback;
        return l.w(a1.q("ImSubmitRatingData(orderId=", str, ", feedback=", list, ", source="), this.source, ", businessLine=", this.businessLine, ")");
    }

    public /* synthetic */ e(String str, List list, String str2) {
        this(str, str2, OrderInfo.JOB_TYPE_INSTAMART, list);
    }
}
