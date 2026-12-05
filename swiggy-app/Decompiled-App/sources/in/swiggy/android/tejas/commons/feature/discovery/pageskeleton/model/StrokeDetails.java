package in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/StrokeDetails;", "Ljava/io/Serializable;", "radius", "", ComposeSessionReplayConstants.CSS.WIDTH, "hexColor", "", "<init>", "(IILjava/lang/String;)V", "getRadius", "()I", "getWidth", "getHexColor", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class StrokeDetails implements Serializable {

    @SerializedName("hexColor")
    @NotNull
    private final String hexColor;

    @SerializedName("radius")
    private final int radius;

    @SerializedName(ComposeSessionReplayConstants.CSS.WIDTH)
    private final int width;

    public StrokeDetails(int i2, int i3, @NotNull String str) {
        str.getClass();
        this.radius = i2;
        this.width = i3;
        this.hexColor = str;
    }

    public static /* synthetic */ StrokeDetails copy$default(StrokeDetails strokeDetails, int i2, int i3, String str, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = strokeDetails.radius;
        }
        if ((i4 & 2) != 0) {
            i3 = strokeDetails.width;
        }
        if ((i4 & 4) != 0) {
            str = strokeDetails.hexColor;
        }
        return strokeDetails.copy(i2, i3, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRadius() {
        return this.radius;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHexColor() {
        return this.hexColor;
    }

    @NotNull
    public final StrokeDetails copy(int radius, int width, @NotNull String hexColor) {
        hexColor.getClass();
        return new StrokeDetails(radius, width, hexColor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StrokeDetails)) {
            return false;
        }
        StrokeDetails strokeDetails = (StrokeDetails) other;
        return this.radius == strokeDetails.radius && this.width == strokeDetails.width && Intrinsics.e(this.hexColor, strokeDetails.hexColor);
    }

    @NotNull
    public final String getHexColor() {
        return this.hexColor;
    }

    public final int getRadius() {
        return this.radius;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        return this.hexColor.hashCode() + l.b(this.width, Integer.hashCode(this.radius) * 31, 31);
    }

    @NotNull
    public String toString() {
        int i2 = this.radius;
        int i3 = this.width;
        return l.v(w.u("StrokeDetails(radius=", ", width=", i2, i3, ", hexColor="), this.hexColor, ")");
    }
}
