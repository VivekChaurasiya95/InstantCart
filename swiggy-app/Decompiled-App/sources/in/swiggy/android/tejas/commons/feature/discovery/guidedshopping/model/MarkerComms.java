package in.swiggy.android.tejas.commons.feature.discovery.guidedshopping.model;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/discovery/guidedshopping/model/MarkerComms;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "textColor", "iconImageId", "iconTintColor", "gradientStartColor", "gradientEndColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getTextColor", "getIconImageId", "getIconTintColor", "getGradientStartColor", "getGradientEndColor", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class MarkerComms {

    @NotNull
    private final String gradientEndColor;

    @NotNull
    private final String gradientStartColor;

    @NotNull
    private final String iconImageId;

    @NotNull
    private final String iconTintColor;

    @NotNull
    private final String text;

    @NotNull
    private final String textColor;

    public MarkerComms(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6) {
        a.w(str, str2, str3, str4, str5);
        str6.getClass();
        this.text = str;
        this.textColor = str2;
        this.iconImageId = str3;
        this.iconTintColor = str4;
        this.gradientStartColor = str5;
        this.gradientEndColor = str6;
    }

    public static /* synthetic */ MarkerComms copy$default(MarkerComms markerComms, String str, String str2, String str3, String str4, String str5, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = markerComms.text;
        }
        if ((i2 & 2) != 0) {
            str2 = markerComms.textColor;
        }
        if ((i2 & 4) != 0) {
            str3 = markerComms.iconImageId;
        }
        if ((i2 & 8) != 0) {
            str4 = markerComms.iconTintColor;
        }
        if ((i2 & 16) != 0) {
            str5 = markerComms.gradientStartColor;
        }
        if ((i2 & 32) != 0) {
            str6 = markerComms.gradientEndColor;
        }
        String str7 = str5;
        String str8 = str6;
        return markerComms.copy(str, str2, str3, str4, str7, str8);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIconImageId() {
        return this.iconImageId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIconTintColor() {
        return this.iconTintColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getGradientStartColor() {
        return this.gradientStartColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getGradientEndColor() {
        return this.gradientEndColor;
    }

    @NotNull
    public final MarkerComms copy(@NotNull String text, @NotNull String textColor, @NotNull String iconImageId, @NotNull String iconTintColor, @NotNull String gradientStartColor, @NotNull String gradientEndColor) {
        a.w(text, textColor, iconImageId, iconTintColor, gradientStartColor);
        gradientEndColor.getClass();
        return new MarkerComms(text, textColor, iconImageId, iconTintColor, gradientStartColor, gradientEndColor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MarkerComms)) {
            return false;
        }
        MarkerComms markerComms = (MarkerComms) other;
        return Intrinsics.e(this.text, markerComms.text) && Intrinsics.e(this.textColor, markerComms.textColor) && Intrinsics.e(this.iconImageId, markerComms.iconImageId) && Intrinsics.e(this.iconTintColor, markerComms.iconTintColor) && Intrinsics.e(this.gradientStartColor, markerComms.gradientStartColor) && Intrinsics.e(this.gradientEndColor, markerComms.gradientEndColor);
    }

    @NotNull
    public final String getGradientEndColor() {
        return this.gradientEndColor;
    }

    @NotNull
    public final String getGradientStartColor() {
        return this.gradientStartColor;
    }

    @NotNull
    public final String getIconImageId() {
        return this.iconImageId;
    }

    @NotNull
    public final String getIconTintColor() {
        return this.iconTintColor;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final String getTextColor() {
        return this.textColor;
    }

    public int hashCode() {
        return this.gradientEndColor.hashCode() + w.b(w.b(w.b(w.b(this.text.hashCode() * 31, 31, this.textColor), 31, this.iconImageId), 31, this.iconTintColor), 31, this.gradientStartColor);
    }

    @NotNull
    public String toString() {
        String str = this.text;
        String str2 = this.textColor;
        String str3 = this.iconImageId;
        String str4 = this.iconTintColor;
        String str5 = this.gradientStartColor;
        String str6 = this.gradientEndColor;
        StringBuilder sbW = w.w("MarkerComms(text=", str, ", textColor=", str2, ", iconImageId=");
        a.z(sbW, str3, ", iconTintColor=", str4, ", gradientStartColor=");
        return l.w(sbW, str5, ", gradientEndColor=", str6, ")");
    }
}
