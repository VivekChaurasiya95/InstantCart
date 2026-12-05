package in.swiggy.android.blpathways.datamodel;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001a\u0010\u000b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\f"}, d2 = {"Lin/swiggy/android/blpathways/datamodel/h;", "", "", "a", "I", "()I", "lastSelectedTabCacheTtlInDays", "Lin/swiggy/android/blpathways/datamodel/i;", "b", "Lin/swiggy/android/blpathways/datamodel/i;", "()Lin/swiggy/android/blpathways/datamodel/i;", "tooltipInfo", "blpathways"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("lastSelectedTabCacheTTLInDays")
    private final int lastSelectedTabCacheTtlInDays;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("tooltipInfo")
    @NotNull
    private final i tooltipInfo;

    public /* synthetic */ h(int i2) {
        this(7, new i(0));
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getLastSelectedTabCacheTtlInDays() {
        return this.lastSelectedTabCacheTtlInDays;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final i getTooltipInfo() {
        return this.tooltipInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.lastSelectedTabCacheTtlInDays == hVar.lastSelectedTabCacheTtlInDays && Intrinsics.e(this.tooltipInfo, hVar.tooltipInfo);
    }

    public final int hashCode() {
        return this.tooltipInfo.hashCode() + (Integer.hashCode(this.lastSelectedTabCacheTtlInDays) * 31);
    }

    public final String toString() {
        return "FoodPathwaysConfig(lastSelectedTabCacheTtlInDays=" + this.lastSelectedTabCacheTtlInDays + ", tooltipInfo=" + this.tooltipInfo + ")";
    }

    public h(int i2, i iVar) {
        this.lastSelectedTabCacheTtlInDays = i2;
        this.tooltipInfo = iVar;
    }

    public h() {
        this(0);
    }
}
