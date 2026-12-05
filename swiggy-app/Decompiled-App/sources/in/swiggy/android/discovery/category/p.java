package in.swiggy.android.discovery.category;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.tejas.feature.listing.v;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\u000f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/discovery/category/p;", "", "", "a", "Ljava/lang/String;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Ljava/lang/String;", "isEnabled", "b", "getFrequencyCount", "frequencyCount", "c", "greetingText", "ftueText", "e", "ctaText", "discovery"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("is_enabled")
    @NotNull
    private final String isEnabled;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("frequency_count")
    @NotNull
    private final String frequencyCount;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("greeting_text")
    @NotNull
    private final String greetingText;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("ftue_text")
    @NotNull
    private final String ftueText;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("cta_text")
    @NotNull
    private final String ctaText;

    public p(int i2) {
        this.isEnabled = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        this.frequencyCount = "0";
        this.greetingText = "";
        this.ftueText = "";
        this.ctaText = "";
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCtaText() {
        return this.ctaText;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getFtueText() {
        return this.ftueText;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getGreetingText() {
        return this.greetingText;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getIsEnabled() {
        return this.isEnabled;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.e(this.isEnabled, pVar.isEnabled) && Intrinsics.e(this.frequencyCount, pVar.frequencyCount) && Intrinsics.e(this.greetingText, pVar.greetingText) && Intrinsics.e(this.ftueText, pVar.ftueText) && Intrinsics.e(this.ctaText, pVar.ctaText);
    }

    public final int hashCode() {
        return this.ctaText.hashCode() + w.b(w.b(w.b(this.isEnabled.hashCode() * 31, 31, this.frequencyCount), 31, this.greetingText), 31, this.ftueText);
    }

    public final String toString() {
        String str = this.isEnabled;
        String str2 = this.frequencyCount;
        String str3 = this.greetingText;
        String str4 = this.ftueText;
        String str5 = this.ctaText;
        StringBuilder sbW = w.w("FtueConfigs(isEnabled=", str, ", frequencyCount=", str2, ", greetingText=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", ftueText=", str4, ", ctaText=");
        return androidx.camera.camera2.internal.l.v(sbW, str5, ")");
    }

    public p() {
        this(0);
    }
}
