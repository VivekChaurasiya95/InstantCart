package in.swiggy.android.tejas.commons.listing.grid.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/SLAText;", "", "slaTime", "", "slaUnit", "fullSlaText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSlaTime", "()Ljava/lang/String;", "getSlaUnit", "getFullSlaText", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class SLAText {
    private final String fullSlaText;
    private final String slaTime;
    private final String slaUnit;

    public /* synthetic */ SLAText(String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3);
    }

    public static /* synthetic */ SLAText copy$default(SLAText sLAText, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = sLAText.slaTime;
        }
        if ((i2 & 2) != 0) {
            str2 = sLAText.slaUnit;
        }
        if ((i2 & 4) != 0) {
            str3 = sLAText.fullSlaText;
        }
        return sLAText.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSlaTime() {
        return this.slaTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSlaUnit() {
        return this.slaUnit;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFullSlaText() {
        return this.fullSlaText;
    }

    @NotNull
    public final SLAText copy(String slaTime, String slaUnit, String fullSlaText) {
        return new SLAText(slaTime, slaUnit, fullSlaText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SLAText)) {
            return false;
        }
        SLAText sLAText = (SLAText) other;
        return Intrinsics.e(this.slaTime, sLAText.slaTime) && Intrinsics.e(this.slaUnit, sLAText.slaUnit) && Intrinsics.e(this.fullSlaText, sLAText.fullSlaText);
    }

    public final String getFullSlaText() {
        return this.fullSlaText;
    }

    public final String getSlaTime() {
        return this.slaTime;
    }

    public final String getSlaUnit() {
        return this.slaUnit;
    }

    public int hashCode() {
        String str = this.slaTime;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.slaUnit;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.fullSlaText;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.slaTime;
        String str2 = this.slaUnit;
        return l.v(w.w("SLAText(slaTime=", str, ", slaUnit=", str2, ", fullSlaText="), this.fullSlaText, ")");
    }

    public SLAText(String str, String str2, String str3) {
        this.slaTime = str;
        this.slaUnit = str2;
        this.fullSlaText = str3;
    }

    public SLAText() {
        this(null, null, null, 7, null);
    }
}
