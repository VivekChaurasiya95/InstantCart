package in.swiggy.android.instamart_base.store.data;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.x;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002&'R\"\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u0004\u0012\u0004\b\f\u0010\b\u001a\u0004\b\u000b\u0010\u0006R\"\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u0012\u0004\b\u0012\u0010\b\u001a\u0004\b\n\u0010\u0011R\"\u0010\u0019\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u0012\u0004\b\u0018\u0010\b\u001a\u0004\b\u0003\u0010\u0017R\"\u0010\u001d\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010\u0016\u0012\u0004\b\u001c\u0010\b\u001a\u0004\b\u001b\u0010\u0017R\"\u0010$\u001a\u0004\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010 \u0012\u0004\b#\u0010\b\u001a\u0004\b!\u0010\"¨\u0006("}, d2 = {"Lin/swiggy/android/instamart_base/store/data/n;", "", "", "a", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "getMessage$annotations", "()V", "message", "b", "getLogoId", "getLogoId$annotations", "logoId", "", "c", "Ljava/lang/Double;", "()Ljava/lang/Double;", "getThreshold$annotations", "threshold", "", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "getFrequency$annotations", "frequency", "e", "getTimeout", "getTimeout$annotations", "timeout", "Lin/swiggy/android/instamart_base/store/data/CTA;", "f", "Lin/swiggy/android/instamart_base/store/data/CTA;", "getCta", "()Lin/swiggy/android/instamart_base/store/data/CTA;", "getCta$annotations", "cta", "Companion", "in/swiggy/android/instamart_base/store/data/l", "in/swiggy/android/instamart_base/store/data/m", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class n {

    @NotNull
    public static final m Companion = new m();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("message")
    private final String message;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("logoId")
    private final String logoId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("threshold")
    private final Double threshold;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("frequency")
    private final Integer frequency;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("timeout")
    private final Integer timeout;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @SerializedName("cta")
    private final CTA cta;

    public /* synthetic */ n(int i2, String str, String str2, Double d2, Integer num, Integer num2, CTA cta) {
        if (63 != (i2 & 63)) {
            a2.b(i2, 63, l.f54230a.getDescriptor());
            throw null;
        }
        this.message = str;
        this.logoId = str2;
        this.threshold = d2;
        this.frequency = num;
        this.timeout = num2;
        this.cta = cta;
    }

    public static final /* synthetic */ void c(n nVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        z1 z1Var = z1.f88597a;
        bVar.i(serialDescriptor, 0, z1Var, nVar.message);
        bVar.i(serialDescriptor, 1, z1Var, nVar.logoId);
        bVar.i(serialDescriptor, 2, x.f88583a, nVar.threshold);
        o0 o0Var = o0.f88561a;
        bVar.i(serialDescriptor, 3, o0Var, nVar.frequency);
        bVar.i(serialDescriptor, 4, o0Var, nVar.timeout);
        bVar.i(serialDescriptor, 5, a.f54210a, nVar.cta);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getFrequency() {
        return this.frequency;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Double getThreshold() {
        return this.threshold;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.e(this.message, nVar.message) && Intrinsics.e(this.logoId, nVar.logoId) && Intrinsics.e(this.threshold, nVar.threshold) && Intrinsics.e(this.frequency, nVar.frequency) && Intrinsics.e(this.timeout, nVar.timeout) && Intrinsics.e(this.cta, nVar.cta);
    }

    public final int hashCode() {
        String str = this.message;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.logoId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d2 = this.threshold;
        int iHashCode3 = (iHashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Integer num = this.frequency;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.timeout;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        CTA cta = this.cta;
        return iHashCode5 + (cta != null ? cta.hashCode() : 0);
    }

    public final String toString() {
        String str = this.message;
        String str2 = this.logoId;
        Double d2 = this.threshold;
        Integer num = this.frequency;
        Integer num2 = this.timeout;
        CTA cta = this.cta;
        StringBuilder sbW = w.w("Nudge(message=", str, ", logoId=", str2, ", threshold=");
        sbW.append(d2);
        sbW.append(", frequency=");
        sbW.append(num);
        sbW.append(", timeout=");
        sbW.append(num2);
        sbW.append(", cta=");
        sbW.append(cta);
        sbW.append(")");
        return sbW.toString();
    }

    public n(String str, String str2, Double d2, Integer num, Integer num2, CTA cta) {
        this.message = str;
        this.logoId = str2;
        this.threshold = d2;
        this.frequency = num;
        this.timeout = num2;
        this.cta = cta;
    }
}
