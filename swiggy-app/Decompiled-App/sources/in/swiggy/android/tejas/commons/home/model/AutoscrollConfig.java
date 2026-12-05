package in.swiggy.android.tejas.commons.home.model;

import androidx.camera.camera2.internal.l;
import com.google.android.gms.internal.ads.a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/tejas/commons/home/model/AutoscrollConfig;", "", "isEnabled", "", "durationInSec", "", "resetDurationInSec", "autoScollType", "Lin/swiggy/android/tejas/commons/home/model/AutoscrollType;", "<init>", "(ZIILin/swiggy/android/tejas/commons/home/model/AutoscrollType;)V", "()Z", "getDurationInSec", "()I", "getResetDurationInSec", "getAutoScollType", "()Lin/swiggy/android/tejas/commons/home/model/AutoscrollType;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class AutoscrollConfig {

    @NotNull
    private final AutoscrollType autoScollType;
    private final int durationInSec;
    private final boolean isEnabled;
    private final int resetDurationInSec;

    public /* synthetic */ AutoscrollConfig(boolean z, int i2, int i3, AutoscrollType autoscrollType, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? false : z, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3, (i4 & 8) != 0 ? AutoscrollType.INVALID : autoscrollType);
    }

    public static /* synthetic */ AutoscrollConfig copy$default(AutoscrollConfig autoscrollConfig, boolean z, int i2, int i3, AutoscrollType autoscrollType, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            z = autoscrollConfig.isEnabled;
        }
        if ((i4 & 2) != 0) {
            i2 = autoscrollConfig.durationInSec;
        }
        if ((i4 & 4) != 0) {
            i3 = autoscrollConfig.resetDurationInSec;
        }
        if ((i4 & 8) != 0) {
            autoscrollType = autoscrollConfig.autoScollType;
        }
        return autoscrollConfig.copy(z, i2, i3, autoscrollType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDurationInSec() {
        return this.durationInSec;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getResetDurationInSec() {
        return this.resetDurationInSec;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AutoscrollType getAutoScollType() {
        return this.autoScollType;
    }

    @NotNull
    public final AutoscrollConfig copy(boolean isEnabled, int durationInSec, int resetDurationInSec, @NotNull AutoscrollType autoScollType) {
        autoScollType.getClass();
        return new AutoscrollConfig(isEnabled, durationInSec, resetDurationInSec, autoScollType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AutoscrollConfig)) {
            return false;
        }
        AutoscrollConfig autoscrollConfig = (AutoscrollConfig) other;
        return this.isEnabled == autoscrollConfig.isEnabled && this.durationInSec == autoscrollConfig.durationInSec && this.resetDurationInSec == autoscrollConfig.resetDurationInSec && this.autoScollType == autoscrollConfig.autoScollType;
    }

    @NotNull
    public final AutoscrollType getAutoScollType() {
        return this.autoScollType;
    }

    public final int getDurationInSec() {
        return this.durationInSec;
    }

    public final int getResetDurationInSec() {
        return this.resetDurationInSec;
    }

    public int hashCode() {
        return this.autoScollType.hashCode() + l.b(this.resetDurationInSec, l.b(this.durationInSec, Boolean.hashCode(this.isEnabled) * 31, 31), 31);
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    @NotNull
    public String toString() {
        boolean z = this.isEnabled;
        int i2 = this.durationInSec;
        int i3 = this.resetDurationInSec;
        AutoscrollType autoscrollType = this.autoScollType;
        StringBuilder sbI = a.i("AutoscrollConfig(isEnabled=", ", durationInSec=", i2, ", resetDurationInSec=", z);
        sbI.append(i3);
        sbI.append(", autoScollType=");
        sbI.append(autoscrollType);
        sbI.append(")");
        return sbI.toString();
    }

    public AutoscrollConfig(boolean z, int i2, int i3, @NotNull AutoscrollType autoscrollType) {
        autoscrollType.getClass();
        this.isEnabled = z;
        this.durationInSec = i2;
        this.resetDurationInSec = i3;
        this.autoScollType = autoscrollType;
    }

    public AutoscrollConfig() {
        this(false, 0, 0, null, 15, null);
    }
}
