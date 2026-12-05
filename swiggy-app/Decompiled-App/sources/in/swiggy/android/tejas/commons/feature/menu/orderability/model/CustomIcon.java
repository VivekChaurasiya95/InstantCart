package in.swiggy.android.tejas.commons.feature.menu.orderability.model;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/menu/orderability/model/CustomIcon;", "Ljava/io/Serializable;", "startColor", "", "endColor", "iconImage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getStartColor", "()Ljava/lang/String;", "setStartColor", "(Ljava/lang/String;)V", "getEndColor", "setEndColor", "getIconImage", "setIconImage", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CustomIcon implements Serializable {

    @SerializedName("bgGradientColorEnd")
    private String endColor;

    @SerializedName("icon_image")
    private String iconImage;

    @SerializedName("bgGradientColorStart")
    private String startColor;

    public /* synthetic */ CustomIcon(String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3);
    }

    public static /* synthetic */ CustomIcon copy$default(CustomIcon customIcon, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = customIcon.startColor;
        }
        if ((i2 & 2) != 0) {
            str2 = customIcon.endColor;
        }
        if ((i2 & 4) != 0) {
            str3 = customIcon.iconImage;
        }
        return customIcon.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStartColor() {
        return this.startColor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEndColor() {
        return this.endColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIconImage() {
        return this.iconImage;
    }

    @NotNull
    public final CustomIcon copy(String startColor, String endColor, String iconImage) {
        return new CustomIcon(startColor, endColor, iconImage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomIcon)) {
            return false;
        }
        CustomIcon customIcon = (CustomIcon) other;
        return Intrinsics.e(this.startColor, customIcon.startColor) && Intrinsics.e(this.endColor, customIcon.endColor) && Intrinsics.e(this.iconImage, customIcon.iconImage);
    }

    public final String getEndColor() {
        return this.endColor;
    }

    public final String getIconImage() {
        return this.iconImage;
    }

    public final String getStartColor() {
        return this.startColor;
    }

    public int hashCode() {
        String str = this.startColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.endColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.iconImage;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setEndColor(String str) {
        this.endColor = str;
    }

    public final void setIconImage(String str) {
        this.iconImage = str;
    }

    public final void setStartColor(String str) {
        this.startColor = str;
    }

    @NotNull
    public String toString() {
        String str = this.startColor;
        String str2 = this.endColor;
        return l.v(w.w("CustomIcon(startColor=", str, ", endColor=", str2, ", iconImage="), this.iconImage, ")");
    }

    public CustomIcon(String str, String str2, String str3) {
        this.startColor = str;
        this.endColor = str2;
        this.iconImage = str3;
    }

    public CustomIcon() {
        this(null, null, null, 7, null);
    }
}
