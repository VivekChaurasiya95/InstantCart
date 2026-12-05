package in.swiggy.android.tejas.commons.listing.grid.model;

import androidx.camera.camera2.internal.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J\t\u0010\u0017\u001a\u00020\nHÆ\u0003J7\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001d"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/GridGyroConfig;", "", "isGyroEnabled", "", "strokeGradientConfigList", "", "", "gyroscopeAngle", "", "gyroscopeStyle", "Lin/swiggy/android/tejas/commons/listing/grid/model/GyroScopeStyle;", "<init>", "(ZLjava/util/List;ILin/swiggy/android/tejas/commons/listing/grid/model/GyroScopeStyle;)V", "()Z", "getStrokeGradientConfigList", "()Ljava/util/List;", "getGyroscopeAngle", "()I", "getGyroscopeStyle", "()Lin/swiggy/android/tejas/commons/listing/grid/model/GyroScopeStyle;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GridGyroConfig {
    private final int gyroscopeAngle;

    @NotNull
    private final GyroScopeStyle gyroscopeStyle;
    private final boolean isGyroEnabled;

    @NotNull
    private final List<String> strokeGradientConfigList;

    public GridGyroConfig(boolean z, @NotNull List<String> list, int i2, @NotNull GyroScopeStyle gyroScopeStyle) {
        list.getClass();
        gyroScopeStyle.getClass();
        this.isGyroEnabled = z;
        this.strokeGradientConfigList = list;
        this.gyroscopeAngle = i2;
        this.gyroscopeStyle = gyroScopeStyle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GridGyroConfig copy$default(GridGyroConfig gridGyroConfig, boolean z, List list, int i2, GyroScopeStyle gyroScopeStyle, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z = gridGyroConfig.isGyroEnabled;
        }
        if ((i3 & 2) != 0) {
            list = gridGyroConfig.strokeGradientConfigList;
        }
        if ((i3 & 4) != 0) {
            i2 = gridGyroConfig.gyroscopeAngle;
        }
        if ((i3 & 8) != 0) {
            gyroScopeStyle = gridGyroConfig.gyroscopeStyle;
        }
        return gridGyroConfig.copy(z, list, i2, gyroScopeStyle);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsGyroEnabled() {
        return this.isGyroEnabled;
    }

    @NotNull
    public final List<String> component2() {
        return this.strokeGradientConfigList;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getGyroscopeAngle() {
        return this.gyroscopeAngle;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final GyroScopeStyle getGyroscopeStyle() {
        return this.gyroscopeStyle;
    }

    @NotNull
    public final GridGyroConfig copy(boolean isGyroEnabled, @NotNull List<String> strokeGradientConfigList, int gyroscopeAngle, @NotNull GyroScopeStyle gyroscopeStyle) {
        strokeGradientConfigList.getClass();
        gyroscopeStyle.getClass();
        return new GridGyroConfig(isGyroEnabled, strokeGradientConfigList, gyroscopeAngle, gyroscopeStyle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GridGyroConfig)) {
            return false;
        }
        GridGyroConfig gridGyroConfig = (GridGyroConfig) other;
        return this.isGyroEnabled == gridGyroConfig.isGyroEnabled && Intrinsics.e(this.strokeGradientConfigList, gridGyroConfig.strokeGradientConfigList) && this.gyroscopeAngle == gridGyroConfig.gyroscopeAngle && this.gyroscopeStyle == gridGyroConfig.gyroscopeStyle;
    }

    public final int getGyroscopeAngle() {
        return this.gyroscopeAngle;
    }

    @NotNull
    public final GyroScopeStyle getGyroscopeStyle() {
        return this.gyroscopeStyle;
    }

    @NotNull
    public final List<String> getStrokeGradientConfigList() {
        return this.strokeGradientConfigList;
    }

    public int hashCode() {
        return this.gyroscopeStyle.hashCode() + l.b(this.gyroscopeAngle, l.d(Boolean.hashCode(this.isGyroEnabled) * 31, 31, this.strokeGradientConfigList), 31);
    }

    public final boolean isGyroEnabled() {
        return this.isGyroEnabled;
    }

    @NotNull
    public String toString() {
        return "GridGyroConfig(isGyroEnabled=" + this.isGyroEnabled + ", strokeGradientConfigList=" + this.strokeGradientConfigList + ", gyroscopeAngle=" + this.gyroscopeAngle + ", gyroscopeStyle=" + this.gyroscopeStyle + ")";
    }
}
