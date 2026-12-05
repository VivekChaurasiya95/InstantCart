package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DealValidityInfo;", "", "availabilityDay", "", "availabilityTime", "validityDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAvailabilityDay", "()Ljava/lang/String;", "getAvailabilityTime", "getValidityDate", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DealValidityInfo {

    @NotNull
    private final String availabilityDay;

    @NotNull
    private final String availabilityTime;

    @NotNull
    private final String validityDate;

    public DealValidityInfo(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        a.u(str, str2, str3);
        this.availabilityDay = str;
        this.availabilityTime = str2;
        this.validityDate = str3;
    }

    public static /* synthetic */ DealValidityInfo copy$default(DealValidityInfo dealValidityInfo, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = dealValidityInfo.availabilityDay;
        }
        if ((i2 & 2) != 0) {
            str2 = dealValidityInfo.availabilityTime;
        }
        if ((i2 & 4) != 0) {
            str3 = dealValidityInfo.validityDate;
        }
        return dealValidityInfo.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAvailabilityDay() {
        return this.availabilityDay;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAvailabilityTime() {
        return this.availabilityTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getValidityDate() {
        return this.validityDate;
    }

    @NotNull
    public final DealValidityInfo copy(@NotNull String availabilityDay, @NotNull String availabilityTime, @NotNull String validityDate) {
        availabilityDay.getClass();
        availabilityTime.getClass();
        validityDate.getClass();
        return new DealValidityInfo(availabilityDay, availabilityTime, validityDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DealValidityInfo)) {
            return false;
        }
        DealValidityInfo dealValidityInfo = (DealValidityInfo) other;
        return Intrinsics.e(this.availabilityDay, dealValidityInfo.availabilityDay) && Intrinsics.e(this.availabilityTime, dealValidityInfo.availabilityTime) && Intrinsics.e(this.validityDate, dealValidityInfo.validityDate);
    }

    @NotNull
    public final String getAvailabilityDay() {
        return this.availabilityDay;
    }

    @NotNull
    public final String getAvailabilityTime() {
        return this.availabilityTime;
    }

    @NotNull
    public final String getValidityDate() {
        return this.validityDate;
    }

    public int hashCode() {
        return this.validityDate.hashCode() + w.b(this.availabilityDay.hashCode() * 31, 31, this.availabilityTime);
    }

    @NotNull
    public String toString() {
        String str = this.availabilityDay;
        String str2 = this.availabilityTime;
        return l.v(w.w("DealValidityInfo(availabilityDay=", str, ", availabilityTime=", str2, ", validityDate="), this.validityDate, ")");
    }
}
