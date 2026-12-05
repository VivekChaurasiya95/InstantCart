package in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0007HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001e"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarOverlay;", "Ljava/io/Serializable;", "overlayType", "Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/OverlayType;", ComposeSessionReplayConstants.CSS.STYLE, "Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarOverlayStyle;", "backgroundColor", "", "textColor", "<init>", "(Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/OverlayType;Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarOverlayStyle;Ljava/lang/String;Ljava/lang/String;)V", "getOverlayType", "()Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/OverlayType;", "getStyle", "()Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarOverlayStyle;", "getBackgroundColor", "()Ljava/lang/String;", "getTextColor", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class BottomBarOverlay implements Serializable {

    @SerializedName("background_color")
    private final String backgroundColor;

    @SerializedName("overlay_type")
    private final OverlayType overlayType;

    @SerializedName(ComposeSessionReplayConstants.CSS.STYLE)
    private final BottomBarOverlayStyle style;

    @SerializedName("text_color")
    private final String textColor;

    public /* synthetic */ BottomBarOverlay(OverlayType overlayType, BottomBarOverlayStyle bottomBarOverlayStyle, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : overlayType, (i2 & 2) != 0 ? null : bottomBarOverlayStyle, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? null : str2);
    }

    public static /* synthetic */ BottomBarOverlay copy$default(BottomBarOverlay bottomBarOverlay, OverlayType overlayType, BottomBarOverlayStyle bottomBarOverlayStyle, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            overlayType = bottomBarOverlay.overlayType;
        }
        if ((i2 & 2) != 0) {
            bottomBarOverlayStyle = bottomBarOverlay.style;
        }
        if ((i2 & 4) != 0) {
            str = bottomBarOverlay.backgroundColor;
        }
        if ((i2 & 8) != 0) {
            str2 = bottomBarOverlay.textColor;
        }
        return bottomBarOverlay.copy(overlayType, bottomBarOverlayStyle, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OverlayType getOverlayType() {
        return this.overlayType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BottomBarOverlayStyle getStyle() {
        return this.style;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    @NotNull
    public final BottomBarOverlay copy(OverlayType overlayType, BottomBarOverlayStyle style, String backgroundColor, String textColor) {
        return new BottomBarOverlay(overlayType, style, backgroundColor, textColor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BottomBarOverlay)) {
            return false;
        }
        BottomBarOverlay bottomBarOverlay = (BottomBarOverlay) other;
        return this.overlayType == bottomBarOverlay.overlayType && Intrinsics.e(this.style, bottomBarOverlay.style) && Intrinsics.e(this.backgroundColor, bottomBarOverlay.backgroundColor) && Intrinsics.e(this.textColor, bottomBarOverlay.textColor);
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final OverlayType getOverlayType() {
        return this.overlayType;
    }

    public final BottomBarOverlayStyle getStyle() {
        return this.style;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public int hashCode() {
        OverlayType overlayType = this.overlayType;
        int iHashCode = (overlayType == null ? 0 : overlayType.hashCode()) * 31;
        BottomBarOverlayStyle bottomBarOverlayStyle = this.style;
        int iHashCode2 = (iHashCode + (bottomBarOverlayStyle == null ? 0 : bottomBarOverlayStyle.hashCode())) * 31;
        String str = this.backgroundColor;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.textColor;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        OverlayType overlayType = this.overlayType;
        BottomBarOverlayStyle bottomBarOverlayStyle = this.style;
        String str = this.backgroundColor;
        String str2 = this.textColor;
        StringBuilder sb = new StringBuilder("BottomBarOverlay(overlayType=");
        sb.append(overlayType);
        sb.append(", style=");
        sb.append(bottomBarOverlayStyle);
        sb.append(", backgroundColor=");
        return l.w(sb, str, ", textColor=", str2, ")");
    }

    public BottomBarOverlay(OverlayType overlayType, BottomBarOverlayStyle bottomBarOverlayStyle, String str, String str2) {
        this.overlayType = overlayType;
        this.style = bottomBarOverlayStyle;
        this.backgroundColor = str;
        this.textColor = str2;
    }

    public BottomBarOverlay() {
        this(null, null, null, null, 15, null);
    }
}
