package in.swiggy.android.tejas.feature.menu.vegfilter.model;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/tejas/feature/menu/vegfilter/model/d;", "", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Ljava/lang/String;", "", "enabled", "Z", "a", "()Z", "tooltipFrequency", "e", "imageId", "c", "Lin/swiggy/android/tejas/feature/menu/vegfilter/model/a;", "ftueBehaviour", "Lin/swiggy/android/tejas/feature/menu/vegfilter/model/a;", "b", "()Lin/swiggy/android/tejas/feature/menu/vegfilter/model/a;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d {

    @SerializedName("enabled")
    private final boolean enabled;

    @SerializedName("ftue_behaviour")
    private final a ftueBehaviour;

    @SerializedName("image_id")
    private final String imageId;

    @SerializedName("display_text")
    private final String title;

    @SerializedName("tooltipFrequency")
    private final String tooltipFrequency;

    public d(String str, boolean z, String str2, String str3, a aVar) {
        this.title = str;
        this.enabled = z;
        this.tooltipFrequency = str2;
        this.imageId = str3;
        this.ftueBehaviour = aVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final a getFtueBehaviour() {
        return this.ftueBehaviour;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getImageId() {
        return this.imageId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getTooltipFrequency() {
        return this.tooltipFrequency;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.title, dVar.title) && this.enabled == dVar.enabled && Intrinsics.e(this.tooltipFrequency, dVar.tooltipFrequency) && Intrinsics.e(this.imageId, dVar.imageId) && Intrinsics.e(this.ftueBehaviour, dVar.ftueBehaviour);
    }

    public final int hashCode() {
        String str = this.title;
        int iC = w.c((str == null ? 0 : str.hashCode()) * 31, 31, this.enabled);
        String str2 = this.tooltipFrequency;
        int iHashCode = (iC + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.imageId;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        a aVar = this.ftueBehaviour;
        return iHashCode2 + (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        String str = this.title;
        boolean z = this.enabled;
        String str2 = this.tooltipFrequency;
        String str3 = this.imageId;
        a aVar = this.ftueBehaviour;
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("MenuFilterTooltip(title=", str, ", enabled=", z, ", tooltipFrequency=");
        androidx.compose.ui.unit.a.z(sbR, str2, ", imageId=", str3, ", ftueBehaviour=");
        sbR.append(aVar);
        sbR.append(")");
        return sbR.toString();
    }

    public d() {
        this(null, false, null, null, null);
    }
}
