package in.swiggy.android.food.pmm;

import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u0003\u0010\u000eR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\f\u0010\u000eR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\b\u0010\u0014R\"\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001c"}, d2 = {"Lin/swiggy/android/food/pmm/k;", "", "", "a", "Ljava/lang/Integer;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Ljava/lang/Integer;", "frequencyCap", "b", "e", "perDayFrequencyCap", "", "c", "Ljava/lang/Long;", "()Ljava/lang/Long;", "autoDismissDurationMs", "flipIntervalMs", "", "Ljava/lang/String;", "g", "()Ljava/lang/String;", EntityTileTextContainer.TITLE, "f", "ctaText", "", "Ljava/util/List;", "()Ljava/util/List;", "queries", "food"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* data */ class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("frequencyCap")
    private final Integer frequencyCap;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("perDayFrequencyCap")
    private final Integer perDayFrequencyCap;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("autoDismissDurationMs")
    private final Long autoDismissDurationMs;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("flipIntervalMs")
    private final Long flipIntervalMs;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @SerializedName("ctaText")
    private final String ctaText;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @SerializedName("queries")
    private final List<String> queries;

    public k(int i2) {
        this.frequencyCap = null;
        this.perDayFrequencyCap = null;
        this.autoDismissDurationMs = null;
        this.flipIntervalMs = null;
        this.title = null;
        this.ctaText = null;
        this.queries = null;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Long getAutoDismissDurationMs() {
        return this.autoDismissDurationMs;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCtaText() {
        return this.ctaText;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Long getFlipIntervalMs() {
        return this.flipIntervalMs;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Integer getFrequencyCap() {
        return this.frequencyCap;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Integer getPerDayFrequencyCap() {
        return this.perDayFrequencyCap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.frequencyCap, kVar.frequencyCap) && Intrinsics.e(this.perDayFrequencyCap, kVar.perDayFrequencyCap) && Intrinsics.e(this.autoDismissDurationMs, kVar.autoDismissDurationMs) && Intrinsics.e(this.flipIntervalMs, kVar.flipIntervalMs) && Intrinsics.e(this.title, kVar.title) && Intrinsics.e(this.ctaText, kVar.ctaText) && Intrinsics.e(this.queries, kVar.queries);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final List getQueries() {
        return this.queries;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final int hashCode() {
        Integer num = this.frequencyCap;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.perDayFrequencyCap;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l2 = this.autoDismissDurationMs;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.flipIntervalMs;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str = this.title;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.ctaText;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.queries;
        return iHashCode6 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        Integer num = this.frequencyCap;
        Integer num2 = this.perDayFrequencyCap;
        Long l2 = this.autoDismissDurationMs;
        Long l3 = this.flipIntervalMs;
        String str = this.title;
        String str2 = this.ctaText;
        List<String> list = this.queries;
        StringBuilder sb = new StringBuilder("RawAiSearchPmmConfig(frequencyCap=");
        sb.append(num);
        sb.append(", perDayFrequencyCap=");
        sb.append(num2);
        sb.append(", autoDismissDurationMs=");
        sb.append(l2);
        sb.append(", flipIntervalMs=");
        sb.append(l3);
        sb.append(", title=");
        androidx.compose.ui.unit.a.z(sb, str, ", ctaText=", str2, ", queries=");
        return a1.m(sb, list, ")");
    }

    public k() {
        this(0);
    }
}
