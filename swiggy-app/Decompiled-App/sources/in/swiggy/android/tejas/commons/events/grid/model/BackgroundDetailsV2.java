package in.swiggy.android.tejas.commons.events.grid.model;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.android.tejas.commons.gradient.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000eJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000eJd\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b#\u0010\u000eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010\u0012R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b&\u0010\u000eR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b'\u0010\u000eR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b(\u0010\u000e¨\u0006)"}, d2 = {"Lin/swiggy/android/tejas/commons/events/grid/model/BackgroundDetailsV2;", "", "", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "color", "lottie", "Lin/swiggy/android/tejas/commons/gradient/b;", "linearGradient", "backgroundColor", "textColor", "iconColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/gradient/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lin/swiggy/android/tejas/commons/gradient/b;", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/gradient/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lin/swiggy/android/tejas/commons/events/grid/model/BackgroundDetailsV2;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getImage", "getColor", "getLottie", "Lin/swiggy/android/tejas/commons/gradient/b;", "getLinearGradient", "getBackgroundColor", "getTextColor", "getIconColor", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class BackgroundDetailsV2 {
    private final String backgroundColor;
    private final String color;
    private final String iconColor;
    private final String image;
    private final b linearGradient;
    private final String lottie;
    private final String textColor;

    public /* synthetic */ BackgroundDetailsV2(String str, String str2, String str3, b bVar, String str4, String str5, String str6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : bVar, (i2 & 16) != 0 ? null : str4, (i2 & 32) != 0 ? null : str5, (i2 & 64) != 0 ? null : str6);
    }

    public static /* synthetic */ BackgroundDetailsV2 copy$default(BackgroundDetailsV2 backgroundDetailsV2, String str, String str2, String str3, b bVar, String str4, String str5, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = backgroundDetailsV2.image;
        }
        if ((i2 & 2) != 0) {
            str2 = backgroundDetailsV2.color;
        }
        if ((i2 & 4) != 0) {
            str3 = backgroundDetailsV2.lottie;
        }
        if ((i2 & 8) != 0) {
            bVar = backgroundDetailsV2.linearGradient;
        }
        if ((i2 & 16) != 0) {
            str4 = backgroundDetailsV2.backgroundColor;
        }
        if ((i2 & 32) != 0) {
            str5 = backgroundDetailsV2.textColor;
        }
        if ((i2 & 64) != 0) {
            str6 = backgroundDetailsV2.iconColor;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str4;
        String str10 = str3;
        return backgroundDetailsV2.copy(str, str2, str10, bVar, str9, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLottie() {
        return this.lottie;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final b getLinearGradient() {
        return this.linearGradient;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getIconColor() {
        return this.iconColor;
    }

    @NotNull
    public final BackgroundDetailsV2 copy(String image, String color, String lottie, b linearGradient, String backgroundColor, String textColor, String iconColor) {
        return new BackgroundDetailsV2(image, color, lottie, linearGradient, backgroundColor, textColor, iconColor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BackgroundDetailsV2)) {
            return false;
        }
        BackgroundDetailsV2 backgroundDetailsV2 = (BackgroundDetailsV2) other;
        return Intrinsics.e(this.image, backgroundDetailsV2.image) && Intrinsics.e(this.color, backgroundDetailsV2.color) && Intrinsics.e(this.lottie, backgroundDetailsV2.lottie) && Intrinsics.e(this.linearGradient, backgroundDetailsV2.linearGradient) && Intrinsics.e(this.backgroundColor, backgroundDetailsV2.backgroundColor) && Intrinsics.e(this.textColor, backgroundDetailsV2.textColor) && Intrinsics.e(this.iconColor, backgroundDetailsV2.iconColor);
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getColor() {
        return this.color;
    }

    public final String getIconColor() {
        return this.iconColor;
    }

    public final String getImage() {
        return this.image;
    }

    public final b getLinearGradient() {
        return this.linearGradient;
    }

    public final String getLottie() {
        return this.lottie;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public int hashCode() {
        String str = this.image;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.color;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.lottie;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        b bVar = this.linearGradient;
        int iHashCode4 = (iHashCode3 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        String str4 = this.backgroundColor;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.textColor;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.iconColor;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.image;
        String str2 = this.color;
        String str3 = this.lottie;
        b bVar = this.linearGradient;
        String str4 = this.backgroundColor;
        String str5 = this.textColor;
        String str6 = this.iconColor;
        StringBuilder sbW = w.w("BackgroundDetailsV2(image=", str, ", color=", str2, ", lottie=");
        sbW.append(str3);
        sbW.append(", linearGradient=");
        sbW.append(bVar);
        sbW.append(", backgroundColor=");
        a.z(sbW, str4, ", textColor=", str5, ", iconColor=");
        return l.v(sbW, str6, ")");
    }

    public BackgroundDetailsV2(String str, String str2, String str3, b bVar, String str4, String str5, String str6) {
        this.image = str;
        this.color = str2;
        this.lottie = str3;
        this.linearGradient = bVar;
        this.backgroundColor = str4;
        this.textColor = str5;
        this.iconColor = str6;
    }

    public BackgroundDetailsV2() {
        this(null, null, null, null, null, null, null, 127, null);
    }
}
