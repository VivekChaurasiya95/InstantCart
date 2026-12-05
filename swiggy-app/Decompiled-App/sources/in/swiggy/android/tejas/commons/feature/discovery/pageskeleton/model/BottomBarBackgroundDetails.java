package in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarBackgroundDetails;", "Ljava/io/Serializable;", "color", "", "startColor", "midColor", "endColor", "orientation", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getColor", "()Ljava/lang/String;", "getStartColor", "getMidColor", "getEndColor", "getOrientation", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class BottomBarBackgroundDetails implements Serializable {

    @SerializedName("color")
    private final String color;

    @SerializedName("endColor")
    private final String endColor;

    @SerializedName("midColor")
    private final String midColor;

    @SerializedName("orientation")
    private final String orientation;

    @SerializedName("startColor")
    private final String startColor;

    public /* synthetic */ BottomBarBackgroundDetails(String str, String str2, String str3, String str4, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5);
    }

    public static /* synthetic */ BottomBarBackgroundDetails copy$default(BottomBarBackgroundDetails bottomBarBackgroundDetails, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = bottomBarBackgroundDetails.color;
        }
        if ((i2 & 2) != 0) {
            str2 = bottomBarBackgroundDetails.startColor;
        }
        if ((i2 & 4) != 0) {
            str3 = bottomBarBackgroundDetails.midColor;
        }
        if ((i2 & 8) != 0) {
            str4 = bottomBarBackgroundDetails.endColor;
        }
        if ((i2 & 16) != 0) {
            str5 = bottomBarBackgroundDetails.orientation;
        }
        String str6 = str5;
        String str7 = str3;
        return bottomBarBackgroundDetails.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStartColor() {
        return this.startColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMidColor() {
        return this.midColor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEndColor() {
        return this.endColor;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOrientation() {
        return this.orientation;
    }

    @NotNull
    public final BottomBarBackgroundDetails copy(String color, String startColor, String midColor, String endColor, String orientation) {
        return new BottomBarBackgroundDetails(color, startColor, midColor, endColor, orientation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BottomBarBackgroundDetails)) {
            return false;
        }
        BottomBarBackgroundDetails bottomBarBackgroundDetails = (BottomBarBackgroundDetails) other;
        return Intrinsics.e(this.color, bottomBarBackgroundDetails.color) && Intrinsics.e(this.startColor, bottomBarBackgroundDetails.startColor) && Intrinsics.e(this.midColor, bottomBarBackgroundDetails.midColor) && Intrinsics.e(this.endColor, bottomBarBackgroundDetails.endColor) && Intrinsics.e(this.orientation, bottomBarBackgroundDetails.orientation);
    }

    public final String getColor() {
        return this.color;
    }

    public final String getEndColor() {
        return this.endColor;
    }

    public final String getMidColor() {
        return this.midColor;
    }

    public final String getOrientation() {
        return this.orientation;
    }

    public final String getStartColor() {
        return this.startColor;
    }

    public int hashCode() {
        String str = this.color;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.startColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.midColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.endColor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.orientation;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.color;
        String str2 = this.startColor;
        String str3 = this.midColor;
        String str4 = this.endColor;
        String str5 = this.orientation;
        StringBuilder sbW = w.w("BottomBarBackgroundDetails(color=", str, ", startColor=", str2, ", midColor=");
        a.z(sbW, str3, ", endColor=", str4, ", orientation=");
        return l.v(sbW, str5, ")");
    }

    public BottomBarBackgroundDetails(String str, String str2, String str3, String str4, String str5) {
        this.color = str;
        this.startColor = str2;
        this.midColor = str3;
        this.endColor = str4;
        this.orientation = str5;
    }

    public BottomBarBackgroundDetails() {
        this(null, null, null, null, null, 31, null);
    }
}
