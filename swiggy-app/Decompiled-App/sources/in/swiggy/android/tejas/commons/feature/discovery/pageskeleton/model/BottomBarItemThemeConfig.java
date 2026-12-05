package in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model;

import androidx.compose.ui.unit.a;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\t\u0010#\u001a\u00020\rHÆ\u0003JY\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\tHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0016\u0010\u000b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0016\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006,"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarItemThemeConfig;", "Ljava/io/Serializable;", "selectedBackgroundDetails", "Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarBackgroundDetails;", "unselectedBackgroundDetails", "selectedStrokeDetails", "Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/StrokeDetails;", "unselectedStrokeDetails", "selectedTextColor", "", "unselectedTextColor", "backgroundOverlayColor", "iconOpacity", "Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/IconOpacity;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarBackgroundDetails;Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarBackgroundDetails;Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/StrokeDetails;Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/StrokeDetails;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/IconOpacity;)V", "getSelectedBackgroundDetails", "()Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarBackgroundDetails;", "getUnselectedBackgroundDetails", "getSelectedStrokeDetails", "()Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/StrokeDetails;", "getUnselectedStrokeDetails", "getSelectedTextColor", "()Ljava/lang/String;", "getUnselectedTextColor", "getBackgroundOverlayColor", "getIconOpacity", "()Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/IconOpacity;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class BottomBarItemThemeConfig implements Serializable {

    @SerializedName("backgroundOverlayColor")
    @NotNull
    private final String backgroundOverlayColor;

    @SerializedName("iconOpacity")
    @NotNull
    private final IconOpacity iconOpacity;

    @SerializedName("selectedBackgroundDetails")
    @NotNull
    private final BottomBarBackgroundDetails selectedBackgroundDetails;

    @SerializedName("selectedStrokeDetails")
    @NotNull
    private final StrokeDetails selectedStrokeDetails;

    @SerializedName("selectedTextColor")
    @NotNull
    private final String selectedTextColor;

    @SerializedName("unselectedBackgroundDetails")
    @NotNull
    private final BottomBarBackgroundDetails unselectedBackgroundDetails;

    @SerializedName("unselectedStrokeDetails")
    @NotNull
    private final StrokeDetails unselectedStrokeDetails;

    @SerializedName("unselectedTextColor")
    @NotNull
    private final String unselectedTextColor;

    public BottomBarItemThemeConfig(@NotNull BottomBarBackgroundDetails bottomBarBackgroundDetails, @NotNull BottomBarBackgroundDetails bottomBarBackgroundDetails2, @NotNull StrokeDetails strokeDetails, @NotNull StrokeDetails strokeDetails2, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull IconOpacity iconOpacity) {
        bottomBarBackgroundDetails.getClass();
        bottomBarBackgroundDetails2.getClass();
        strokeDetails.getClass();
        strokeDetails2.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        iconOpacity.getClass();
        this.selectedBackgroundDetails = bottomBarBackgroundDetails;
        this.unselectedBackgroundDetails = bottomBarBackgroundDetails2;
        this.selectedStrokeDetails = strokeDetails;
        this.unselectedStrokeDetails = strokeDetails2;
        this.selectedTextColor = str;
        this.unselectedTextColor = str2;
        this.backgroundOverlayColor = str3;
        this.iconOpacity = iconOpacity;
    }

    public static /* synthetic */ BottomBarItemThemeConfig copy$default(BottomBarItemThemeConfig bottomBarItemThemeConfig, BottomBarBackgroundDetails bottomBarBackgroundDetails, BottomBarBackgroundDetails bottomBarBackgroundDetails2, StrokeDetails strokeDetails, StrokeDetails strokeDetails2, String str, String str2, String str3, IconOpacity iconOpacity, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            bottomBarBackgroundDetails = bottomBarItemThemeConfig.selectedBackgroundDetails;
        }
        if ((i2 & 2) != 0) {
            bottomBarBackgroundDetails2 = bottomBarItemThemeConfig.unselectedBackgroundDetails;
        }
        if ((i2 & 4) != 0) {
            strokeDetails = bottomBarItemThemeConfig.selectedStrokeDetails;
        }
        if ((i2 & 8) != 0) {
            strokeDetails2 = bottomBarItemThemeConfig.unselectedStrokeDetails;
        }
        if ((i2 & 16) != 0) {
            str = bottomBarItemThemeConfig.selectedTextColor;
        }
        if ((i2 & 32) != 0) {
            str2 = bottomBarItemThemeConfig.unselectedTextColor;
        }
        if ((i2 & 64) != 0) {
            str3 = bottomBarItemThemeConfig.backgroundOverlayColor;
        }
        if ((i2 & 128) != 0) {
            iconOpacity = bottomBarItemThemeConfig.iconOpacity;
        }
        String str4 = str3;
        IconOpacity iconOpacity2 = iconOpacity;
        String str5 = str;
        String str6 = str2;
        return bottomBarItemThemeConfig.copy(bottomBarBackgroundDetails, bottomBarBackgroundDetails2, strokeDetails, strokeDetails2, str5, str6, str4, iconOpacity2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BottomBarBackgroundDetails getSelectedBackgroundDetails() {
        return this.selectedBackgroundDetails;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BottomBarBackgroundDetails getUnselectedBackgroundDetails() {
        return this.unselectedBackgroundDetails;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final StrokeDetails getSelectedStrokeDetails() {
        return this.selectedStrokeDetails;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final StrokeDetails getUnselectedStrokeDetails() {
        return this.unselectedStrokeDetails;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSelectedTextColor() {
        return this.selectedTextColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUnselectedTextColor() {
        return this.unselectedTextColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getBackgroundOverlayColor() {
        return this.backgroundOverlayColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final IconOpacity getIconOpacity() {
        return this.iconOpacity;
    }

    @NotNull
    public final BottomBarItemThemeConfig copy(@NotNull BottomBarBackgroundDetails selectedBackgroundDetails, @NotNull BottomBarBackgroundDetails unselectedBackgroundDetails, @NotNull StrokeDetails selectedStrokeDetails, @NotNull StrokeDetails unselectedStrokeDetails, @NotNull String selectedTextColor, @NotNull String unselectedTextColor, @NotNull String backgroundOverlayColor, @NotNull IconOpacity iconOpacity) {
        selectedBackgroundDetails.getClass();
        unselectedBackgroundDetails.getClass();
        selectedStrokeDetails.getClass();
        unselectedStrokeDetails.getClass();
        selectedTextColor.getClass();
        unselectedTextColor.getClass();
        backgroundOverlayColor.getClass();
        iconOpacity.getClass();
        return new BottomBarItemThemeConfig(selectedBackgroundDetails, unselectedBackgroundDetails, selectedStrokeDetails, unselectedStrokeDetails, selectedTextColor, unselectedTextColor, backgroundOverlayColor, iconOpacity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BottomBarItemThemeConfig)) {
            return false;
        }
        BottomBarItemThemeConfig bottomBarItemThemeConfig = (BottomBarItemThemeConfig) other;
        return Intrinsics.e(this.selectedBackgroundDetails, bottomBarItemThemeConfig.selectedBackgroundDetails) && Intrinsics.e(this.unselectedBackgroundDetails, bottomBarItemThemeConfig.unselectedBackgroundDetails) && Intrinsics.e(this.selectedStrokeDetails, bottomBarItemThemeConfig.selectedStrokeDetails) && Intrinsics.e(this.unselectedStrokeDetails, bottomBarItemThemeConfig.unselectedStrokeDetails) && Intrinsics.e(this.selectedTextColor, bottomBarItemThemeConfig.selectedTextColor) && Intrinsics.e(this.unselectedTextColor, bottomBarItemThemeConfig.unselectedTextColor) && Intrinsics.e(this.backgroundOverlayColor, bottomBarItemThemeConfig.backgroundOverlayColor) && Intrinsics.e(this.iconOpacity, bottomBarItemThemeConfig.iconOpacity);
    }

    @NotNull
    public final String getBackgroundOverlayColor() {
        return this.backgroundOverlayColor;
    }

    @NotNull
    public final IconOpacity getIconOpacity() {
        return this.iconOpacity;
    }

    @NotNull
    public final BottomBarBackgroundDetails getSelectedBackgroundDetails() {
        return this.selectedBackgroundDetails;
    }

    @NotNull
    public final StrokeDetails getSelectedStrokeDetails() {
        return this.selectedStrokeDetails;
    }

    @NotNull
    public final String getSelectedTextColor() {
        return this.selectedTextColor;
    }

    @NotNull
    public final BottomBarBackgroundDetails getUnselectedBackgroundDetails() {
        return this.unselectedBackgroundDetails;
    }

    @NotNull
    public final StrokeDetails getUnselectedStrokeDetails() {
        return this.unselectedStrokeDetails;
    }

    @NotNull
    public final String getUnselectedTextColor() {
        return this.unselectedTextColor;
    }

    public int hashCode() {
        return this.iconOpacity.hashCode() + w.b(w.b(w.b((this.unselectedStrokeDetails.hashCode() + ((this.selectedStrokeDetails.hashCode() + ((this.unselectedBackgroundDetails.hashCode() + (this.selectedBackgroundDetails.hashCode() * 31)) * 31)) * 31)) * 31, 31, this.selectedTextColor), 31, this.unselectedTextColor), 31, this.backgroundOverlayColor);
    }

    @NotNull
    public String toString() {
        BottomBarBackgroundDetails bottomBarBackgroundDetails = this.selectedBackgroundDetails;
        BottomBarBackgroundDetails bottomBarBackgroundDetails2 = this.unselectedBackgroundDetails;
        StrokeDetails strokeDetails = this.selectedStrokeDetails;
        StrokeDetails strokeDetails2 = this.unselectedStrokeDetails;
        String str = this.selectedTextColor;
        String str2 = this.unselectedTextColor;
        String str3 = this.backgroundOverlayColor;
        IconOpacity iconOpacity = this.iconOpacity;
        StringBuilder sb = new StringBuilder("BottomBarItemThemeConfig(selectedBackgroundDetails=");
        sb.append(bottomBarBackgroundDetails);
        sb.append(", unselectedBackgroundDetails=");
        sb.append(bottomBarBackgroundDetails2);
        sb.append(", selectedStrokeDetails=");
        sb.append(strokeDetails);
        sb.append(", unselectedStrokeDetails=");
        sb.append(strokeDetails2);
        sb.append(", selectedTextColor=");
        a.z(sb, str, ", unselectedTextColor=", str2, ", backgroundOverlayColor=");
        sb.append(str3);
        sb.append(", iconOpacity=");
        sb.append(iconOpacity);
        sb.append(")");
        return sb.toString();
    }
}
